package org.jeecg.modules.basics.allocat.vo;

/**
 * @Author：WangYongNian
 * @Date：2022-09-19 21:35
 */
public class WxPayResponse {

    /**
     * 调用状态
     */
    public static final String ERR_CODE_SUCCESS = "SUCCESS";

    /**
     * 新订单
     */
    public static final String NEW_ORDER = "NEW_ORDER";

    /**
     * 不明确的交易状态
     */
    public static final String UNKNOWN = "UNKNOWN";

    /**
     * 支付超时
     */
    public static final String TRADE_CLOSED = "TRADE_CLOSED";

    /**
     * 交易创建，等待买家付款。
     */
    public static final String WAIT_BUYER_PAY = "WAIT_BUYER_PAY";

    /**
     * 支付成功
     */
    public static final String TRADE_SUCCESS = "TRADE_SUCCESS";

    /**
     * 订单转入退货流程
     */
    public static final String TRADE_REFUND = "TRADE_REFUND";

    public static final String MINIDEFAULT = "MINIDEFAULT";

}
