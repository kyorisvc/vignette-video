package org.jeecg.modules.wxApi.common.wechat.controller;

import cn.hutool.json.JSONObject;
import lombok.extern.slf4j.Slf4j;
import org.jeecg.modules.basics.common.util.WeChatClient;
import org.jeecg.modules.basics.common.util.wexin.AesException;
import org.jeecg.modules.wxApi.film.service.IFilmDramaSeriesService;
import org.jeecg.modules.wxApi.film.service.IFilmDramaService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.Map;

/**
 * 微信事件监听，媒资上传和审核是异步程序，微信那边完成之后会走这个接口来下发通知
 */
@RestController
@RequestMapping("noauth/wx/event")
@Slf4j
public class WxEventListner {

    @Value("${wechat.appId}")
    private String appId;
    @Value("${wechat.msgToken}")
    private String msgToken;
    @Value("${wechat.encodingAesKey}")
    private String encodingAesKey;

    @Resource
    private IFilmDramaSeriesService filmDramaSeriesService;
    @Resource
    private IFilmDramaService filmDramaService;


    /**
     * 微信事件域名验证接口
     *
     * @return
     */
    @GetMapping
    public String WechatEventMessageCallback(String signature, String timestamp,
                                             String nonce, String echostr) {
        String sign = WeChatClient.signatureInValid(msgToken, timestamp, nonce);
        if (signature.equals(sign)) {
            return echostr;
        }
        return "error";
    }

    /**
     * 消息接收接口
     *
     * @return
     */
    @PostMapping
    public String WechatEventMessageReceive(String signature, String timestamp,
                                            String nonce, String openid,
                                            String encrypt_type,
                                            String msg_signature,
                                            @RequestBody Map<String, String> requestBody) throws AesException {

        log.info("监听到微信事件通知，开始处理：{}", requestBody);
        // 签名验证以及数据解密得到明文数据,只要中间没报错，那基本就是正常的
        JSONObject event = WeChatClient.parseEventRequestBody(requestBody, msgToken, encodingAesKey, appId,
                timestamp, nonce, msg_signature);
        log.info("事件内容:{}", event);
        // 自己的业务在这扩展,根据返回的Event字段来判断是哪个事件通知，然后调取对应的方法处理业务
        // 解密后的数据格式：{"ToUserName":"gh_1901bcd3799a","FromUserName":"oPwSt6yZcyOuy8DCJTReGYAN4QJU","CreateTime":1717137813,"MsgType":"event","Event":"debug_demo","debug_str":"测试测试"}
        if (event.getStr("Event").equals("secvod_upload_event")) {
            // 媒资上传完成事件，不能直接使用这个数据，特么的他没有返回媒资ID，返回的是个任务ID，这叼毛
//            JSONObject data = event.getJSONObject("upload_event");
            filmDramaSeriesService.checkSynchronousStatus();
        } else if (event.getStr("Event").equals("secvod_audit_event")) {
            // 审核完成事件
            JSONObject data = event.getJSONObject("audit_event");
            filmDramaService.wexinAuditEventDrama(data);
        }

        return "success";
    }
}
