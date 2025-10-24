package org.jeecg.modules.wxApi.film.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.jeecg.modules.wxApi.film.entity.FilmDrama;
import org.jeecg.modules.wxApi.film.entity.FilmDramaEmpower;
import org.jeecg.modules.wxApi.film.vo.FilmDramaEmpowerVo;

import java.util.List;

public interface IFilmDramaEmpowerService {

    /**
     * 可选剧目
     *
     * @return
     */
    List<FilmDrama> dramaOptions();

    /**
     * 剧目列表
     *
     * @param pageNo
     * @param pageSize
     * @param dramaName
     * @return
     */
    Page<FilmDramaEmpower> pages(Integer pageNo, Integer pageSize, String dramaName);
    void saveOne(FilmDramaEmpowerVo vo);

    void edit(FilmDramaEmpower filmDramaEmpower);

    /**
     * 取消授权
     * @param id
     */
    void cancel(String id);

    void deleteById(String id);
}
