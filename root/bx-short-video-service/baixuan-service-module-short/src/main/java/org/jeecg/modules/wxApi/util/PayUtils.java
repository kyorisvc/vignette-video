package org.jeecg.modules.wxApi.util;

import com.alibaba.fastjson.JSON;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.jeecg.modules.basics.common.constant.Constant;
import org.jeecg.modules.wxApi.util.weixin.sdk.PaymentApi;
import org.jeecg.modules.wxApi.util.weixin.sdk.PaymentKit;
import org.jeecg.modules.wxApi.util.weixin.sdk.WXPayUtil;
import org.jeecg.modules.wxApi.vo.OrderPayVo;
import org.jeecg.modules.wxApi.vo.WxPaymentVo;

import java.math.BigDecimal;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;


@Slf4j
public class PayUtils {

    /**
     * 微信支付下单
     */
    public static OrderPayVo wxPay(WxPaymentVo wxPaymentVo) throws Exception{
        String appId = wxPaymentVo.getAppId();//APPID或小程序ID
        String notifyUrl = wxPaymentVo.getNotifyUrl();//回调地址
        String mch_id = wxPaymentVo.getMerchantId();//商户号
        //String key = FilePathUtils.readFileByUrl(wxPaymentVo.getMerchantKeyCard());//商户Key证书
        String key = wxPaymentVo.getKey();
        String redirectUrl = wxPaymentVo.getRedirectUrl();//H5跳转链接
        String ip = wxPaymentVo.getIp();
        String orderCode = wxPaymentVo.getOrderCode();
        String subOpenId = wxPaymentVo.getSubOpenId();
        BigDecimal money = wxPaymentVo.getMoney();
        String total_fee = money.multiply(BigDecimal.valueOf(100)).intValue() + "";
        Integer type = wxPaymentVo.getPlatformType();
        String body = wxPaymentVo.getBody();
        String currentTime = System.currentTimeMillis() / 1000 + "";
        String productId = wxPaymentVo.getProductId();//商品ID
        String payMethod = wxPaymentVo.getPayMethod();//支付方式

        Map<String, String> reqParams = new HashMap<>();
        //微信分配的APPID
        reqParams.put("appid", appId);
        //交易类型
        if(type.equals(Constant.PAY_TYPE_JSAPI)){
            reqParams.put("trade_type", "JSAPI");
            //用户标识
            reqParams.put("openid", subOpenId);
        }else if(type.equals(Constant.PAY_TYPE_H5)){
            reqParams.put("trade_type", "MWEB");
        }else if(type.equals(Constant.PAY_TYPE_APP)){
            reqParams.put("trade_type", "APP");
        }else if(type.equals(Constant.PAY_TYPE_NATIVE)){
            reqParams.put("trade_type", "NATIVE");
            reqParams.put("product_id", productId);
        }
        //微信支付分配的商户号
        reqParams.put("mch_id", mch_id);
        //随机字符串
        reqParams.put("nonce_str", currentTime);
        //签名类型
        reqParams.put("sign_type", "MD5");
        //充值订单 商品描述
        reqParams.put("body", body);
        //商户订单编号
        reqParams.put("out_trade_no", orderCode);
        //订单总金额，单位为分
        reqParams.put("total_fee", total_fee);
        //终端IP
        reqParams.put("spbill_create_ip", ip);
        //通知地址
        reqParams.put("notify_url", notifyUrl);
        //签名
        String sign = WXPayUtil.generateSignature(reqParams, key);
        reqParams.put("sign", sign);
        //调用支付定义下单API,返回预付单信息 prepay_id
        log.info(JSON.toJSONString(reqParams));
        String xmlResult = PaymentApi.pushOrder(reqParams);
        log.info(xmlResult);
        Map<String, String> result = PaymentKit.xmlToMap(xmlResult);
        //预付单信息
        String prepay_id = result.get("prepay_id");
        String nonceStr = System.currentTimeMillis() + "";
        //小程序调起支付数据签名
        Map<String, String> packageParams = new HashMap<String, String>();
        packageParams.put("appId", reqParams.get("appid"));
        packageParams.put("timeStamp", currentTime);
        packageParams.put("nonceStr", nonceStr);
        packageParams.put("package", "prepay_id=" + prepay_id);
        packageParams.put("signType", "MD5");
        String packageSign = WXPayUtil.generateSignature(packageParams, key);
        packageParams.put("paySign", packageSign);
        if (type.equals(Constant.PAY_TYPE_H5)) {
            packageParams.put("mwebUrl", result.get("mweb_url") + "&redirect_url="+ URLEncoder.encode(redirectUrl, "GBK"));
        }
        if (type.equals(Constant.PAY_TYPE_NATIVE)) {
            packageParams.put("codeUrl", result.get("code_url"));
            //商品描述
            packageParams.put("description", body);
            //支付方式
            packageParams.put("provider", payMethod);
            //商户订单编号
            packageParams.put("order_no", orderCode);
            //订单总金额，单位为分
            packageParams.put("total_fee", total_fee);
            // 插件支付单号
            packageParams.put("out_trade_no", currentTime);
        }
        if (type.equals(Constant.PAY_TYPE_APP)) {
            Map<String, String> appMap = new HashMap<>();
            appMap.put("appid", reqParams.get("appid"));
            appMap.put("partnerid", mch_id);
            appMap.put("prepayid", prepay_id);
            appMap.put("package", "Sign=WXPay");
            appMap.put("noncestr", nonceStr);
            appMap.put("timestamp", currentTime);
            String appSign = WXPayUtil.generateSignature(appMap, key);
            packageParams.put("paySign", appSign);
            packageParams.put("partnerId", mch_id);
        }
        log.info("支付返回结果集:{}" ,packageParams.toString());
        ObjectMapper mapper = new ObjectMapper();
        return mapper.readValue(mapper.writeValueAsString(packageParams), OrderPayVo.class);
    }
}