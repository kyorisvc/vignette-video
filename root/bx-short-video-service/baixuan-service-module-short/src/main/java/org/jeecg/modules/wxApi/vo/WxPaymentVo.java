package org.jeecg.modules.wxApi.vo;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class WxPaymentVo {

    private Integer platformType;//应用平台类型(1-APP,2-小程序,3-公众号,4-H5)
    private String merchantId;//商户号
    private String merchantCard;//商户证书
    private String merchantKeyCard;//商户Key证书
    private String appId;//AppID
    private String appSecret;//AppSecret
    private String notifyUrl;//回调地址
    private String orderCode;//订单编号
    private String ip;//ip
    private String subOpenId;//用户openId
    private String body;//商品描述
    private BigDecimal money;//支付金额
    private String redirectUrl;//H5跳转链接
    private String Key;//ApiKey
    private Integer tenantId;//租户id
    private String productId;//商品ID
    private String payMethod;//支付方式
}
