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
 * @Description: 协议管理表
 * @Author: jeecg-boot
 * @Date:   2024-04-27
 * @Version: V1.0
 */
@Data
@TableName("bx_allocat_protocol")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value="bx_allocat_protocol对象", description="协议管理表")
public class AllocatProtocol extends JeecgEntity {

	/**协议名称*/
	@Excel(name = "协议名称", width = 15)
    @ApiModelProperty(value = "协议名称")
	private String protocolName;
	/**协议状态（0-启用显示,1-禁用隐藏)*/
	@Excel(name = "协议状态", width = 15, dicCode = "general_status")
	@ApiModelProperty(value = "协议状态")
	@Dict(dicCode = "general_status")
	private Integer protocolStatus;
	/**跳转链接*/
	@Excel(name = "跳转链接", width = 15)
    @ApiModelProperty(value = "跳转链接")
	private String protocolUrl;
	/**协议描述*/
	@Excel(name = "协议描述", width = 15)
    @ApiModelProperty(value = "协议描述")
	private Object protocolDescribe;
	/**排序*/
	@Excel(name = "排序", width = 15)
    @ApiModelProperty(value = "排序")
	private Integer sort;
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
}
