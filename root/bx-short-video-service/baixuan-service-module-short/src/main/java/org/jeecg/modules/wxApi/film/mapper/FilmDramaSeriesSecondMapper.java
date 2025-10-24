package org.jeecg.modules.wxApi.film.mapper;

import org.jeecg.modules.wxApi.film.entity.FilmDramaSeriesSecond;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.jeecg.modules.wxApi.film.vo.DramaSeriesSecondVo;

/**
 * @Description: 剧集操作
 * @Author: jeecg-boot
 * @Date:   2024-05-10
 * @Version: V1.0
 */
public interface FilmDramaSeriesSecondMapper extends BaseMapper<FilmDramaSeriesSecond> {

    FilmDramaSeriesSecond selectByDramaIdId(String dramaId);

    FilmDramaSeriesSecond selectBySeriesId(String seriesId);

    DramaSeriesSecondVo selectTransmitTotal(String dramaId);

    DramaSeriesSecondVo selectSonTotal(String dramaId);

    DramaSeriesSecondVo selectSon(String dramaId);


}
