package org.jeecg.modules.basics.film.vo;

import lombok.Data;
import org.jeecg.modules.basics.film.entity.FilmVideo;

import java.util.List;

/**
* @Title:
* @author: c_huan
* @date: 2024/9/1 0001 14:59
* @Version: 1.0
* @apiNote: 剧目剧集数据传输
*/
@Data
public class FilmVideoSeriesVo {

    private String baseFilmId;
    private String baseVideoName;
    private List<FilmVideo> videos;
}
