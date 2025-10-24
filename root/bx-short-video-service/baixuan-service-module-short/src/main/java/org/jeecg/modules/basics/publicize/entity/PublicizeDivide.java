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
 * @Description: 分成记录
 * @Author: jeecg-boot
 * @Date:   2024-07-15
 * @Version: V1.0
 */
@Data
@TableName("bx_publicize_divide")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value="bx_publicize_divide对象", description="分成记录")
public class PublicizeDivide extends JeecgEntity {

	/**任务id*/
	@Excel(name = "任务id", width = 15)
    @ApiModelProperty(value = "任务id")
	private String taskId;
	/**任务名称*/
	@Excel(name = "任务名称", width = 15)
    @ApiModelProperty(value = "任务名称")
	private String taskName;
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
	/**结算状态（1.已结算，2.未结算）*/
	@Excel(name = "结算状态", width = 15, dicCode = "settle_accounts_state")
	@ApiModelProperty(value = "结算状态")
	@Dict(dicCode = "settle_accounts_state")
	private Integer settleAccountsState;
	/**绑定会员ID*/
	@Excel(name = "绑定会员ID", width = 15)
    @ApiModelProperty(value = "绑定会员ID")
	private String bindMemberId;
	/**绑定会员昵称*/
	@Excel(name = "绑定会员昵称", width = 15)
    @ApiModelProperty(value = "绑定会员昵称")
	private String bindMemberName;
	/**推广比例*/
	@Excel(name = "推广比例", width = 15)
    @ApiModelProperty(value = "推广比例")
	private BigDecimal taskRatio;
	/**分成金额*/
	@Excel(name = "分成金额", width = 15)
    @ApiModelProperty(value = "分成金额")
	private BigDecimal divideAmount;
	/**推广分类(1.一级,2.二级)*/
	@Excel(name = "推广分类", width = 15, dicCode = "divide_type")
	@ApiModelProperty(value = "推广分类")
	@Dict(dicCode = "divide_type")
	private Integer divideType;
	/**会员ID*/
	@Excel(name = "会员ID", width = 15)
    @ApiModelProperty(value = "会员ID")
	private String memberId;
	/**会员昵称*/
	@Excel(name = "会员昵称", width = 15)
    @ApiModelProperty(value = "会员昵称")
	private String memberName;
	/**订单编号*/
	@Excel(name = "订单编号", width = 15)
    @ApiModelProperty(value = "订单编号")
	private String orderSn;
	/**充值金额*/
	@Excel(name = "充值金额", width = 15)
    @ApiModelProperty(value = "充值金额")
	private BigDecimal unrealMoney;
	/**支付方式*/
	@Excel(name = "支付方式", width = 15)
    @ApiModelProperty(value = "支付方式")
	private String payMethod;
	/**支付时间*/
	@Excel(name = "支付时间", width = 20, format = "yyyy-MM-dd HH:mm:ss")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "支付时间")
	private Date payTime;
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



	@ApiModelProperty(value = "真实姓名")
	@TableField(exist = false)
	private String realName;
	@ApiModelProperty(value = "联系电话")
	@TableField(exist = false)
	private String phone;
	@ApiModelProperty(value = "收款码")
	@TableField(exist = false)
	private String paymentCode;
}
