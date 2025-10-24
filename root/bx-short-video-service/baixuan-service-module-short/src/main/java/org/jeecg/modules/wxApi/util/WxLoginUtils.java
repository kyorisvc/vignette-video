package org.jeecg.modules.wxApi.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;
import org.jeecg.common.exception.JeecgBootException;
import org.jeecg.modules.wxApi.util.weixin.sdk.HttpKit;
import org.jeecg.modules.wxApi.util.weixin.sdk.PaymentKit;
import org.jeecg.modules.wxApi.vo.DramaMemberVo;
import org.jeecg.modules.wxApi.vo.WxLoginVo;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class WxLoginUtils {

    public static String getSessionKeyOrOpenId(DramaMemberVo dramaMemberVo) {
        String grant_type = "authorization_code";
        String request_url ="https://api.weixin.qq.com/sns/jscode2session";
        Map<java.lang.String, java.lang.String> requestUrlParam = new HashMap<>();
        requestUrlParam.put("appid", dramaMemberVo.getAppId());
        requestUrlParam.put("secret", dramaMemberVo.getAppSecret());
        requestUrlParam.put("js_code", dramaMemberVo.getCode());
        requestUrlParam.put("grant_type", grant_type);
        // 发送post请求读取调用微信接口获取openid用户唯一标识
        return HttpKit.get(request_url, requestUrlParam);
    }

    public static WxLoginVo parseUserInfo(DramaMemberVo dramaMemberVo) throws Exception {
        String response = getSessionKeyOrOpenId(dramaMemberVo);
        ObjectMapper objectMapper = new ObjectMapper();
        WxLoginVo wxLoginVo = objectMapper.readValue(response, WxLoginVo.class);
        Optional.ofNullable(wxLoginVo.getOpenid()).orElseThrow(() -> new JeecgBootException(wxLoginVo.getErrcode() + ":" + wxLoginVo.getErrmsg()));
        return wxLoginVo;
    }


}
