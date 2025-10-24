package org.jeecg.modules.basics.allocat.util.propUtil;


import cn.hutool.core.util.ObjectUtil;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import lombok.extern.slf4j.Slf4j;
import org.jeecg.common.exception.JeecgBootException;
import org.jeecg.common.util.RedisUtil;
import org.jeecg.modules.basics.allocat.entity.AllocatVirtualPayment;
import org.jeecg.modules.basics.allocat.vo.PaopBodyVo;
import org.jeecg.modules.basics.common.constant.RedisKeyConstant;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import java.util.List;
import java.util.Optional;

import static org.jeecg.modules.basics.common.util.WeChatClient.getAccessToken;

/****************************************************
 *
 * 微信虚拟道具api
 *
 * @author majker
 * @version 1.0
 **************************************************/

@Component
@Slf4j
public class PropApi {

    // 文档地址：https://developers.weixin.qq.com/miniprogram/dev/platform-capabilities/industry/virtual-payment.html#_2-3-%E6%9C%8D%E5%8A%A1%E5%99%A8API
    //启动批量上传道具任务API
    public static String START_UPLOAD_GOODS = "https://api.weixin.qq.com/xpay/start_upload_goods?access_token=ACCESS_TOKEN&pay_sig=PAY_SIG";
    public static String START_UPLOAD_GOODS_URL = "/xpay/start_upload_goods";
    //查询批量上传道具任务API
    public static String QUERY_UPLOAD_GOODS = "https://api.weixin.qq.com/xpay/query_upload_goods?access_token=ACCESS_TOKEN&pay_sig=PAY_SIG";
    public static String QUERY_UPLOAD_GOODS_URL = "/xpay/query_upload_goods";
    //启动批量发布道具任务API
    public static String START_PUBLISH_GOODS = "https://api.weixin.qq.com/xpay/start_publish_goods?access_token=ACCESS_TOKEN&pay_sig=PAY_SIG";
    public static String START_PUBLISH_GOODS_URL = "/xpay/start_publish_goods";
    //查询批量发布道具任务API
    public static String QUERY_PUBLISH_GOODS = "https://api.weixin.qq.com/xpay/query_publish_goods?access_token=ACCESS_TOKEN&pay_sig=PAY_SIG";
    public static String QUERY_PUBLISH_GOODS_URL = "/xpay/query_publish_goods";
    //查询用户代币余额
    public static String QUERY_USER_BALANCE = "https://api.weixin.qq.com/xpay/query_user_balance?access_token=ACCESS_TOKEN&pay_sig=PAY_SIG";
    public static String QUERY_USER_BALANCE_URL = "/xpay/query_user_balance";
    //扣除用户代币余额
    public static String CURRENCY_PAY = "https://api.weixin.qq.com/xpay/currency_pay?access_token=ACCESS_TOKEN&pay_sig=PAY_SIG";
    public static String CURRENCY_PAY_URL = "/xpay/currency_pay";
    //代币支付退款(currency_pay接口的逆操作)
    public static String CANCEL_CURRENCY_PAY = "https://api.weixin.qq.com/xpay/cancel_currency_pay?access_token=ACCESS_TOKEN&pay_sig=PAY_SIG";
    public static String CANCEL_CURRENCY_PAY_URL = "/xpay/cancel_currency_pay";
    //代币赠送
    public static String PRESENT_CURRENCY = "https://api.weixin.qq.com/xpay/present_currency?access_token=ACCESS_TOKEN&pay_sig=PAY_SIG";
    public static String PRESENT_CURRENCY_URL = "/xpay/present_currency";
    //查询创建的订单（现金单，非代币单）
    public static String QUERY_ORDER = "https://api.weixin.qq.com/xpay/query_order?access_token=ACCESS_TOKEN&pay_sig=PAY_SIG";
    public static String QUERY_ORDER_URL = "/xpay/query_order";
    //道具发货推送
    public static String GOODS_DELIVER_NOTIFY = "https://api.weixin.qq.com/xpay/goods_deliver_notify?access_token=ACCESS_TOKEN&pay_sig=PAY_SIG";
    public static String GOODS_DELIVER_NOTIFY_URL = "/xpay/goods_deliver_notify";
    //代币支付推送
    public static String COIN_PAY_NOTIFY = "https://api.weixin.qq.com/xpay/coin_pay_notify?access_token=ACCESS_TOKEN&pay_sig=PAY_SIG";
    public static String COIN_PAY_NOTIFY_URL = "/xpay/coin_pay_notify";

    @Resource
    private RedisUtil redisUtil;

    public static RedisUtil redis;

    @Resource
    private PropInfoUtils propInfoUtils;

    private static PropInfoUtils propInfo;

    @PostConstruct
    private void init() {
        redis = this.redisUtil;
    }
    @PostConstruct
    private void initPropInfo() {
        propInfo = this.propInfoUtils;
    }

