package org.jeecg.modules.basics.allocat.vo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * 微信支付回调Vo
 */
@Data
public class CallbackVo {

    /** 商户订单号 */
    private String merOrderId;
    /** 支付时间 */
    private String payTime;
    /** 买家付款的金额 */
    private BigDecimal buyerCashPayAmt;
    /** 转接系统 */
    private String connectSys;
    /** 响应消息 */
    private String errMsg;
    /** 状态 */
    private String errCode;
    /** 商户名称 */
    private String merName;
    /** 商户号 */
    private String mid;
    /** 终端号 */
    private String tid;
    /** 开票金额 */
    private BigDecimal invoiceAmount;
    /** 结算日期 */
    private String settleDate;
    /** 资金渠道 */
    private String billFunds;
    /** 卖家ID */
    private String buyerId;
    /** 实收金额 */
    private BigDecimal receiptAmount;
    /** 渠道优惠金额 */
    private BigDecimal couponAmount;
    /** 支付渠道商户号 */
    private String targetMid;
    /** 资金渠道说明 */
    private String billFundsDesc;
    /** 卖家子ID */
    private String subBuyerId;
    /** 渠道订单号 */
    private String targetOrderId;
    /** == */
    private String status;
    /** 调用状态 */
    private String targetStatus;
    /** 系统交易流水号 */
    private String seqId;
    /** 支付渠道 */
    private String targetSys;
    /** 支付银行卡 */
    private String bankInfo;
    /** 订单金额 */
    private BigDecimal totalAmount;
    /** 响应时间 */
    private String responseTimestamp;
    /** 实付金额 */
    private BigDecimal buyerPayAmount;
    /** 业务类型 */
    private String instMid;
    /** 附加数据 */
    private String attachedData;
    /** 支付银行信息 */
    private String bankCardNo;
    /** 退款金额 */
    private BigDecimal refundAmount;
    /** 买家用户名 */
    private String buyerUsername;
    /** 支付银行卡参考号 */
    private String refId;
    /** 退款说明 */
    private String refundDesc;
    /** 随机key */
    private String sjKey;
    /** 签名 */
    private String sign;
    /** 商户出资优惠金额 */
    private BigDecimal couponMerchantContribute;
    /** 其他出资优惠金额 */
    private BigDecimal couponOtherContribute;
    /** 微信活动ID */
    private String activityIds;
    /** 退货渠道订单号 */
    private String refundTargetOrderId;
    /** 退货时间 */
    private String refundPayTime;
    /** 结算日期 */
    private String refundSettleDate;
    /** 订单详情 */
    private String orderDesc;
    /** 订单创建时间 */
    private String createTime;
    /** 商户UUID */
    private String mchntUuid;
    /** 商户所属分支机构代码 */
    private String subInst;
    /** 联盟优惠金额 */
    private String yxlmAmount;
    /** 退货外部订单号 */
    private String refundExtOrderId;
    /** 商品交易单号 */
    private String goodsTradeNo;
    /** 外部订单号 */
    private String extOrderId;
    /** 担保交易状态 */
    private String secureStatus;
    /** 担保交易金额 */
    private String completeAmount;
    /** 退货订单号 */
    private String refundOrderId;
}
