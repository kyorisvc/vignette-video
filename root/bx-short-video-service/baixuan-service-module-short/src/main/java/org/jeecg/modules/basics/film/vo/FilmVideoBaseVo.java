package org.jeecg.modules.basics.film.vo;

import lombok.Data;
import org.jeecg.modules.basics.film.entity.FilmVideoActor;

import java.util.List;

@Data
public class FilmVideoBaseVo {

    private String id;
    private String baseVideoName;
    private String baseVideoPoster;
    private Integer total;
    private Integer year;
    private String albumStatus;
    private String recommendation;
    private String desp;
    private String director;
    private String productionOrganisation;
    private String localTags;
    private List<FilmVideoActor> actorInfo;
}