   /*
   * 启动批量上传道具任务
   * */
    public static String getStartUploadGoods(List<String> idAndSecret, String body) {
        String requestUrl = getRequestUrl(idAndSecret, START_UPLOAD_GOODS, body, START_UPLOAD_GOODS_URL);
        String post = HttpUtil.post(requestUrl, body);
        System.out.print("启动批量上传道具任务返回结果"+ post);
        delRedis(post, idAndSecret);
        return post;
    }

   /*
   * 查询批量上传道具任务
   * */
    public static String getQueryUploadGoods(List<String> idAndSecret, String body) {
        String requestUrl = getRequestUrl(idAndSecret, QUERY_UPLOAD_GOODS, body, QUERY_UPLOAD_GOODS_URL);
        String post = HttpUtil.post(requestUrl, body);
        System.out.print("查询批量上传道具任务返回结果"+ post);
        delRedis(post, idAndSecret);
        return post;
    }

   /*
   * 启动批量发布道具任务
   * */
    public static String getStartPublishGoods(List<String> idAndSecret, String body) {
        String requestUrl = getRequestUrl(idAndSecret, START_PUBLISH_GOODS, body, START_PUBLISH_GOODS_URL);
        String post = HttpUtil.post(requestUrl, body);
        System.out.print("启动批量发布道具任务返回结果"+ post);
        delRedis(post, idAndSecret);
        return post;
    }

   /*
   * 查询批量发布道具任务
   * */
    public static String getQueryPublishGoods(List<String> idAndSecret, String body) {
        String requestUrl = getRequestUrl(idAndSecret, QUERY_PUBLISH_GOODS, body, QUERY_PUBLISH_GOODS_URL);
        String post = HttpUtil.post(requestUrl, body);
        System.out.print("查询批量发布道具任务返回结果"+ post);
        delRedis(post, idAndSecret);
        return post;
    }

    //获取access_token和pay_sig 拼接url
    public static String getRequestUrl(List<String> idAndSecret, String url, String bodyString, String uri){
        String appKey = idAndSecret.get(2);
        log.info("开始获取虚拟支付calcPaySig");
        Object calcPaySig = redis.get(RedisKeyConstant.CALC_PAY_SIG + appKey);
        if (ObjectUtil.isNotNull(calcPaySig)) {
            return String.valueOf(calcPaySig);
        }
        String pay_sig = PropPaySinUtils.calcPaySig(uri, bodyString, idAndSecret.get(2));
        String accessToken = Optional.ofNullable(getAccessToken(idAndSecret.get(0), idAndSecret.get(1)))
                .orElseThrow(() -> new JeecgBootException("获取查询token失败"));
        return url.replace("ACCESS_TOKEN", accessToken).replace("PAY_SIG", pay_sig);
    }

    //请求失败删除缓存
    public static void delRedis(String post, List<String> idAndSecret){
        String appKey = idAndSecret.get(2);
        String appId = idAndSecret.get(0);
        JSONObject data = JSONUtil.parseObj(post);
        if (ObjectUtil.isNull(data.getInt("errcode")) || !data.getInt("errcode").equals(0)) {
            log.info("请求失败:{}", post);
            if (data.getStr("errmsg").contains("access_token")) {
                redis.del(RedisKeyConstant.ACCESS_TOKEN + appId);
                redis.del(RedisKeyConstant.CALC_PAY_SIG + appKey);
            }
            log.info(data.getStr("errmsg"));
        }
    }


    /*
     * 查询用户代币余额
     * param 小程序虚拟支付配置
     * paopBodyVo 请求需要的值 openid 用户的openid env 0-正式环境 1-沙箱环境 user_ip 用户ip
     * */
    public static String getQueryUserBalance(AllocatVirtualPayment param, PaopBodyVo paopBodyVo) {
        return outputString(param, paopBodyVo, QUERY_USER_BALANCE, QUERY_USER_BALANCE_URL);
    }

    /*
     * 扣除用户代币余额
     * param 小程序虚拟支付配置
     *
     * paopBodyVo 请求需要的值
     *
     * openid 用户的openid,
     * env 0-正式环境 1-沙箱环境,
     * user_ip 用户ip,
     * amount 支付的代币数量,
     * order_id 订单号,
     * payitem 物品信息记录到账户流水中。如:[{"productid":"物品id", "unit_price": 单价, "quantity": 数量}],
     * remark 备注,
     * device_type 平台类型1-安卓 2-苹果
     * */
    public static String getCurrencyPay(AllocatVirtualPayment param, PaopBodyVo paopBodyVo) {
        return outputString(param, paopBodyVo, CURRENCY_PAY, CURRENCY_PAY_URL);
    }

