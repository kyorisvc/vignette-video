package org.jeecg.modules.wxApi.vo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class WxLoginVo {

    private String access_token;
    private Integer expires_in;
    private String refresh_token;
    private String openid;
    private String session_key;
    private String scope;
    private String unionid;
    private Integer errcode;
    private String errmsg;

}
