package org.jeecg.modules.wxApi.film.vo;

import lombok.Data;

/**
 * 替换剧集数据
 */
@Data
public class FilmDramaSeriesReplaceVo {

    private String dramaId;
    private String oldMediaId;
    private String newMediaId;
}
