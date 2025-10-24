package org.jeecg.modules.wxApi.film.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Param;
import org.jeecg.modules.wxApi.film.entity.FilmDrama;
import org.jeecg.modules.wxApi.film.vo.FilmDramaSeries4AppVo;
import org.jeecg.modules.wxApi.film.vo.FilmDramaVo;

import java.util.List;

/**
 * @Description: 剧目信息
 * @Author: jeecg-boot
 * @Date:   2024-04-30
 * @Version: V1.0
 */
public interface FilmDramaMapper extends BaseMapper<FilmDrama> {

    void deleteMainById(String id);

    List<FilmDramaVo> listFilmDrama(FilmDramaVo filmDrama);

    Page<FilmDramaSeries4AppVo> handpickList(Page<FilmDramaSeries4AppVo> page, @Param("sysOrgCode")String sysOrgCode);
}
