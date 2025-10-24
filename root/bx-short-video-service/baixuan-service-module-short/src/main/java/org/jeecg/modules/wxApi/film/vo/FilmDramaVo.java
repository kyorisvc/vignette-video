package org.jeecg.modules.wxApi.film.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.jeecg.modules.wxApi.film.entity.FilmDrama;
import org.jeecgframework.poi.excel.annotation.Excel;

import java.util.List;

@Data
public class FilmDramaVo extends FilmDrama {

    /*=====================pc列表显示需求字段 START==========================*/
    /**
     * 点赞虚拟次数
     */
    @Excel(name = "点赞虚拟次数", width = 15)
    @ApiModelProperty(value = "点赞虚拟次数")
    private Integer likeUnreal;
    /**
     * 收藏虚拟次数
     */
    @Excel(name = "收藏虚拟次数", width = 15)
    @ApiModelProperty(value = "收藏虚拟次数")
    private Integer collectUnreal;

    /**
     * 播放虚拟次数
     */
    @Excel(name = "播放虚拟次数", width = 15)
    @ApiModelProperty(value = "播放虚拟次数")
    private Integer playUnreal;
    /**
     * 播放次数
     */
    @Excel(name = "播放次数", width = 15)
    @ApiModelProperty(value = "播放次数")
    private Integer playSecond;
    /**
     * 点赞次数
     */
    @Excel(name = "点赞次数", width = 15)
    @ApiModelProperty(value = "点赞次数")
    private Integer likeSecond;
    /**
     * 收藏次数
     */
    @Excel(name = "收藏次数", width = 15)
    @ApiModelProperty(value = "收藏次数")
    private Integer collectSecond;
    /**
     * 转发次数
     */
    @Excel(name = "转发次数", width = 15)
    @ApiModelProperty(value = "转发次数")
    private Integer transmitSecond;
    /*=====================pc列表显示需求字段 END==========================*/

    @ApiModelProperty(value = "短剧分类集合")
    private List<String> dramaClassifyList;//短剧分类集合
    @ApiModelProperty(value = "集数查询开始集")
    private Integer totalEpisodesStart;//集数查询开始集
    @ApiModelProperty(value = "集数查询结束集")
    private Integer totalEpisodesEnd;//集数查询结束集
    private String totalPlay;//总播放量
    @ApiModelProperty(value = "短剧标志集合")
    private List<String> dramaSignList;//短剧标志集合
    @ApiModelProperty(value = "剧目分类名称")
    private String classifyName;//剧目分类名称

}
