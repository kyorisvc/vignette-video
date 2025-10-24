package org.jeecg.modules.basics.film.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.jeecg.modules.basics.film.entity.FilmVideoActor;
import org.mapstruct.Mapper;
import org.springframework.data.repository.query.Param;

@Mapper
public interface FilmVideoActorMapper extends BaseMapper<FilmVideoActor> {

    void deleteByBaseFilmId(@Param("baseFilmId") String baseFilmId, @Param("sysOrgCode") String sysOrgCode);
}
