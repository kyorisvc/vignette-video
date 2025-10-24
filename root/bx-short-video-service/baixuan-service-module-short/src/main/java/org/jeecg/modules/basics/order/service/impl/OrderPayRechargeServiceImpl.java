package org.jeecg.modules.basics.order.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.constant.CommonConstant;
import org.jeecg.modules.basics.allocat.entity.AllocatRecharge;
import org.jeecg.modules.basics.member.entity.FilmDramaMember;
import org.jeecg.modules.basics.member.service.IFilmDramaMemberService;
import org.jeecg.modules.basics.order.constant.OrderConstant;
import org.jeecg.modules.basics.order.entity.OrderPayRecharge;
import org.jeecg.modules.basics.order.mapper.OrderPayRechargeMapper;
import org.jeecg.modules.basics.order.service.IOrderPayRechargeService;
import org.jeecg.modules.basics.order.util.OrderUtils;
import org.jeecg.modules.basics.order.vo.DramaSeriesVo;
import org.jeecg.modules.basics.order.vo.OrderPayRechargeVo;
import org.jeecg.modules.basics.allocat.service.IAllocatRechargeService;
import org.jeecg.modules.basics.allocat.util.ObtainUserUtils;
import org.jeecg.modules.basics.common.constant.Constant;
import org.jeecg.modules.basics.vo.WxDramaSeriesSecondVo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * @Description: 消费订单
 * @Author: jeecg-boot
 * @Date: 2024-05-09
 * @Version: V1.0
 */
@Service
public class OrderPayRechargeServiceImpl extends ServiceImpl<OrderPayRechargeMapper, OrderPayRecharge> implements IOrderPayRechargeService {

    @Resource
    private OrderPayRechargeMapper orderPayRechargeMapper;
    @Resource
    private IFilmDramaMemberService filmDramaMemberService;
    @Resource
    private IAllocatRechargeService allocatRechargeService;

    @Override
    public List<OrderPayRecharge> queryList(OrderPayRecharge orderPayRecharge) {
        return orderPayRechargeMapper.queryList(orderPayRecharge);
    }

    @Override
    public Page<OrderPayRechargeVo> queryListVo(OrderPayRechargeVo vo, Integer pageNo, Integer pageSize) {
        vo.setSysOrgCode(ObtainUserUtils.getUser().getOrgCode());
        return orderPayRechargeMapper.queryRecord4Admin(vo, Page.of(pageNo, pageSize));
    }

    /**
     * @description: 根据会员id查询消费订单
     * @author hy
     * @date 2024/5/16 18:10
     */
    @Override
    public List<OrderPayRecharge> orderPayRechargeList(String memberId) {
        return orderPayRechargeMapper.orderPayRechargeList(memberId);
    }

    @Override
    public Result<?> getBuyDramaSeries(String memberId, String dramaId,
                                        String sysOrgCode, String seriesSeries,
                                        Integer tenantId, Boolean unlockState,
                                        DramaSeriesVo filmDramaSeries, String msg,
                                        boolean unlockUpperLimit) {

        FilmDramaMember filmDramaMember = filmDramaMemberService.getById(memberId);//查询会员信息

        QueryWrapper<OrderPayRecharge> wrapper = new QueryWrapper<OrderPayRecharge>();
        wrapper.eq("member_id", memberId)
                .eq("film_drama_id", dramaId)
                .eq("drama_series_id", filmDramaSeries.getId())
                .likeRight("sys_org_code", sysOrgCode);
        OrderPayRecharge orderPayRecharge = orderPayRechargeMapper.selectOne(wrapper);

        //返回为正数表示a1>a2, 返回为负数表示a1<a2, 返回为0表示a1==a2
        //判断是否已解锁且（是否是会员或会员是否过期）
        if (!unlockState
                && ObjectUtil.isNull(orderPayRecharge)
                && (!filmDramaMemberService.memberOverdueState(memberId))) {
            if (OrderConstant.UNLOCK_MODE_GG.equals(filmDramaSeries.getUnlockMode())
                    && unlockUpperLimit) {
                //创建广告解锁消费订单
                getUnlockNumber(Integer.parseInt(seriesSeries), filmDramaSeries, filmDramaMember);
                msg = "解锁剧集成功！";
            } else {
                //创建余额支付消费订单 需要扣除余额
                //获取配置币的名称
                AllocatRecharge allocatRecharge = new AllocatRecharge();
                allocatRecharge.setTenantId(tenantId).setSysOrgCode(sysOrgCode).setRechargeState("1");
                AllocatRecharge recharge = allocatRechargeService.listAllocatRecharge(allocatRecharge);
                String currencyName = recharge.getCurrencyName();

                String s = filmDramaSeries.getPrice().toBigInteger().toString() + currencyName;
                if (filmDramaMember.getTotalBalance().compareTo(filmDramaSeries.getPrice()) < 0) {
                    //总余额不足
                    msg = "您的余额不足！";
                    return Result.balanceError(msg);
                }
                msg = "消费" + s + "！";
                editBuyDramaSeries(filmDramaSeries, filmDramaMember, OrderConstant.PAY_TYPE_1, OrderConstant.PAYMENT_METHOD_YUE);
            }
        }
        return Result.OK(msg);
    }


