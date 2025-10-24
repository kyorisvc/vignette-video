package org.jeecg.modules.basics.order.entity;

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
 * @Description: 消费订单
 * @Author: jeecg-boot
 * @Date:   2024-05-09
 * @Version: V1.0
 */
@Data
@TableName("bx_order_pay_recharge")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value="bx_order_pay_recharge对象", description="消费订单")
public class OrderPayRecharge extends JeecgEntity {

	/**订单编号*/
	@Excel(name = "订单编号", width = 15)
    @ApiModelProperty(value = "订单编号")
	private String orderSn;
	/**消费金额*/
	@Excel(name = "消费金额", width = 15)
    @ApiModelProperty(value = "消费金额")
	private java.math.BigDecimal payMoney;
	/**剧目ID*/
	@Excel(name = "剧目ID", width = 15)
    @ApiModelProperty(value = "剧目ID")
	private String filmDramaId;
	/**剧集ID*/
	@Excel(name = "剧集ID", width = 15)
    @ApiModelProperty(value = "剧集ID")
	private String dramaSeriesId;
	/**剧集名称*/
	@Excel(name = "剧集名称", width = 15)
    @ApiModelProperty(value = "剧集名称")
	private String dramaSeriesName;
	/**消费类型(1-单集,2-广告解锁,3-VIP会员)*/
	@Excel(name = "消费类型(1-单集,2-广告解锁,3-VIP会员)", width = 15)
    @ApiModelProperty(value = "消费类型")
	private Integer payType;
	/**支付方式*/
	@Excel(name = "支付方式", width = 15)
    @ApiModelProperty(value = "支付方式")
	private String payMethod;
	/**支付状态(1-已支付,2-未支付)*/
	@Excel(name = "支付状态(1-已支付,2-未支付)", width = 15)
    @ApiModelProperty(value = "支付状态")
	private Integer payStatus;
	/**生成时间*/
	@Excel(name = "生成时间", width = 20, format = "yyyy-MM-dd HH:mm:ss")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "生成时间")
	private Date generateTime;
	/**支付时间*/
	@Excel(name = "支付时间", width = 20, format = "yyyy-MM-dd HH:mm:ss")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "支付时间")
	private Date payTime;
	/**会员ID*/
	@Excel(name = "会员ID", width = 15)
    @ApiModelProperty(value = "会员ID")
	private String memberId;
	/**会员名称*/
	@Excel(name = "会员名称", width = 15)
	@ApiModelProperty(value = "会员名称")
	private String memberName;
	/**删除状态(0-正常,1-已删除)*/
	@Excel(name = "删除状态", width = 15, dicCode="del_flag")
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
	/**剧目名称*/
	@Excel(name = "剧目名称", width = 15)
	@ApiModelProperty(value = "剧目名称")
	private String dramaName;
	/**制片方名称*/
	@Excel(name = "制片方名称", width = 15)
	@ApiModelProperty(value = "制片方名称")
	private String departName;
	/**集数*/
	@Excel(name = "集数", width = 15)
	@ApiModelProperty(value = "集数")
	private String dramaSeries;
}
