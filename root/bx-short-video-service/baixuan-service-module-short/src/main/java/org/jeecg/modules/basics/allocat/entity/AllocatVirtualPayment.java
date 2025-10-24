package org.jeecg.modules.basics.allocat.entity;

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
 * @Description: 虚拟支付配置
 * @Author: jeecg-boot
 * @Date:   2024-04-26
 * @Version: V1.0
 */
@Data
@TableName("bx_allocat_virtual_payment")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value="bx_allocat_virtual_payment对象", description="虚拟支付配置")
public class AllocatVirtualPayment extends JeecgEntity {

	/**AppID*/
	@Excel(name = "AppID", width = 15)
    @ApiModelProperty(value = "AppID")
	private String appId;
	/**AppSecret*/
	@Excel(name = "AppSecret", width = 15)
    @ApiModelProperty(value = "AppSecret")
	private String appSecret;
	/**OfferId*/
	@Excel(name = "OfferId", width = 15)
    @ApiModelProperty(value = "OfferId")
	private String offerId;
	/**支付开关(1-启用,0-禁用)*/
	@Excel(name = "支付开关", width = 15, dicCode = "virtual_pay_status")
	@ApiModelProperty(value = "支付开关")
	@Dict(dicCode = "virtual_pay_status")
	private String virtualPayStatus;
	/**备注*/
	@Excel(name = "备注", width = 15)
    @ApiModelProperty(value = "备注")
	private Object remarks;
	/**删除状态(0-正常,1-已删除)*/
	@Excel(name = "删除状态", width = 15, dicCode="del_flag")
	@ApiModelProperty(value = "删除状态")
	@TableLogic
	private Integer delFlag;
	/**租户ID*/
	@Excel(name = "租户ID", width = 15)
	@ApiModelProperty(value = "租户ID")
	private Integer tenantId;
	/** 部门编码 */
	@Excel(name="部门编码",width=25)
	@ApiModelProperty(value = "部门编码")
	private java.lang.String sysOrgCode;

	/** appKey */
	@Excel(name="appKeyFormal",width=25)
	@ApiModelProperty(value = "appKeyFormal")
	private String appKeyFormal;
	/** appKey */
	@Excel(name="appKeySandbox",width=25)
	@ApiModelProperty(value = "appKeySandbox")
	private String appKeySandbox;
	/** 支付环境(0-正式环境 1-沙箱环境) */
	@Excel(name="支付环境",width=25)
	@ApiModelProperty(value = "支付环境")
	private Integer env;
	/**APP原始ID*/
	@Excel(name = "APP原始ID", width = 15)
	@ApiModelProperty(value = "APP原始ID")
	private String appProtoId;

	@TableField(exist = false)
	private String departId;
}
