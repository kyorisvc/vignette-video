package org.jeecg.modules.basics.allocat.entity;

import java.util.Date;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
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
 * @Description: 权益设置
 * @Author: jeecg-boot
 * @Date:   2024-04-24
 * @Version: V1.0
 */
@Data
@TableName("bx_allocat_vip_equity")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value="bx_allocat_vip_equity对象", description="权益设置")
public class AllocatVipEequity extends JeecgEntity {

	/**权益名称*/
	@Excel(name = "权益名称", width = 15)
    @ApiModelProperty(value = "权益名称")
	private String equityName;
	/**权益状态（0-启用显示,1-禁用隐藏)*/
	@Excel(name = "权益状态", width = 15, dicCode = "general_status")
	@ApiModelProperty(value = "权益状态")
	@Dict(dicCode = "general_status")
	private String equityStatus;
	/**权益描述*/
	@Excel(name = "权益描述", width = 15)
    @ApiModelProperty(value = "权益描述")
	private String equityDescribe;
	/**权益图标*/
	@Excel(name = "权益图标", width = 15)
    @ApiModelProperty(value = "权益图标")
	private String equityIcon;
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
