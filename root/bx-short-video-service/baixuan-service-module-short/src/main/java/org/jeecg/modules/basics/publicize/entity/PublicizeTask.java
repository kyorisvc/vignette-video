package org.jeecg.modules.basics.publicize.entity;

import java.io.Serializable;
import java.math.BigDecimal;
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
 * @Description: 推广任务
 * @Author: jeecg-boot
 * @Date:   2024-07-15
 * @Version: V1.0
 */
@Data
@TableName("bx_publicize_task")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value="bx_publicize_task对象", description="推广任务")
public class PublicizeTask extends JeecgEntity {

	/**任务名称*/
	@Excel(name = "任务名称", width = 15)
    @ApiModelProperty(value = "任务名称")
	private String taskName;
	/**任务类型（1.热门，2.推荐，3.精选）*/
	@Excel(name = "任务类型", width = 15, dicCode = "task_type")
	@ApiModelProperty(value = "任务类型")
	@Dict(dicCode = "task_type")
	private Integer taskType;
	/**剧目ID*/
	@Excel(name = "剧目ID", width = 15)
    @ApiModelProperty(value = "剧目ID")
	private String dramaId;
	/**剧目名称*/
	@Excel(name = "剧目名称", width = 15)
    @ApiModelProperty(value = "剧目名称")
	private String dramaName;
	/**剧目海报*/
	@Excel(name = "剧目海报", width = 15)
	@ApiModelProperty(value = "剧目海报")
	private String dramaPoster;
	/**一级佣比*/
	@Excel(name = "一级佣比", width = 15)
    @ApiModelProperty(value = "一级佣比")
	private java.math.BigDecimal oneLevelRatio;
	/**二级佣比*/
	@Excel(name = "二级佣比", width = 15)
    @ApiModelProperty(value = "二级佣比")
	private java.math.BigDecimal twoLevelRatio;
	/**网盘链接*/
	@Excel(name = "网盘链接", width = 15)
    @ApiModelProperty(value = "网盘链接")
	private String linkUrl;
	/**状态（1.启用，2.禁用）*/
	@Excel(name = "分销状态", width = 15, dicCode = "publicize_state")
	@ApiModelProperty(value = "分销状态")
	@Dict(dicCode = "publicize_state")
	private Integer state;
	/**备注*/
	@Excel(name = "备注", width = 15)
	@ApiModelProperty(value = "备注")
	private String remarks;
	/**删除状态(0-正常,1-删除)*/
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
	/**剧目介绍*/
	@Excel(name = "剧目介绍", width = 15)
	@ApiModelProperty(value = "剧目介绍")
	private String dramaDescribe;
	/**所属平台(1.微信,2.快手,3.抖音,4.H5/APP)*/
	@Excel(name = "所属平台", width = 15, dicCode = "owning_platform")
	@ApiModelProperty(value = "所属平台")
	@Dict(dicCode = "owning_platform")
	private Integer owningPlatform;
	/**推广说明*/
	@Excel(name = "推广说明", width = 15)
	@ApiModelProperty(value = "推广说明")
	@TableField(exist = false)
	private String publicizeIllustrate;
	/**消费金额*/
	@Excel(name = "消费金额", width = 15)
	@ApiModelProperty(value = "消费金额")
	@TableField(exist = false)
	private BigDecimal unrealMoney;
	/**分佣总金额*/
	@Excel(name = "分佣总金额", width = 15)
	@ApiModelProperty(value = "分佣总金额")
	@TableField(exist = false)
	private BigDecimal divideAmount;
	/**消费人数*/
	@Excel(name = "消费人数", width = 15)
	@ApiModelProperty(value = "消费人数")
	@TableField(exist = false)
	private Integer consumeNumber;
	/**推广总人数*/
	@Excel(name = "推广总人数", width = 15)
	@ApiModelProperty(value = "推广总人数")
	@TableField(exist = false)
	private Integer publicizeNumber;
}
