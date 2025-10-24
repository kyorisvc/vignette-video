package org.jeecg.modules.basics.allocat.entity;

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
 * @Description: 签到福利配置
 * @Author: jeecg-boot
 * @Date:   2024-08-16
 * @Version: V1.0
 */
@Data
@TableName("bx_allocat_signin_welfare")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value="bx_allocat_signin_welfare对象", description="签到福利配置")
public class AllocatSigninWelfare extends JeecgEntity {

	/**签到开关(1-启用,0-禁用)*/
	@Excel(name = "签到开关", width = 15, dicCode = "signin_public_status")
    @ApiModelProperty(value = "签到开关")
	@Dict(dicCode = "signin_public_status")
	private Integer signInSwitch;
	/**兑换商城(1-启用,0-禁用)*/
	@Excel(name = "兑换商城", width = 15, dicCode = "signin_public_status")
    @ApiModelProperty(value = "兑换商城")
	@Dict(dicCode = "signin_public_status")
	private Integer exchangeMall;
	/**币值名称*/
	@Excel(name = "币值名称", width = 15)
    @ApiModelProperty(value = "币值名称")
	private String currencyName;
	/**签到名称*/
	@Excel(name = "签到名称", width = 15)
    @ApiModelProperty(value = "签到名称")
	private String signInName;
	/**签到图标*/
	@Excel(name = "签到图标", width = 15)
    @ApiModelProperty(value = "签到图标")
	private String signInIcon;
	/**签到背景*/
	@Excel(name = "签到背景", width = 15)
    @ApiModelProperty(value = "签到背景")
	private String signInBackground;
	/**任务名称*/
	@Excel(name = "任务名称", width = 15)
    @ApiModelProperty(value = "任务名称")
	private String taskName;
	/**任务图标*/
	@Excel(name = "任务图标", width = 15)
    @ApiModelProperty(value = "任务图标")
	private String taskIcon;
	/**币值图标*/
	@Excel(name = "币值图标", width = 15)
    @ApiModelProperty(value = "币值图标")
	private String currencyIcon;
	/**未领图标*/
	@Excel(name = "未领图标", width = 15)
    @ApiModelProperty(value = "未领图标")
	private String receiveNoIcon;
	/**已领图标*/
	@Excel(name = "已领图标", width = 15)
    @ApiModelProperty(value = "已领图标")
	private String receiveYesIcon;
	/**兑换比例*/
	@Excel(name = "兑换比例", width = 15)
    @ApiModelProperty(value = "兑换比例")
	private Integer exchangeRatio;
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

	@TableField(exist = false)
	private String departId;
}
