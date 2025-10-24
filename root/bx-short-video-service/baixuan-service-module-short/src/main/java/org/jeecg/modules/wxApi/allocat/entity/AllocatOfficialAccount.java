package org.jeecg.modules.wxApi.allocat.entity;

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
 * @Description: 微信公众号配置
 * @Author: jeecg-boot
 * @Date:   2024-07-24
 * @Version: V1.0
 */
@Data
@TableName("bx_allocat_official_account")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value="bx_allocat_official_account对象", description="微信公众号配置")
public class AllocatOfficialAccount extends JeecgEntity {

	/**AppID*/
	@Excel(name = "AppID", width = 15)
    @ApiModelProperty(value = "AppID")
	private String appId;
	/**AppSecret*/
	@Excel(name = "AppSecret", width = 15)
    @ApiModelProperty(value = "AppSecret")
	private String appSecret;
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
