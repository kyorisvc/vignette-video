package org.jeecg.modules.basics.common.vo;

import lombok.Data;

/**
 * 微信消息推送数据体
 */
@Data
public class WeixinMessageReceiveVo {

    private String ToUserName;
    private String FromUserName;
    private String CreateTime;
    private String MsgType;
    private String Event;
}
