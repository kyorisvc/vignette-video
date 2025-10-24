package org.jeecg.modules.basics.film.service;

import org.jeecg.modules.basics.film.entity.FilmDlassify;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * @Description: 影片分类
 * @Author: jeecg-boot
 * @Date:   2024-05-02
 * @Version: V1.0
 */
public interface IFilmDlassifyService extends IService<FilmDlassify> {

    List<FilmDlassify> listFilmDlassify(FilmDlassify filmDlassify);

    void deleteById(String id);

    void deleteByIds(List<String> asList);
}
