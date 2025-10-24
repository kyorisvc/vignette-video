package org.jeecg.modules.wxApi.controller.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.google.common.collect.ImmutableMap;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.exception.JeecgBootException;
import org.jeecg.modules.basics.allocat.entity.AllocatRechargePackage;
import org.jeecg.modules.basics.allocat.entity.AllocatVipPackage;
import org.jeecg.modules.basics.allocat.service.IAllocatRechargePackageService;
import org.jeecg.modules.basics.allocat.service.IAllocatVipPackageService;
import org.jeecg.modules.basics.common.constant.Constant;
import org.jeecg.modules.basics.common.util.WeChatClient;
import org.jeecg.modules.basics.member.entity.FilmDramaMember;
import org.jeecg.modules.basics.member.service.IFilmDramaMemberService;
import org.jeecg.modules.basics.order.constant.OrderConstant;
import org.jeecg.modules.basics.order.constant.OrderConstantEnum;
import org.jeecg.modules.basics.order.service.IOrderAccountRechargeService;
import org.jeecg.modules.basics.order.service.IOrderPayRechargeService;
import org.jeecg.modules.basics.order.service.IOrderVipRechargeService;
import org.jeecg.modules.basics.order.util.OrderUtils;
import org.jeecg.modules.basics.order.vo.DramaSeriesVo;
import org.jeecg.modules.basics.vo.WxDramaSeriesSecondVo;
import org.jeecg.modules.wxApi.allocat.entity.AllocatProgram;
import org.jeecg.modules.wxApi.allocat.mapper.AllocatProgramMapper;
import org.jeecg.modules.wxApi.controller.service.IWxApiService;
import org.jeecg.modules.wxApi.film.entity.FilmDramaSeries;
import org.jeecg.modules.wxApi.film.mapper.FilmDramaSeriesMapper;
import org.jeecg.modules.wxApi.vo.DramaMemberVo;
import org.jeecg.modules.wxApi.vo.RechargeVo;
import org.jeecg.modules.wxApi.vo.VirtualPaymentVo;
import org.jeecg.modules.wxApi.vo.WxPaymentVo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * @Description: 消费订单
 * @Author: jeecg-boot
 * @Date: 2024-05-09
 * @Version: V1.0
 */
@Service
public class WxApiServiceImpl implements IWxApiService {

    @Resource
    private IOrderPayRechargeService orderPayRechargeService;
    @Resource
    private IAllocatRechargePackageService allocatRechargePackageService;
    @Resource
    private IAllocatVipPackageService allocatVipPackageService;
    @Resource
    private IOrderAccountRechargeService orderAccountRechargeService;
    @Resource
    private IOrderVipRechargeService orderVipRechargeService;
    @Resource
    private FilmDramaSeriesMapper filmDramaSeriesMapper;
    @Resource
    private AllocatProgramMapper allocatProgramMapper;
    @Resource
    private IFilmDramaMemberService filmDramaMemberService;

    /**
     * @description: 微信创建会员信息
     * @author hy
     * @date 2024/5/15 16:06
     */
    @Override
    public FilmDramaMember filmDramaMemberAdd(DramaMemberVo dramaMemberVo) throws Exception {

        String code = dramaMemberVo.getCode();
        String appId = dramaMemberVo.getAppId();

        // 进入小程序时需要获取到登录code 小程序的appId
        Optional.ofNullable(appId).orElseThrow(() -> new JeecgBootException("请传入小程序的appId，字段名：appId!"));
        Optional.ofNullable(code).orElseThrow(() -> new JeecgBootException("请传入登录code，字段名：code!"));

        AllocatProgram lp = new AllocatProgram();
        lp.setAppId(appId);
        AllocatProgram allocatProgram = allocatProgramMapper.selectAllocatProgram(lp);
        Optional.ofNullable(allocatProgram).orElseThrow(() -> new JeecgBootException("请联系管理员录入小程序配置信息！"));

        String appSecret = allocatProgram.getAppSecret();
        Integer tenantId = allocatProgram.getTenantId();
        String sysOrgCode = allocatProgram.getSysOrgCode();
        dramaMemberVo.setAppSecret(appSecret);
        //根据微信登录code获取 微信用户信息
        ImmutableMap<String, String> wechatInfoMap = WeChatClient.getOpenidAndSessionKeyByCode(code, appId, appSecret);

        String weixinOpenid = wechatInfoMap.get("openid");
        String sessionKey = wechatInfoMap.get("sessionKey");
        String logonType = "后台微信授权登录";
        //新增会员信息
        return filmDramaMemberService.addMember(tenantId, sysOrgCode, weixinOpenid, sessionKey, logonType);
    }

