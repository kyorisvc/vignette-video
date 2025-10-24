package org.jeecg.modules.basics.film.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.jeecg.common.system.base.entity.JeecgEntity;
import org.jeecgframework.poi.excel.annotation.Excel;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("bx_film_video_base")
public class FilmVideoBase extends JeecgEntity {

    @ApiModelProperty(value = "视频剧目名称")
    private String baseVideoName;
    @ApiModelProperty(value = "视频剧目海报")
    private String baseVideoPoster;
    @ApiModelProperty(value = "总集数")
    private Integer total;
    @ApiModelProperty(value = "上映年份")
    private Integer year;
    @ApiModelProperty(value = "短剧更新状态：1-未上映，2-更新中，3-已完结(默认是3)")
    private String albumStatus;
    @ApiModelProperty(value = "推荐语(12字以内)")
    private String recommendation;
    @ApiModelProperty(value = "简介(200字以内)")
    private String desp;
    @ApiModelProperty(value = "导演，多个导演用逗号分割")
    private String director;
    @ApiModelProperty(value = "制作商")
    private String productionOrganisation;
    @ApiModelProperty(value = "本地剧目标签")
    private String localTags;

    /**
     * 租户ID
     */
    @Excel(name = "租户ID", width = 15)
    @ApiModelProperty(value = "租户ID")
    private Integer tenantId;
    /**
     * 所属部门
     */
    @Excel(name = "所属部门", width = 15)
    @ApiModelProperty(value = "所属部门")
    private String sysOrgCode;
    /**
     * 删除状态(1-正常,0-已删除)
     */
    @Excel(name = "删除状态(1-正常,0-已删除)", width = 15)
    @ApiModelProperty(value = "删除状态(1-正常,0-已删除)")
    private Integer delFlag;
}
