package org.jeecg.modules.basics.order.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.jeecg.common.constant.CommonConstant;
import org.jeecg.modules.basics.allocat.entity.AllocatVipPackage;
import org.jeecg.modules.basics.allocat.util.ObtainUserUtils;
import org.jeecg.modules.basics.common.constant.Constant;
import org.jeecg.modules.basics.member.service.IFilmDramaMemberService;
import org.jeecg.modules.basics.order.constant.OrderConstant;
import org.jeecg.modules.basics.order.entity.OrderVipRecharge;
import org.jeecg.modules.basics.order.mapper.OrderVipRechargeMapper;
import org.jeecg.modules.basics.order.service.IOrderVipRechargeService;
import org.jeecg.modules.basics.order.vo.OrderRechargeVo;
import org.jeecg.modules.basics.publicize.service.IPublicizeRecordService;
import org.jeecg.modules.basics.vo.OrderVipRechargeVo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * @Description: VIP充值
 * @Author: jeecg-boot
 * @Date:   2024-05-09
 * @Version: V1.0
 */
@Service
public class OrderVipRechargeServiceImpl extends ServiceImpl<OrderVipRechargeMapper, OrderVipRecharge> implements IOrderVipRechargeService {

    @Resource
    private OrderVipRechargeMapper orderVipRechargeMapper;
    @Resource
    private IFilmDramaMemberService filmDramaMemberService;
    @Resource
    private IPublicizeRecordService publicizeRecordService;

    @Override
    public List<OrderVipRecharge> queryList(OrderVipRecharge orderVipRecharge) {
        orderVipRecharge.setSysOrgCode(ObtainUserUtils.getUser().getOrgCode());
        return orderVipRechargeMapper.queryList(orderVipRecharge);
    }

    /**
     * @description: 根据会员id查询VIP充值订单
     * @author hy
     * @date 2024/5/16 18:10
     */
    @Override
    public List<OrderVipRecharge> orderVipRechargeList(String memberId) {
        return orderVipRechargeMapper.orderVipRechargeList(memberId);
    }

    @Override
    public void editOrderVipRecharge(String orderSn) {
        QueryWrapper<OrderVipRecharge> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("order_sn", orderSn);
        OrderVipRecharge orderVipRecharge = orderVipRechargeMapper.selectOne(queryWrapper);
        //xPayOrderNotify(orderVipRecharge);
        if (orderVipRecharge.getPayStatus().equals(OrderConstant.PAY_STATUS_NOT)) {
            orderVipRecharge.setPayTime(new Date());
            orderVipRecharge.setPayStatus(OrderConstant.PAY_STATUS_ALREADY);
            String memberId = orderVipRecharge.getMemberId();

            //充值成功 添加分成记录信息
            OrderVipRechargeVo vo = new OrderVipRechargeVo();
            vo.setSysOrgCode(orderVipRecharge.getSysOrgCode());
            vo.setMemberId(memberId);
            vo.setOrderSn(orderVipRecharge.getOrderSn());
            vo.setUnrealMoney(orderVipRecharge.getUnrealMoney());
            vo.setPayMethod(orderVipRecharge.getPayMethod());
            vo.setPayTime(orderVipRecharge.getPayTime());
            publicizeRecordService.editPublicizeData(vo);

            //修改会员到期时间等
            OrderRechargeVo orderRechargeVo = new OrderRechargeVo();
            orderRechargeVo.setMemberId(memberId);
            orderRechargeVo.setPackageDuration(orderVipRecharge.getPackageDuration());
            orderRechargeVo.setPackageType(orderVipRecharge.getPackageType());
            orderRechargeVo.setEditType(Constant.PAY_ORDER_FORM_VIP);
            filmDramaMemberService.editDramaMember(orderRechargeVo);

            orderVipRechargeMapper.updateById(orderVipRecharge);
        }
    }

