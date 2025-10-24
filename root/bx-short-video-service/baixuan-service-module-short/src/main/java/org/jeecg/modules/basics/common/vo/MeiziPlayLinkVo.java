package org.jeecg.modules.basics.common.vo;

import lombok.Data;

/**
 * 媒资播放链接接收对象
 */
@Data
public class MeiziPlayLinkVo {

    private Integer mediaId;
    /**
     * 播放时长
     */
    private Integer duration;
    private String name;
    /**
     * 封面（临时链接）
     */
    private String coverUrl;
    /**
     * 播放链接(临时链接)
     */
    private String mp4Url;
    /**
     * 剧集描述
     */
    private String describe;

}
