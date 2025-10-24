package org.jeecg.modules.wxApi.film.vo;

import lombok.Data;

/**
 * 同步剧集数据类
 */
@Data
public class FilmDramaSyncInfoVo {

    private String id;
    private String dramaName;
    private Integer totalEpisodes;
    /**
     * 未同步集数
     */
    private Long unSyncCount;
    /**
     * 已同步集数
     */
    private Long syncCount;

}
