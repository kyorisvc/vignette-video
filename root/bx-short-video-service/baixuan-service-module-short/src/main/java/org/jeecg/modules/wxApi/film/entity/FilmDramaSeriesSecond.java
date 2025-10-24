package org.jeecg.modules.wxApi.film.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;
import org.jeecg.common.system.base.entity.JeecgEntity;
import org.jeecgframework.poi.excel.annotation.Excel;

/**
 * @Description: 剧集操作
 * @Author: jeecg-boot
 * @Date: 2024-05-10
 * @Version: V1.0
 */
@Data
@TableName("bx_film_drama_series_second")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value = "bx_film_drama_series_second对象", description = "剧集操作")
public class FilmDramaSeriesSecond extends JeecgEntity {

    /**
     * 剧集ID
     */
    @Excel(name = "剧集ID", width = 15)
    @ApiModelProperty(value = "剧集ID")
    private String seriesId;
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
    /**
     * 租户ID
     */
    @Excel(name = "租户ID", width = 15)
    @ApiModelProperty(value = "租户ID")
    private Integer tenantId;
    /**
     * 删除状态(0-正常,1-已删除)
     */
    @Excel(name = "删除状态", width = 15, dicCode = "del_flag")
    @ApiModelProperty(value = "删除状态")
    @TableLogic
    private Integer delFlag;
    /**
     * 所属部门
     */
    @Excel(name = "所属部门", width = 15)
    @ApiModelProperty(value = "所属部门")
    private String sysOrgCode;
    /**
     * 操作类型(1-剧目,2-剧集)
     */
    @Excel(name = "操作类型", width = 15)
    @ApiModelProperty(value = "操作类型")
    private Integer operateType;

    @TableField(exist = false)
	private String dramaId;
}
