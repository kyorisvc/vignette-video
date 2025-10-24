package org.jeecg.modules.basics.signin.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.aliyuncs.utils.StringUtils;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.apache.poi.ss.formula.functions.T;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.constant.CommonConstant;
import org.jeecg.modules.basics.signin.entity.SigninGoods;
import org.jeecg.modules.basics.signin.entity.SigninGoodsExchange;
import org.jeecg.modules.basics.signin.entity.SigninMemberInfor;
import org.jeecg.modules.basics.signin.mapper.SigninGoodsExchangeMapper;
import org.jeecg.modules.basics.signin.mapper.SigninGoodsMapper;
import org.jeecg.modules.basics.signin.service.ISigninGoodsExchangeService;
import org.jeecg.modules.basics.signin.service.ISigninMemberInforService;
import org.jeecg.modules.basics.vo.SigninVo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

/**
 * @Description: 商品兑换
 * @Author: jeecg-boot
 * @Date:   2024-08-16
 * @Version: V1.0
 */
@Service
public class SigninGoodsExchangeServiceImpl extends ServiceImpl<SigninGoodsExchangeMapper, SigninGoodsExchange> implements ISigninGoodsExchangeService {

    @Resource
    private SigninGoodsExchangeMapper mapper;
    @Resource
    private ISigninMemberInforService signinMemberInforService;
    @Resource
    private SigninGoodsMapper signinGoodsMapper;



    @Override
    public Result<?> addSigninGoodsExchange(SigninVo signinVo) throws Exception {
        Result<T> r = new Result<T>();
        //String sysOrgCode = signinVo.getSysOrgCode();
        String memberId = signinVo.getMemberId();
        String goodsId = signinVo.getGoodsId();

        SigninMemberInfor signinMemberInfor = signinMemberInforService.selectByMemberId(memberId);

        String realName = signinMemberInfor.getRealName();
        String phone = signinMemberInfor.getPhone();
        String area = signinMemberInfor.getArea();
        String address = signinMemberInfor.getAddress();
        Integer exchangeQuantity = 1;

        if (StringUtils.isEmpty(realName) || StringUtils.isEmpty(phone)
                || StringUtils.isEmpty(area) || StringUtils.isEmpty(address)) {
            r.setSuccess(false);
            r.setCode(CommonConstant.SC_BALANCE_INSUFFICIENT_2);
            r.setMessage("请完善收货信息");
            return r;
        }

        SigninGoods goods = signinGoodsMapper.selectById(goodsId);
        List<SigninGoodsExchange> signinGoodsExchanges = signinGoodsExchangeList(signinVo);
        int size = signinGoodsExchanges.size();
        int exchangeCeiling = goods.getExchangeCeiling();

        if (exchangeCeiling <= size) {
            r.setSuccess(false);
            r.setCode(CommonConstant.SC_BALANCE_INSUFFICIENT_3);
            r.setMessage("商品："+goods.getGoodsName()+"，您已达到最大兑换上限！");
            return r;
        }

        int currency = signinMemberInfor.getCurrency() - goods.getCurrencyQuantity();
        int goodsQuantity = goods.getGoodsQuantity() - exchangeQuantity;
        signinMemberInfor.setCurrency(currency);//用户余额
        goods.setGoodsQuantity(goodsQuantity);//商品库存

        //添加商品兑换记录
        SigninGoodsExchange signinGoodsExchange = new SigninGoodsExchange();
        signinGoodsExchange.setGoodsId(goodsId);
        signinGoodsExchange.setGoodsName(goods.getGoodsName());
        signinGoodsExchange.setGoodsIcon(goods.getGoodsIcon());
        signinGoodsExchange.setCurrencyQuantity(goods.getCurrencyQuantity());
        signinGoodsExchange.setGoodsQuantity(exchangeQuantity);
        signinGoodsExchange.setExchangeTime(new Date());
        signinGoodsExchange.setMemberId(signinMemberInfor.getMemberId());
        signinGoodsExchange.setMemberName(signinMemberInfor.getMemberName());
        signinGoodsExchange.setDelFlag(CommonConstant.DEL_FLAG_0);
        signinGoodsExchange.setSysOrgCode(signinMemberInfor.getSysOrgCode());
        signinGoodsExchange.setTenantId(signinMemberInfor.getTenantId());
        mapper.insert(signinGoodsExchange);

        //修改商品库存
        signinGoodsMapper.updateById(goods);
        //修改用户金币余额
        signinMemberInforService.updateById(signinMemberInfor);
        return Result.OK();
    }

    @Override
    public List<SigninGoodsExchange> signinGoodsExchangeList(SigninVo signinVo) {
        String sysOrgCode = signinVo.getSysOrgCode();
        String memberId = signinVo.getMemberId();
        QueryWrapper<SigninGoodsExchange> pWrapper = new QueryWrapper<>();
        pWrapper.eq("member_id", memberId);
        pWrapper.eq("sys_org_code", sysOrgCode);
        if (ObjectUtil.isNotEmpty(signinVo.getGoodsId())) {
            pWrapper.eq("goods_id", signinVo.getGoodsId());
        }
        pWrapper.orderByDesc("exchange_time");
        return mapper.selectList(pWrapper);
    }
}