    /*
     * 代币支付退款
     * param 小程序虚拟支付配置
     * paopBodyVo 请求需要的值
     *
     * openid 用户的openid,
     * env 0-正式环境 1-沙箱环境,
     * user_ip 用户ip,
     * pay_order_id 代币支付(调用currency_pay接口时)时传的order_id
     * amount 退款金额,
     * order_id 本次退款单的单号,
     * device_type 平台类型1-安卓 2-苹果
     * */
    public static String getCancelCurrencyPay(AllocatVirtualPayment param, PaopBodyVo paopBodyVo) {
        return outputString(param, paopBodyVo, CANCEL_CURRENCY_PAY, CANCEL_CURRENCY_PAY_URL);
    }

    /*
     * 代币赠送
     * param 小程序虚拟支付配置
     * paopBodyVo 请求需要的值
     *
     * openid 用户的openid,
     * env 0-正式环境 1-沙箱环境,
     * user_ip 用户ip,
     * amount 赠送金额,
     * order_id 赠送单号,
     * device_type 平台类型1-安卓 2-苹果
     * */
    public static String getPresentCurrency(AllocatVirtualPayment param, PaopBodyVo paopBodyVo) {
        return outputString(param, paopBodyVo, PRESENT_CURRENCY, PRESENT_CURRENCY_URL);
    }

    /*
     * 查询创建的订单
     * param 小程序虚拟支付配置
     * paopBodyVo 请求需要的值
     *
     * openid 用户的openid,
     * env 0-正式环境 1-沙箱环境,
     * order_id 订单号,
     * */
    public static String getQueryOrder(AllocatVirtualPayment param, PaopBodyVo paopBodyVo) {
        return outputString(param, paopBodyVo, QUERY_ORDER, QUERY_ORDER_URL);
    }

    public static String outputString(AllocatVirtualPayment param, PaopBodyVo paopBodyVo, String api, String url){
        String body = getBody(paopBodyVo);
        List<String> idAndSecret = propInfo.getAppIdAndSecretAndKey(param);
        String requestUrl = getRequestUrl(idAndSecret, api, body, url);
        String post = HttpUtil.post(requestUrl, body);
        System.out.print("返回结果"+ post);
        delRedis(post, idAndSecret);
        return post;
    }

    public static String getBody(PaopBodyVo paopBodyVo){
        JSONObject PostDody = new JSONObject();
        if (ObjectUtil.isNotNull(paopBodyVo.getOpenid())
                && ObjectUtil.isNotNull(paopBodyVo.getEnv())) {
            PostDody.putOpt("openid", paopBodyVo.getOpenid()).putOpt("env", paopBodyVo.getEnv());
            if (ObjectUtil.isNotNull(paopBodyVo.getUser_ip())) {
                PostDody.putOpt("user_ip", paopBodyVo.getUser_ip());
            }
            if (ObjectUtil.isNotNull(paopBodyVo.getAmount())) {
                PostDody.putOpt("amount", paopBodyVo.getUser_ip());
            }
            if (ObjectUtil.isNotNull(paopBodyVo.getOrder_id())) {
                PostDody.putOpt("order_id", paopBodyVo.getOrder_id());
            }
            if (ObjectUtil.isNotNull(paopBodyVo.getPay_order_id())) {
                PostDody.putOpt("pay_order_id", paopBodyVo.getPay_order_id());
            }
            if (ObjectUtil.isNotNull(paopBodyVo.getPayitem())) {
                PostDody.putOpt("payitem", paopBodyVo.getPayitem());
            }
            if (ObjectUtil.isNotNull(paopBodyVo.getRemark())) {
                PostDody.putOpt("remark", paopBodyVo.getRemark());
            }
            if (ObjectUtil.isNotNull(paopBodyVo.getDevice_type())) {
                PostDody.putOpt("device_type", paopBodyVo.getDevice_type());
            }
        } else {
            throw new JeecgBootException("未传入需要的值");
        }
        return PostDody.toString();
    }


    //道具发货推送
    public static void getGoodsDeliverNotify(AllocatVirtualPayment param, String body) {
        List<String> idAndSecret = propInfo.getAppIdAndSecretAndKey(param);
        String requestUrl = getRequestUrl(idAndSecret, GOODS_DELIVER_NOTIFY, body, GOODS_DELIVER_NOTIFY_URL);
        String post = HttpUtil.post(requestUrl, body);
        System.out.print("道具发货推送返回结果"+ post);
        delRedis(post, idAndSecret);
    }

    //代币支付推送
    public static void getCoinPayNotify(AllocatVirtualPayment param, String body) {
        List<String> idAndSecret = propInfo.getAppIdAndSecretAndKey(param);
        String requestUrl = getRequestUrl(idAndSecret, COIN_PAY_NOTIFY, body, COIN_PAY_NOTIFY_URL);
        String post = HttpUtil.post(requestUrl, body);
        System.out.print("道具发货推送返回结果"+ post);
        delRedis(post, idAndSecret);
    }

}
