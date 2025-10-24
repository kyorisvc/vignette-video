package org.jeecg.modules.basics.order.constant;

public enum OrderConstantEnum {

    PAY_METHOD_WX("wxpay", "微信支付"), PAY_METHOD_ZFB("alipay", "支付宝支付");

    private final String key;
    private final String value;

    OrderConstantEnum(String key, String value) {
        this.key = key;
        this.value = value;
    }

    public String getKey() {
        return key;
    }

    public String getValue() {
        return value;
    }
}
