package org.jeecg.modules.wxApi.film.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class FilmDramaEmpowerVo {

    private String dramaId;
    private String appId;
    private String appName;
    private String company;
    private String phone;
    private String startDate;
    private String endDate;
    private String status;
}
