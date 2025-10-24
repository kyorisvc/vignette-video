package org.jeecg.modules.basics.publicize.entity;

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
 * @Description: 提现记录
 * @Author: jeecg-boot
 * @Date:   2024-07-15
 * @Version: V1.0
 */
@Data
@TableName("bx_publicize_withdraw")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value="bx_publicize_withdraw对象", description="提现记录")
public class PublicizeWithdraw extends JeecgEntity {

	/**会员ID*/
	@Excel(name = "会员ID", width = 15)
	@ApiModelProperty(value = "会员ID")
	private String memberId;
	/**会员昵称*/
	@Excel(name = "会员昵称", width = 15)
	@ApiModelProperty(value = "会员昵称")
	private String memberName;
	/**提现状态（1.待审核，2.提现成功）*/
	@Excel(name = "提现状态", width = 15, dicCode = "withdraw_state")
	@ApiModelProperty(value = "提现状态")
	@Dict(dicCode = "withdraw_state")
	private Integer withdrawState;
	/**提现金额*/
	@Excel(name = "提现金额", width = 15)
    @ApiModelProperty(value = "提现金额")
	private java.math.BigDecimal withdrawAmount;
	/**提现时间*/
	@Excel(name = "提现时间", width = 20, format = "yyyy-MM-dd HH:mm:ss")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "提现时间")
	private Date withdrawTime;
	/**真实姓名*/
	@Excel(name = "真实姓名", width = 15)
    @ApiModelProperty(value = "真实姓名")
	private String realName;
	/**联系电话*/
	@Excel(name = "联系电话", width = 15)
    @ApiModelProperty(value = "联系电话")
	private String phone;
	/**收款码*/
	@Excel(name = "收款码", width = 15)
    @ApiModelProperty(value = "收款码")
	private String paymentCode;
	/**提现附件*/
	@Excel(name = "提现附件", width = 15)
    @ApiModelProperty(value = "提现附件")
	private String withdrawAnnex;
	/**提现备注*/
	@Excel(name = "提现备注", width = 15)
    @ApiModelProperty(value = "提现备注")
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
}
