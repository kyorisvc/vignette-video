package org.jeecg.modules.basics.film.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.jeecg.common.system.base.entity.JeecgEntity;
import org.jeecgframework.poi.excel.annotation.Excel;


@EqualsAndHashCode(callSuper = true)
@Data
@TableName("bx_film_carousel")
@ApiModel(value = "bx_film_carousel对象", description = "轮播配置")
public class FilmCarousel extends JeecgEntity {

    @Excel(name = "标题", width = 15)
    @ApiModelProperty(value = "标题")
    private String title;

    @Excel(name = "标识，1-剧目轮播", width = 15)
    @ApiModelProperty(value = "标识，1-剧目轮播")
    private String label;

    @Excel(name = "关联剧目ID", width = 15)
    @ApiModelProperty(value = "关联剧目ID")
    private String baseVideoId;

    @Excel(name = "轮播位置，1-首页轮播", width = 15)
    @ApiModelProperty(value = "轮播位置，1-首页轮播")
    private String location;

    @Excel(name = "轮播图片", width = 15)
    @ApiModelProperty(value = "轮播图片")
    private String image;

    @Excel(name = "轮播状态，1-启用，0-停用", width = 15)
    @ApiModelProperty(value = "轮播状态，1-启用，0-停用")
    private String status;

    @Excel(name = "排序", width = 15)
    @ApiModelProperty(value = "排序")
    private Integer sort;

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
