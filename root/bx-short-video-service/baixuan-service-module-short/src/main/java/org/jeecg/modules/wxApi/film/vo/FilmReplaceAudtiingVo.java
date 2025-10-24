package org.jeecg.modules.wxApi.film.vo;

import lombok.Data;

import java.util.List;

/**
 * 提交审核数据类
 */
@Data
public class FilmReplaceAudtiingVo {

    private String foreignKey;
    private Integer dramaId;
    private List<FilmDramaSeriesVo> series;
}
