package org.jeecg.modules.basics.common.constant;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

import javax.annotation.PostConstruct;

@Configuration
public class WeChatConfigConstant {

    @Value("${wechat.appId}")
    private String appId;
    @Value("${wechat.appSecret}")
    private String appSecret;

    public static String wxAppid;
    public static String wxAppSecret;

    @PostConstruct
    public void getEnvironment() {
        wxAppid = this.appId;
        wxAppSecret = this.appSecret;
    }
}