    //生成一个未支付的VIP充值记录
    @Override
    public void insertOrderVipRecharge(AllocatVipPackage allocatVipPackage,
                                       String code, BigDecimal packageMoney,
                                       String memberId, String memberName,
                                       String payMethod){
        Date date = new Date();
        //生成一个未支付的VIP充值记录
        OrderVipRecharge orderVipRecharge = new OrderVipRecharge();
        orderVipRecharge.setOrderSn(code);
        orderVipRecharge.setUnrealMoney(packageMoney);
        orderVipRecharge.setPackageId(allocatVipPackage.getId());
        orderVipRecharge.setPayMethod(payMethod);
        orderVipRecharge.setPayStatus(OrderConstant.PAY_STATUS_NOT);
        orderVipRecharge.setGenerateTime(date);
        orderVipRecharge.setMemberId(memberId);
        orderVipRecharge.setMemberName(memberName);
        orderVipRecharge.setPackageType(allocatVipPackage.getPackageType());
        orderVipRecharge.setPackageDuration(allocatVipPackage.getPackageDuration());
        orderVipRecharge.setTenantId(allocatVipPackage.getTenantId());
        orderVipRecharge.setSysOrgCode(allocatVipPackage.getSysOrgCode());
        orderVipRecharge.setDelFlag(CommonConstant.DEL_FLAG_0);
        orderVipRecharge.setCreateTime(date);
        orderVipRechargeMapper.insert(orderVipRecharge);
    }

    //充值会员或充值余额推送消息
//    private void xPayOrderNotify(OrderVipRecharge orderVipRecharge) {
//        String sysOrgCode = orderVipRecharge.getSysOrgCode();
//        String orderNo = orderVipRecharge.getOrderSn();
//        String memberId = orderVipRecharge.getMemberId();
//        String packageId = orderVipRecharge.getPackageId();
//        String currentTime = System.currentTimeMillis() / 1000 + "";
//
//        String openid = filmDramaMemberService.getById(memberId).getWeixinOpenid();
//        QueryWrapper<AllocatVirtualPayment> pWrapper = new QueryWrapper<>();
//        pWrapper.eq("sys_org_code", sysOrgCode).eq("virtual_pay_status", 1);
//        AllocatVirtualPayment param = allocatVirtualPaymentService.getOne(pWrapper);
//
//        PaopBodyVo paopBodyVo = new PaopBodyVo();
//        paopBodyVo.setEnv(param.getEnv());
//        paopBodyVo.setOpenid(openid);
//        paopBodyVo.setOrder_id(orderNo);
//        String queryOrder = PropApi.getQueryOrder(param, paopBodyVo);
//
//        VirtualOrderPayVo virtualOrderPayVo = new JSONObject(queryOrder).getBean("order", VirtualOrderPayVo.class);
//
//        JSONObject body = new JSONObject();
//        JSONObject WeChatPayInfo = new JSONObject();
//
//
//        WeChatPayInfo.putOpt("MchOrderNo", virtualOrderPayVo.getOrder_id())
//                .putOpt("TransactionId", virtualOrderPayVo.getWxpay_order_id())
//                .putOpt("PaidTime", virtualOrderPayVo.getPaid_time());
//
//        body.putOpt("ToUserName", param.getAppProtoId()).putOpt("FromUserName", openid)
//                .putOpt("CreateTime", currentTime).putOpt("MsgType", "event").putOpt("OpenId", openid)
//                .putOpt("OutTradeNo", virtualOrderPayVo.getOrder_id()).putOpt("Env", param.getEnv())
//                .putOpt("WeChatPayInfo", WeChatPayInfo);
//
//        JSONObject GoodsInfo = new JSONObject();
//        GoodsInfo.putOpt("ProductId", packageId).putOpt("Quantity", 1).putOpt("OrigPrice", virtualOrderPayVo.getOrder_fee())
//                .putOpt("ActualPrice", virtualOrderPayVo.getPaid_fee()).putOpt("Attach", "充值会员成功！");
//        body.putOpt("Event", "xpay_goods_deliver_notify").putOpt("GoodsInfo", GoodsInfo);
//        PropApi.getGoodsDeliverNotify(param, body.toString());
//
//    }

}
