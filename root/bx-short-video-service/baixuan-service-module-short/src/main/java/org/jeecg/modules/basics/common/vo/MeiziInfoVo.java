package org.jeecg.modules.basics.common.vo;

import cn.hutool.json.JSONObject;
import lombok.Data;

/**
 * 媒资列表信息
 */
@Data
public class MeiziInfoVo {

    private String mediaId;
    private Long createTime;
    private Long expireTime;
    private Integer dramaId;
    private String fileSize;
    private Integer duration;
    private String name;
    private String description;
    private String coverUrl;
    private String originalUrl;
    private String mp4Url;
    private String hlsUrl;
    private JSONObject auditDetail;
}
