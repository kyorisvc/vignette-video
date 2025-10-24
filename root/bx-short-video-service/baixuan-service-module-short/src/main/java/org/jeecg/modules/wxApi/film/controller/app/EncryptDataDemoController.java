package org.jeecg.modules.wxApi.film.controller.app;

import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import org.jeecg.common.api.vo.Result;
import org.jeecg.modules.basics.common.util.AESUtil;
import org.jeecg.modules.basics.common.util.WeChatClient;
import org.jeecg.modules.basics.common.vo.MeiziInfoVo;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/noauth/encrypt")
public class EncryptDataDemoController {



    @GetMapping("demo")
    public Result<?> getEncryptData(@RequestParam("code") String code,@RequestParam("end") Integer end) throws Exception {
        String srcAppId = "wxda2c3eef7d7e3413";
        String secret = "90c74aae689afea712c2c68df3bdec0c";
        String dramaId = "100149";

        ImmutableMap<String, String> wechatInfoMap = WeChatClient.getOpenidAndSessionKeyByCode(code, srcAppId, secret);
        String openId = wechatInfoMap.get("openid");
        String sessionKey = wechatInfoMap.get("sessionKey");

        String lockDataReq = this.lockDataReqHandler(openId, srcAppId, dramaId,end);
        String result = AESUtil.encrypt(lockDataReq, sessionKey.substring(0, 16));
        ImmutableList<ImmutableMap<String, String>> freeList = ImmutableList.of(ImmutableMap.of("start_serial_no", "1", "end_serial_no", end+""));
        System.out.println("result=" + result);
        return Result.ok(ImmutableMap.of("encryptData", result, "freeList", freeList));
    }

    private String lockDataReqHandler(String openId, String srcAppId, String dramaId,Integer end) {
        JSONObject serialObj = new JSONObject();
        serialObj.putOpt("start_serial_no", 1);
        serialObj.putOpt("end_serial_no", end);
        serialObj.putOpt("status", 1);

        JSONObject serialObj2 = new JSONObject();
        serialObj2.putOpt("start_serial_no", end + 1);
        serialObj2.putOpt("end_serial_no", 43);
        serialObj2.putOpt("status", 2);

        JSONArray arr = new JSONArray();
        arr.add(serialObj);
        arr.add(serialObj2);

        JSONObject json = new JSONObject();
        json.putOpt("openid", openId);
        json.putOpt("src_appid", srcAppId);
        json.putOpt("drama_id", dramaId);
        json.putOpt("serial_list", arr);
        json.putOpt("data_expire_at", (System.currentTimeMillis() + 2 * 60 * 60 * 1000) / 1000);
        return json.toString();
    }

    @GetMapping("demo2")
    public Result<?> getAccessToken() throws Exception {
        String srcAppId = "wxda2c3eef7d7e3413";
        String secret = "90c74aae689afea712c2c68df3bdec0c";

        String token = WeChatClient.getAccessToken(srcAppId, secret);
        System.out.println(token);

        return Result.ok();
    }

    @GetMapping("demo3")
    public Result<?> getMeiziList() throws Exception {
        String srcAppId = "wxda2c3eef7d7e3413";
        String secret = "90c74aae689afea712c2c68df3bdec0c";

        List<MeiziInfoVo> meiziList = WeChatClient.getMeiziList(srcAppId, secret, null, 0, 0);
        System.out.println(meiziList);

        return Result.ok();
    }

    @GetMapping("demo4")
    public Result<?> getMediaLink(Long mediaId) throws Exception {
        String srcAppId = "wxda2c3eef7d7e3413";
        String secret = "90c74aae689afea712c2c68df3bdec0c";

        WeChatClient.getMediaLink(srcAppId, secret, mediaId, "10001", null);

        return Result.ok();
    }


}

