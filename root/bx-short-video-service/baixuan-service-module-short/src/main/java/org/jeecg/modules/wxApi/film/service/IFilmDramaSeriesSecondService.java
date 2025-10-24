package org.jeecg.modules.wxApi.film.service;

import org.jeecg.modules.wxApi.film.entity.FilmDramaSeries;
import org.jeecg.modules.wxApi.film.entity.FilmDramaSeriesSecond;
import com.baomidou.mybatisplus.extension.service.IService;
import org.jeecg.modules.wxApi.film.vo.DramaSeriesSecondVo;
import org.jeecg.modules.basics.vo.WxDramaSeriesSecondVo;

/**
 * @Description: 剧集操作
 * @Author: jeecg-boot
 * @Date:   2024-05-10
 * @Version: V1.0
 */
public interface IFilmDramaSeriesSecondService extends IService<FilmDramaSeriesSecond> {

    FilmDramaSeriesSecond selectByDramaIdId(String dramaId);

    FilmDramaSeriesSecond selectBySeriesId(String id);

    DramaSeriesSecondVo selectTotal(String dramaId);

    DramaSeriesSecondVo selectSon(String dramaId);

    FilmDramaSeriesSecond filmDramaSeriesSecond(FilmDramaSeries filmDramaSeries, WxDramaSeriesSecondVo wxDramaSeriesSecondVo);
}
