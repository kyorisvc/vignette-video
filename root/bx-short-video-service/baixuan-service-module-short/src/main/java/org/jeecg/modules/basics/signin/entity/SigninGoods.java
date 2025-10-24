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
 * @Description: 商品设置
 * @Author: jeecg-boot
 * @Date:   2024-08-16
 * @Version: V1.0
 */
@Data
@TableName("bx_signin_goods")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value="bx_signin_goods对象", description="商品设置")
public class SigninGoods extends JeecgEntity {

	/**商品标题*/
	@Excel(name = "商品标题", width = 15)
    @ApiModelProperty(value = "商品标题")
	private String goodsName;
	/**商品图片*/
	@Excel(name = "商品图片", width = 15)
    @ApiModelProperty(value = "商品图片")
	private String goodsIcon;
	/**库存数量*/
	@Excel(name = "库存数量", width = 15)
    @ApiModelProperty(value = "库存数量")
	private Integer goodsQuantity;
	/**币值数量*/
	@Excel(name = "币值数量", width = 15)
    @ApiModelProperty(value = "币值数量")
	private Integer currencyQuantity;
	/**兑换上限*/
	@Excel(name = "兑换上限", width = 15)
    @ApiModelProperty(value = "兑换上限")
	private Integer exchangeCeiling;
	/**序号*/
	@Excel(name = "序号", width = 15)
    @ApiModelProperty(value = "序号")
	private Integer sort;
	/**商品状态*/
	@Excel(name = "商品状态", width = 15, dicCode = "signin_public_status")
    @ApiModelProperty(value = "商品状态")
	@Dict(dicCode = "signin_public_status")
	private Integer goodsState;
	/**商品描述*/
	@Excel(name = "商品描述", width = 15)
    @ApiModelProperty(value = "商品描述")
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
}
