package org.jeecg.modules.basics.signin.entity;

import java.io.Serializable;
import java.util.Date;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.jeecg.common.aspect.annotation.Dict;
import org.jeecg.common.system.base.entity.JeecgEntity;
import org.springframework.format.annotation.DateTimeFormat;
import org.jeecgframework.poi.excel.annotation.Excel;

/**
 * @Description: 任务设置
 * @Author: jeecg-boot
 * @Date:   2024-08-16
 * @Version: V1.0
 */
@Data
@TableName("bx_signin_task")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value="bx_signin_task对象", description="任务设置")
public class SigninTask extends JeecgEntity {

	/**任务标题*/
	@Excel(name = "任务标题", width = 15)
    @ApiModelProperty(value = "任务标题")
	private String taskName;
	/**任务键值*/
	@Excel(name = "任务键值", width = 15)
    @ApiModelProperty(value = "任务键值")
	private String taskKey;
	/**币值数量*/
	@Excel(name = "币值数量", width = 15)
    @ApiModelProperty(value = "币值数量")
	private Integer currencyQuantity;
	/**任务上限*/
	@Excel(name = "任务上限", width = 15)
    @ApiModelProperty(value = "任务上限")
	private Integer taskCeiling;
	/**序号*/
	@Excel(name = "序号", width = 15)
    @ApiModelProperty(value = "序号")
	private Integer sort;
	/**任务状态(1-启用,0-禁用)*/
	@Excel(name = "任务状态", width = 15, dicCode = "signin_public_status")
    @ApiModelProperty(value = "任务状态")
	@Dict(dicCode = "signin_public_status")
	private Integer taskSwitch;
	/**任务描述*/
	@Excel(name = "任务描述", width = 15)
    @ApiModelProperty(value = "任务描述")
	private String remarks;
	/**删除状态(0-正常,1-已删除)*/
	@Excel(name = "删除状态", width = 15, dicCode = "del_flag")
	@ApiModelProperty(value = "删除状态")
	@TableLogic
	private Integer delFlag;
	/**租户ID*/
	@Excel(name = "租户ID", width = 15)
    @ApiModelProperty(value = "租户ID")
	private Integer tenantId;
	/**所属部门*/
	@Excel(name = "所属部门", width = 15)
    @ApiModelProperty(value = "所属部门")
	private String sysOrgCode;
	/**所属平台(1.微信,2.快手,3.抖音,4.H5/APP)*/
	@Excel(name = "所属平台", width = 15, dicCode = "owning_platform")
	@ApiModelProperty(value = "所属平台")
	@Dict(dicCode = "owning_platform")
	private Integer owningPlatform;

	@TableField(exist = false)
	private Integer ledFrequency;

}
