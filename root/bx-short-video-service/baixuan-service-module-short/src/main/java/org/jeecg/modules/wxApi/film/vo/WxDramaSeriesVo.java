package org.jeecg.modules.wxApi.film.vo;

import lombok.Data;
import org.jeecg.modules.wxApi.film.entity.FilmDramaSeries;

@Data
public class WxDramaSeriesVo extends FilmDramaSeries {

    private Boolean collectStatus;
    private Boolean likeStatus;

}
