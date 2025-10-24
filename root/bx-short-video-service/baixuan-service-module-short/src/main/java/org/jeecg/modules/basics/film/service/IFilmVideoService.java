package org.jeecg.modules.basics.film.service;

import org.jeecg.modules.basics.film.entity.FilmVideo;
import org.jeecg.modules.basics.film.entity.FilmVideoBase;
import org.jeecg.modules.basics.film.vo.FilmVideoBaseVo;
import org.jeecg.modules.basics.film.vo.FilmVideoSeriesVo;

import java.util.List;

public interface IFilmVideoService {


    void dramaCreate(FilmVideoBaseVo vo);

    void dramaEdit(FilmVideoBaseVo vo);

    void seriesSave(FilmVideoSeriesVo vo);

    void seriesDeleteById(String id);

    void seriesEdit(FilmVideo video);

    /**
     * 查询可选剧目选项
     *
     * @return
     */
    List<FilmVideoBase> baseVideoOptions();
}
