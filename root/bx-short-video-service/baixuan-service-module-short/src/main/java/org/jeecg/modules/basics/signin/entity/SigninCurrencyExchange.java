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
import org.jeecg.common.system.base.entity.JeecgEntity;
import org.springframework.format.annotation.DateTimeFormat;
import org.jeecgframework.poi.excel.annotation.Excel;

/**
 * @Description: 币值兑换
 * @Author: jeecg-boot
 * @Date:   2024-08-16
 * @Version: V1.0
 */
@Data
@TableName("bx_signin_currency_exchange")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value="bx_signin_currency_exchange对象", description="币值兑换")
public class SigninCurrencyExchange extends JeecgEntity {

	/**会员ID*/
	@Excel(name = "会员ID", width = 15)
    @ApiModelProperty(value = "会员ID")
	private String memberId;
	/**会员昵称*/
	@Excel(name = "会员昵称", width = 15)
    @ApiModelProperty(value = "会员昵称")
	private String memberName;
	/**消耗币值*/
	@Excel(name = "消耗币值", width = 15)
    @ApiModelProperty(value = "消耗币值")
	private Integer currencyQuantity;
	/**虚拟币值*/
	@Excel(name = "虚拟币值", width = 15)
    @ApiModelProperty(value = "虚拟币值")
	private Integer virtualQuantity;
	/**兑换比例*/
	@Excel(name = "兑换比例", width = 15)
    @ApiModelProperty(value = "兑换比例")
	private Integer exchangeRatio;
	/**兑换时间*/
	@Excel(name = "兑换时间", width = 20, format = "yyyy-MM-dd HH:mm:ss")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "兑换时间")
	private Date exchangeTime;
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
}
