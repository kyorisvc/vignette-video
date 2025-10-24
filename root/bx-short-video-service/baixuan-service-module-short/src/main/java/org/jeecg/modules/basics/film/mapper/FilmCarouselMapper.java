package org.jeecg.modules.basics.film.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.jeecg.modules.basics.film.entity.FilmCarousel;
import org.mapstruct.Mapper;
import org.springframework.data.repository.query.Param;

@Mapper
public interface FilmCarouselMapper extends BaseMapper<FilmCarousel> {

    Page<FilmCarousel> pageRecords(Page<FilmCarousel> page, @Param("vo") FilmCarousel vo);
}