    @Override
    public Result<?> buyDramaSeries(WxDramaSeriesSecondVo rechargeVo) {

        String memberId = rechargeVo.getMemberId();
        Integer tenantId = rechargeVo.getTenantId();
        String sysOrgCode = rechargeVo.getSysOrgCode();
        String dramaId = rechargeVo.getDramaId();
        String seriesSeries = rechargeVo.getSeriesSeries();
        Boolean unlockState = rechargeVo.getUnlockState();

        String msg = "";
        QueryWrapper<FilmDramaSeries> wrapper = new QueryWrapper<>();
        wrapper.eq("film_drama_id", dramaId)
                .eq("drama_series", seriesSeries)
                .eq("tenant_id", tenantId)
                .eq("sys_org_code", sysOrgCode);
        FilmDramaSeries series = filmDramaSeriesMapper.selectOne(wrapper);//查询剧集信息

        DramaSeriesVo dramaSeriesVo = new DramaSeriesVo();
        if (ObjectUtil.isNotEmpty(series)) {
            dramaSeriesVo.setUnlockMode(series.getUnlockMode());
            dramaSeriesVo.setPrice(series.getPrice());
            dramaSeriesVo.setFilmDramaId(series.getFilmDramaId());
            dramaSeriesVo.setDramaName(series.getDramaName());
            dramaSeriesVo.setId(series.getId());
            dramaSeriesVo.setName(series.getName());
            dramaSeriesVo.setDramaSeries(series.getDramaSeries());
            dramaSeriesVo.setProducerName(series.getProducerName());
            dramaSeriesVo.setTenantId(series.getTenantId());
            dramaSeriesVo.setSysOrgCode(series.getSysOrgCode());
            dramaSeriesVo.setUnlockNumber(series.getUnlockNumber());
            dramaSeriesVo.setUnlockFreeEnd(series.getUnlockFreeEnd());
        }

        QueryWrapper<AllocatProgram> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("sys_org_code", rechargeVo.getSysOrgCode())
                .eq("unlock_state", 1);
        AllocatProgram allocatProgram = allocatProgramMapper.selectOne(queryWrapper);
        Integer unlockUpperLimit = ObjectUtil.isNull(allocatProgram) || allocatProgram.getUnlockUpperLimit() == null ? 0 : allocatProgram.getUnlockUpperLimit();
        //过期创建消费订单
        Integer count = orderPayRechargeService.getUnlockUpperLimit(rechargeVo.getSysOrgCode(), rechargeVo.getMemberId());

        Integer counts = count == null ? 0 : count;
        boolean b = unlockUpperLimit.compareTo(counts) > 0;

        return orderPayRechargeService.getBuyDramaSeries(memberId, dramaId, sysOrgCode, seriesSeries, tenantId, unlockState, dramaSeriesVo, msg, b);
    }


    @Override
    public void virtualPaymentPackage(VirtualPaymentVo virtualPaymentVo) {

        AllocatRechargePackage allocatRechargePackage = allocatRechargePackageService.getById(virtualPaymentVo.getProductId());//根据id查询充值套餐表
        BigDecimal packageMoney = allocatRechargePackage.getPackageMoney();
        if (ObjectUtil.isNull(virtualPaymentVo.getGoodsPrice()) || Objects.equals(virtualPaymentVo.getGoodsPrice().toString(), "")) {
            virtualPaymentVo.setGoodsPrice(packageMoney);
        }
        BigDecimal subtract = allocatRechargePackage.getActualReceipt().subtract(allocatRechargePackage.getGiftCoins());
        String code = OrderUtils.orderCode(Constant.PAY_ORDER_FORM_XLB, virtualPaymentVo.getTenantId());
        virtualPaymentVo.setOutTradeNo(code);//订单编号
        virtualPaymentVo.setBuyQuantity(subtract.intValue());
        virtualPaymentVo.setAttach(allocatRechargePackage.getPackageName() +"充值！");//商品描述

        String payMethod = OrderConstantEnum.PAY_METHOD_WX.getValue();

        orderAccountRechargeService.insertOrderAccountRecharge(allocatRechargePackage, code, packageMoney, virtualPaymentVo.getMemberId(), virtualPaymentVo.getMemberName(), payMethod);

    }