    private void editBuyDramaSeries(DramaSeriesVo filmDramaSeries, FilmDramaMember filmDramaMember, Integer payType, String payMethod) {
        String code = OrderUtils.orderCode(Constant.PAY_ORDER_FORM_BUY, filmDramaMember.getTenantId());
        BigDecimal price = filmDramaSeries.getPrice();
        Date date = new Date();

        //解锁类型为单集解锁时 计算余额
        if (OrderConstant.PAY_TYPE_1.equals(payType)) {
            //总余额足够 总余额 = 总余额 - 消费金额
            BigDecimal totalBalance = filmDramaMember.getTotalBalance().subtract(price);
            filmDramaMember.setTotalBalance(totalBalance);
            // 先计算赠送余额
            if (filmDramaMember.getGiftsBalance().compareTo(price) >= 0) {
                //赠送余额足够 赠送余额 = 赠送余额 - 消费金额
                BigDecimal subtract = filmDramaMember.getGiftsBalance().subtract(price);
                filmDramaMember.setGiftsBalance(subtract);
            } else if (filmDramaMember.getUnrealBalance().compareTo(price) >= 0) {//赠送余额不足 用充值余额计算
                //充值余额 = 充值余额 - 消费金额 + 赠送余额
                //赠送余额清零
                BigDecimal subtract = filmDramaMember.getUnrealBalance().subtract(price);
                BigDecimal add = filmDramaMember.getGiftsBalance().add(subtract);
                filmDramaMember.setUnrealBalance(add);
                filmDramaMember.setGiftsBalance(new BigDecimal(0));
            } else {//充值余额不足 用总余额计算
                //充值余额 = 总余额 - 消费金额
                //赠送余额清零
                filmDramaMember.setUnrealBalance(totalBalance);
                filmDramaMember.setGiftsBalance(new BigDecimal(0));
            }
            BigDecimal add = filmDramaMember.getAccumulatedConsumption().add(price);
            filmDramaMember.setAccumulatedConsumption(add);
            filmDramaMemberService.updateById(filmDramaMember);
        }

        //生成一个消费订单记录
        OrderPayRecharge orderPayRecharge = new OrderPayRecharge();
        orderPayRecharge.setOrderSn(code);
        orderPayRecharge.setPayMoney(price);
        orderPayRecharge.setFilmDramaId(filmDramaSeries.getFilmDramaId());
        orderPayRecharge.setDramaName(filmDramaSeries.getDramaName());
        orderPayRecharge.setDramaSeriesId(filmDramaSeries.getId());
        orderPayRecharge.setDramaSeriesName(filmDramaSeries.getName());
        orderPayRecharge.setDramaSeries(filmDramaSeries.getDramaSeries());
        orderPayRecharge.setDepartName(filmDramaSeries.getProducerName());
        orderPayRecharge.setTenantId(filmDramaSeries.getTenantId());
        orderPayRecharge.setSysOrgCode(filmDramaSeries.getSysOrgCode());
        orderPayRecharge.setPayTime(date);
        orderPayRecharge.setPayMethod(payMethod);
        orderPayRecharge.setPayStatus(OrderConstant.PAY_STATUS_ALREADY);
        orderPayRecharge.setGenerateTime(date);
        orderPayRecharge.setMemberId(filmDramaMember.getId());
        orderPayRecharge.setMemberName(filmDramaMember.getMemberName());
        orderPayRecharge.setDelFlag(CommonConstant.DEL_FLAG_0);
        orderPayRecharge.setCreateTime(date);
        //操作会员余额 消费类型(1-单集,2-广告解锁)
        orderPayRecharge.setPayType(payType);

        orderPayRechargeMapper.insert(orderPayRecharge);

    }

    private void getUnlockNumber(Integer seriesSeries, DramaSeriesVo filmDramaSeries, FilmDramaMember filmDramaMember) {
        Integer unlockNumber = filmDramaSeries.getUnlockNumber();
        Integer unlockFreeEnd = filmDramaSeries.getUnlockFreeEnd();

        int q = seriesSeries + unlockNumber;
        int w = q - 1;
        int e = unlockFreeEnd - seriesSeries;
        if (unlockFreeEnd.compareTo(w) < 0) {
            unlockNumber = e;
        }
        for (int i = 0; i < unlockNumber; i++) {
            editBuyDramaSeries(filmDramaSeries, filmDramaMember, OrderConstant.PAY_TYPE_2, OrderConstant.PAYMENT_METHOD_GG);
        }
    }

    @Override
    public Integer getUnlockUpperLimit(String sysOrgCode, String memberId) {
        OrderPayRecharge orderPayRecharge = new OrderPayRecharge();
        orderPayRecharge.setSysOrgCode(sysOrgCode);
        orderPayRecharge.setMemberId(memberId);
        orderPayRecharge.setPayStatus(OrderConstant.PAY_STATUS_ALREADY);
        orderPayRecharge.setPayType(OrderConstant.PAY_TYPE_2);
        return orderPayRechargeMapper.getUnlockUpperLimit(orderPayRecharge);
    }

}
