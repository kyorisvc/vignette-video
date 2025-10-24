package org.jeecg.modules.basics.order.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.jeecg.common.constant.CommonConstant;
import org.jeecg.modules.basics.allocat.entity.AllocatRechargePackage;
import org.jeecg.modules.basics.allocat.service.IAllocatRechargePackageService;
import org.jeecg.modules.basics.allocat.util.ObtainUserUtils;
import org.jeecg.modules.basics.common.constant.Constant;
import org.jeecg.modules.basics.member.service.IFilmDramaMemberService;
import org.jeecg.modules.basics.order.constant.OrderConstant;
import org.jeecg.modules.basics.order.entity.OrderAccountRecharge;
import org.jeecg.modules.basics.order.mapper.OrderAccountRechargeMapper;
import org.jeecg.modules.basics.order.service.IOrderAccountRechargeService;
import org.jeecg.modules.basics.order.vo.OrderRechargeVo;
import org.jeecg.modules.basics.publicize.service.IPublicizeRecordService;
import org.jeecg.modules.basics.vo.OrderVipRechargeVo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * @Description: 账户充值
 * @Author: jeecg-boot
 * @Date:   2024-05-09
 * @Version: V1.0
 */
@Service
public class OrderAccountRechargeServiceImpl extends ServiceImpl<OrderAccountRechargeMapper, OrderAccountRecharge> implements IOrderAccountRechargeService {

    @Resource
    private OrderAccountRechargeMapper orderAccountRechargeMapper;
    @Resource
    private IAllocatRechargePackageService allocatRechargePackageService;
    @Resource
    private IFilmDramaMemberService filmDramaMemberService;
    @Resource
    private IPublicizeRecordService publicizeRecordService;

    @Override
    public List<OrderAccountRecharge> queryList(OrderAccountRecharge orderAccountRecharge) {
        orderAccountRecharge.setSysOrgCode(ObtainUserUtils.getUser().getOrgCode());
        return orderAccountRechargeMapper.queryList(orderAccountRecharge);
    }

    @Override
    public void editOrderAccountRecharge(String orderSn) {
        QueryWrapper<OrderAccountRecharge> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("order_sn", orderSn);
        OrderAccountRecharge orderAccountRecharge = orderAccountRechargeMapper.selectOne(queryWrapper);

        if (orderAccountRecharge.getPayStatus().equals(OrderConstant.PAY_STATUS_NOT)) {
            orderAccountRecharge.setPayTime(new Date());
            orderAccountRecharge.setPayStatus(OrderConstant.PAY_STATUS_ALREADY);

            //修改会员金额等
            OrderRechargeVo orderRechargeVo = new OrderRechargeVo();
            orderRechargeVo.setMemberId(orderAccountRecharge.getMemberId());
            orderRechargeVo.setEditType(Constant.PAY_ORDER_FORM_XLB);
            orderRechargeVo.setUnrealMoney(orderAccountRecharge.getUnrealMoney());
            orderRechargeVo.setPurchaseQuantity(orderAccountRecharge.getPurchaseQuantity());
            orderRechargeVo.setGiftQuantity(orderAccountRecharge.getGiftQuantity());
            filmDramaMemberService.editDramaMember(orderRechargeVo);

            //充值成功 添加分成记录信息
            OrderVipRechargeVo orderVipRecharge = new OrderVipRechargeVo();
            orderVipRecharge.setSysOrgCode(orderAccountRecharge.getSysOrgCode());
            orderVipRecharge.setMemberId(orderAccountRecharge.getMemberId());
            orderVipRecharge.setOrderSn(orderAccountRecharge.getOrderSn());
            orderVipRecharge.setUnrealMoney(orderAccountRecharge.getUnrealMoney());
            orderVipRecharge.setPayMethod(orderAccountRecharge.getPayMethod());
            orderVipRecharge.setPayTime(orderAccountRecharge.getPayTime());
            publicizeRecordService.editPublicizeData(orderVipRecharge);

            orderAccountRechargeMapper.updateById(orderAccountRecharge);
        }

    }

    @Override
    public List<OrderAccountRecharge> orderAccountRechargeList(String memberId) {
        return orderAccountRechargeMapper.orderAccountRechargeList(memberId);
    }

    @Override
    public void insertOrderAccountRecharge(AllocatRechargePackage allocatRechargePackage,
                                           String code, BigDecimal packageMoney,
                                           String memberId, String memberName,
                                           String payMethod){
        Date date = new Date();

        //生成一个未支付的账户充值记录
        OrderAccountRecharge orderAccountRecharge = new OrderAccountRecharge();
        orderAccountRecharge.setOrderSn(code);
        orderAccountRecharge.setUnrealMoney(packageMoney);
        orderAccountRecharge.setPurchaseQuantity(allocatRechargePackage.getActualReceipt().subtract(allocatRechargePackage.getGiftCoins()));
        orderAccountRecharge.setGiftQuantity(allocatRechargePackage.getGiftCoins());
        orderAccountRecharge.setPayMethod(payMethod);
        orderAccountRecharge.setPayStatus(OrderConstant.PAY_STATUS_NOT);
        orderAccountRecharge.setGenerateTime(date);
        orderAccountRecharge.setMemberId(memberId);
        orderAccountRecharge.setMemberName(memberName);
        orderAccountRecharge.setTenantId(allocatRechargePackage.getTenantId());
        orderAccountRecharge.setSysOrgCode(allocatRechargePackage.getSysOrgCode());
        orderAccountRecharge.setDelFlag(CommonConstant.DEL_FLAG_0);
        orderAccountRecharge.setCreateTime(date);

        orderAccountRechargeMapper.insert(orderAccountRecharge);
    }

}
