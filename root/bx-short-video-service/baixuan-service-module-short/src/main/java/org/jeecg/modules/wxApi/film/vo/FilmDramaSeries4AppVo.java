package org.jeecg.modules.wxApi.film.vo;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class FilmDramaSeries4AppVo {

    @ApiModelProperty(value = "剧目名称")
    private String dramaName;
    @ApiModelProperty(value = "推荐语")
    private String recommendationLanguage;
    @ApiModelProperty(value = "剧目简介")
    private String dramaDescribe;
    @ApiModelProperty(value = "总集数")
    private Integer totalEpisodes;
    @ApiModelProperty(value = "剧目媒资ID")
    private String dramaId;
    @ApiModelProperty(value = "剧目海报")
    private String dramaPoster;
    @ApiModelProperty(value = "剧集媒资ID")
    private String mediaId;
    @ApiModelProperty(value = "点赞数")
    private String likeCount;
    @ApiModelProperty(value = "播放数")
    private String playCount;
    @ApiModelProperty(value = "收藏数")
    private String collectCount;
    @ApiModelProperty(value = "转发数")
    private String transMitCount;
    @ApiModelProperty(value = "播放链接")
    private String playLink;
    private String videoUrl;
    @ApiModelProperty(value = "是否点赞")
    private String izLike;
    @ApiModelProperty(value = "是否收藏")
    private String izCollect;
    @JsonIgnore
    private Integer likeUnreal;
    @JsonIgnore
    private Integer collectUnreal;
    @JsonIgnore
    private Integer transmitUnreal;
    @JsonIgnore
    private Integer playUnreal;
    @JsonIgnore
    private Integer playSecond;
    @JsonIgnore
    private Integer likeSecond;
    @JsonIgnore
    private Integer collectSecond;
    @JsonIgnore
    private Integer transmitSecond;

    @JsonIgnore
    private String sysOrgCode;
    @JsonIgnore
    private Integer tenantId;
}
