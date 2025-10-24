package org.jeecg.modules.basics.common.constant;

public class Constant {

    //支付类型(1-APP支付,2-JSAPI支付,3-Native支付,4-H5支付)
    public static final Integer PAY_TYPE_APP = 1;
    public static final Integer PAY_TYPE_JSAPI = 2;
    public static final Integer PAY_TYPE_NATIVE = 3;
    public static final Integer PAY_TYPE_H5 = 4;

    //支付订单区分标识
    public static final String PAY_ORDER_FORM_VIP = "VIP";//vip充值标识
    public static final String PAY_ORDER_FORM_XLB = "XLB";//余额虚拟币标识
    public static final String PAY_ORDER_FORM_BUY = "BUY";//购买剧集标识

    //支付平台类型(1.小程序,2.公众号)
    public static final Integer RUN_PROGRAM_TYPE_XCX = 1;//小程序
    public static final Integer RUN_PROGRAM_TYPE_GZH = 2;//公众号



    /**
     * 微信支付返回状态码
     */
    public static final String WX_RETURN_CODE="return_code";
    /**
     * 微信支付成功标识
     */
    public static final String WX_PAY_SUCCESS="SUCCESS";

    //支付环境(0-正式环境 1-沙箱环境)
    public static final Integer PAYMENT_ENV_FORMAL = 0;
    public static final Integer PAYMENT_ENV_SANDBOX = 1;

}
