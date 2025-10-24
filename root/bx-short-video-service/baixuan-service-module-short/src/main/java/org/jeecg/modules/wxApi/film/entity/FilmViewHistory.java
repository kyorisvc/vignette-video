package org.jeecg.modules.wxApi.film.entity;

import java.io.Serializable;
import java.util.Date;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.jeecg.common.system.base.entity.JeecgEntity;
import org.springframework.format.annotation.DateTimeFormat;
import org.jeecgframework.poi.excel.annotation.Excel;

/**
 * @Description: 观看历史
 * @Author: jeecg-boot
 * @Date: 2024-05-16
 * @Version: V1.0
 */
@Data
@TableName("bx_film_view_history")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value = "bx_film_view_history对象", description = "观看历史")
public class FilmViewHistory extends JeecgEntity {

    /**
     * 会员ID
     */
    @Excel(name = "会员ID", width = 15)
    @ApiModelProperty(value = "会员ID")
    private String memberId;
    /**
     * 剧目id
     */
    @Excel(name = "剧目id", width = 15)
    @ApiModelProperty(value = "剧目id")
    private String dramaId;
    /**
     * 剧集id
     */
    @Excel(name = "剧集id", width = 15)
    @ApiModelProperty(value = "剧集id")
    private String seriesId;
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
     * 删除状态(0-正常,1-已删除)
     */
	@Excel(name = "删除状态", width = 15, dicCode="del_flag")
	@ApiModelProperty(value = "删除状态")
	private Integer delFlag;
}
