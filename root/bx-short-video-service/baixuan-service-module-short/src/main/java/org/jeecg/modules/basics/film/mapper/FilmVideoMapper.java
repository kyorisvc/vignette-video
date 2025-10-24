package org.jeecg.modules.basics.film.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.jeecg.modules.basics.film.entity.FilmVideo;
import org.jeecg.modules.basics.film.vo.FilmVideoVo;
import org.mapstruct.Mapper;
import org.springframework.data.repository.query.Param;

@Mapper
public interface FilmVideoMapper extends BaseMapper<FilmVideo> {

    Page<FilmVideoVo> filmVideos(@Param("vo") FilmVideoVo vo, Page<FilmVideoVo> page);
}
