package org.jeecg.modules.basics.film.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.jeecg.modules.basics.film.entity.FilmVideo;

import java.util.List;

/**
 * 视频管理数据类
 */
@Data
@ApiModel(value = "视频接收对象", description = "视频接收对象")
public class FilmVideoVo {

    /**
     * 剧目本地，有这个是修改，没这个是新增
     */
    @ApiModelProperty(value = "剧目本地ID")
    private String id;
    /**
     * 剧目名称
     */
    @ApiModelProperty(value = "剧目名称")
    private String dramaName;

    @ApiModelProperty(value = "剧集名称")
    private String videoName;

    /**
     * 剧目海报
     */
    @ApiModelProperty(value = "剧目海报")
    private String dramaPoster;

    @ApiModelProperty(value = "视频封面")
    private String videoPoster;

    private String sysOrgCode;

    private String videoUrl;
    private String createTime;
    private String createBy;
    private String updateBy;
    private String updateTime;
    private Integer size;

    /**
     * 视频内容
     */
    @ApiModelProperty(value = "视频内容")
    private List<FilmVideo> videos;


}
