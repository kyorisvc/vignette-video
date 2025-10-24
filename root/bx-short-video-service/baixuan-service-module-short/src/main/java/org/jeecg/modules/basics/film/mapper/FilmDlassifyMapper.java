package org.jeecg.modules.basics.film.mapper;

import java.util.List;

import org.jeecg.modules.basics.film.entity.FilmDlassify;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * @Description: 影片分类
 * @Author: jeecg-boot
 * @Date:   2024-05-02
 * @Version: V1.0
 */
public interface FilmDlassifyMapper extends BaseMapper<FilmDlassify> {

    List<FilmDlassify> listFilmDlassify(FilmDlassify filmDlassify);

    void deleteFilmDlassifyById(String id);

    void deleteFilmDlassifyByIds(List<String> asList);
}
