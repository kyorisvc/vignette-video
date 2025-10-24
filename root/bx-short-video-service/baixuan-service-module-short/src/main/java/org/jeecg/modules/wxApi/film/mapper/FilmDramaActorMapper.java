package org.jeecg.modules.wxApi.film.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.jeecg.modules.wxApi.film.entity.FilmDramaActor;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper
public interface FilmDramaActorMapper extends BaseMapper<FilmDramaActor> {

    void selfSaveBatch(@Param("list") List<FilmDramaActor> list);

    void selfRemoveByForeignKey(@Param("foreignKey") String foreignKey);


    void loginDelByForeignKey(@Param("foreignKey") String foreignKey);


}