    @Override
    public void rechargePackage(RechargeVo rechargeVo, WxPaymentVo wxPaymentVo) {
        AllocatRechargePackage allocatRechargePackage = allocatRechargePackageService.getById(rechargeVo.getRechargeId());//根据id查询充值套餐表

        String code = OrderUtils.orderCode(Constant.PAY_ORDER_FORM_XLB, wxPaymentVo.getTenantId());
        wxPaymentVo.setOrderCode(code);//订单编号
        BigDecimal packageMoney = allocatRechargePackage.getPackageMoney();
        wxPaymentVo.setBody("充值币-" + allocatRechargePackage.getPackageName() + "充值");//商品描述
        wxPaymentVo.setMoney(allocatRechargePackage.getPackageMoney());//支付金额
        String payMethod = OrderConstantEnum.PAY_METHOD_WX.getKey().equals(OrderConstant.PAY_METHOD_WX)
                ? OrderConstantEnum.PAY_METHOD_WX.getValue()
                : OrderConstantEnum.PAY_METHOD_ZFB.getValue();
        orderAccountRechargeService.insertOrderAccountRecharge(allocatRechargePackage, code, packageMoney, rechargeVo.getMemberId(), rechargeVo.getMemberName(), payMethod);

    }

    //微信支付生成订单
    @Override
    public void rechargeVip(RechargeVo rechargeVo, WxPaymentVo wxPaymentVo) {
        AllocatVipPackage allocatVipPackage = allocatVipPackageService.getById(rechargeVo.getRechargeId());//根据id查询vip充值套餐
        String code = OrderUtils.orderCode(Constant.PAY_ORDER_FORM_VIP, wxPaymentVo.getTenantId());
        BigDecimal packageMoney = allocatVipPackage.getPackageMoney();
        wxPaymentVo.setOrderCode(code);//订单编号
        wxPaymentVo.setBody("充值会员-" + allocatVipPackage.getPackageName() + "充值");//商品描述
        wxPaymentVo.setMoney(packageMoney);//支付金额
        String payMethod = OrderConstantEnum.PAY_METHOD_WX.getKey().equals(OrderConstant.PAY_METHOD_WX)
                ? OrderConstantEnum.PAY_METHOD_WX.getValue()
                : OrderConstantEnum.PAY_METHOD_ZFB.getValue();
        //生成一个未支付的VIP充值记录
        orderVipRechargeService.insertOrderVipRecharge(allocatVipPackage, code, packageMoney, rechargeVo.getMemberId(), rechargeVo.getMemberName(), payMethod);
    }

    //微信虚拟支付生成订单
    @Override
    public VirtualPaymentVo virtualPaymentVip(VirtualPaymentVo virtualPaymentVo) {
        AllocatVipPackage allocatVipPackage = allocatVipPackageService.getById(virtualPaymentVo.getProductId());//根据id查询vip充值套餐
        BigDecimal packageMoney = allocatVipPackage.getPackageMoney();
        if (ObjectUtil.isNull(virtualPaymentVo.getGoodsPrice()) || Objects.equals(virtualPaymentVo.getGoodsPrice().toString(), "")) {
            virtualPaymentVo.setGoodsPrice(packageMoney);
        }
        String code = OrderUtils.orderCode(Constant.PAY_ORDER_FORM_VIP, virtualPaymentVo.getTenantId());
        String memberId = virtualPaymentVo.getMemberId();
        String memberName = virtualPaymentVo.getMemberName();
        virtualPaymentVo.setOutTradeNo(code);//订单编号
        virtualPaymentVo.setAttach(allocatVipPackage.getPackageName() + "充值！");//商品描述
        orderVipRechargeService.insertOrderVipRecharge(allocatVipPackage, code, packageMoney, memberId, memberName, OrderConstantEnum.PAY_METHOD_WX.getValue());
        return virtualPaymentVo;
    }

}
