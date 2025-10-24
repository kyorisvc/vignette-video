package org.jeecg.modules.basics.order.constant;

public interface OrderConstant {

    /**
     * 支付方式
     */
    String PAYMENT_METHOD_WX = "微信支付";
    String PAYMENT_METHOD_DY = "抖音支付";
    String PAYMENT_METHOD_KWAI = "快手支付";
    String PAYMENT_METHOD_YUE = "余额支付";
    String PAYMENT_METHOD_GG = "广告解锁";

    String PAY_METHOD_WX = "wxpay";
    String PAY_METHOD_ZFB = "alipay";

    /**
     * 支付状态
     */
    Integer PAY_STATUS_ALREADY = 1;//已支付
    Integer PAY_STATUS_NOT = 2;//未支付

    /*
    * 套餐模式(0-天,11-周,2-月,3-年)
    */
    String PACKAGE_TYPE_1 = "0";
    String PACKAGE_TYPE_2 = "1";
    String PACKAGE_TYPE_3 = "2";
    String PACKAGE_TYPE_4 = "3";

   /*
   * 消费类型(0-单集,1-广告解锁,2-VIP会员)
   */
    Integer PAY_TYPE_1 = 1;
    Integer PAY_TYPE_2 = 2;
    Integer PAY_TYPE_3 = 3;

    /**
     * 扣费设置（1.开启，2.关闭）
     */
    Integer RENEW_STATUS_K = 1;//开启
    Integer RENEW_STATUS_G = 2;//关闭

    /**
     * 解锁模式(1-广告解锁,2-付费解锁)
     */
    String UNLOCK_MODE_GG = "1";//广告解锁
    String UNLOCK_MODE_FF = "2";//付费解锁


}
