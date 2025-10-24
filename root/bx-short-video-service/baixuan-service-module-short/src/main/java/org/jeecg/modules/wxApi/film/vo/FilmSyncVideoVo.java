package org.jeecg.modules.wxApi.film.vo;

import lombok.Data;

/**
 * @Title:
 * @author: c_huan
 * @date: 2024/8/17 0017 17:35
 * @Version: 1.0
 * @apiNote: 剧目剧集同步列表
 */
@Data
public class FilmSyncVideoVo {

    private String id;
    private String videoName;
    private String poster;
    private String link;
    private Integer size;
    private String uploadStatus;
    private String createTime;
}
