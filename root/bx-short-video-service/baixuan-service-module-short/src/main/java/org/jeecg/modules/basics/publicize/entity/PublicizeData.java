package org.jeecg.modules.basics.publicize.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;
import org.jeecg.common.aspect.annotation.Dict;
import org.jeecg.common.system.base.entity.JeecgEntity;
import org.jeecgframework.poi.excel.annotation.Excel;

import java.math.BigDecimal;

/**
 * @Description: 推广数据
 * @Author: jeecg-boot
 * @Date: 2024-07-15
 * @Version: V1.0
 */
@Data
@TableName("bx_publicize_data")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value = "bx_publicize_data对象", description = "推广数据")
public class PublicizeData extends JeecgEntity {

    /**
     * 会员ID
     */
    @Excel(name = "会员ID", width = 15)
    @ApiModelProperty(value = "会员ID")
    private String memberId;
    /**
     * 会员昵称
     */
    @Excel(name = "会员昵称", width = 15)
    @ApiModelProperty(value = "会员昵称")
    private String memberName;
    /**
     * 推广状态（1.启用，2.禁用）
     */
    @Excel(name = "推广状态", width = 15, dicCode = "state")
    @ApiModelProperty(value = "推广状态")
    @Dict(dicCode = "state")
    private Integer state;
    /**
     * 真实姓名
     */
    @Excel(name = "真实姓名", width = 15)
    @ApiModelProperty(value = "真实姓名")
    private String realName;
    /**
     * 联系电话
     */
    @Excel(name = "联系电话", width = 15)
    @ApiModelProperty(value = "联系电话")
    private String phone;
    /**
     * 收款码
     */
    @Excel(name = "收款码", width = 15)
    @ApiModelProperty(value = "收款码")
    private String paymentCode;
    /**
     * 删除状态(0-正常,1-删除)
     */
    @Excel(name = "删除状态", width = 15, dicCode = "del_flag")
    @ApiModelProperty(value = "删除状态")
    @TableLogic
    private Integer delFlag;
    /**
     * 租户ID
     */
    @Excel(name = "租户ID", width = 15)
    @ApiModelProperty(value = "租户ID")
    private Integer tenantId;
    /**
     * 所属部门
     */
    @Excel(name = "所属部门", width = 15)
    @ApiModelProperty(value = "所属部门")
    private String sysOrgCode;


    /**
     * 可提现金额
     */
    @Excel(name = "可提现金额", width = 15)
    @ApiModelProperty(value = "可提现金额")
    @TableField(exist = false)
    private BigDecimal canWithdrawAmount;
    /**
     * 待结算金额
     */
    @Excel(name = "待结算金额", width = 15)
    @ApiModelProperty(value = "待结算金额")
    @TableField(exist = false)
    private BigDecimal staySettlementAmount;
    /**
     * 累积分成金额
     */
    @Excel(name = "累积分成金额", width = 15)
    @ApiModelProperty(value = "累积分成金额")
    @TableField(exist = false)
    private BigDecimal accrueDivideAmount;
    /**
     * 累积交易金额
     */
    @Excel(name = "累积交易金额", width = 15)
    @ApiModelProperty(value = "累积交易金额")
    @TableField(exist = false)
    private BigDecimal accrueTradeAmount;
    /**
     * 一级佣户数
     */
    @Excel(name = "一级佣户数", width = 15)
    @ApiModelProperty(value = "一级佣户数")
    @TableField(exist = false)
    private Integer oneLevelNumber;
    /**
     * 二级佣户数
     */
    @Excel(name = "二级佣户数", width = 15)
    @ApiModelProperty(value = "二级佣户数")
    @TableField(exist = false)
    private Integer twoLevelNumber;
    /**
     * 今日推广人数
     */
    @Excel(name = "累积推广人数", width = 15)
    @ApiModelProperty(value = "累积推广人数")
    @TableField(exist = false)
    private Integer accruePublicizeNumber;
    /**
     * 今日分成金额
     */
    @Excel(name = "今日分成金额", width = 15)
    @ApiModelProperty(value = "今日分成金额")
    @TableField(exist = false)
    private BigDecimal todayDivideAmount;
    /**
     * 今日交易金额
     */
    @Excel(name = "今日交易金额", width = 15)
    @ApiModelProperty(value = "今日交易金额")
    @TableField(exist = false)
    private BigDecimal todayTradeAmount;
    /**
     * 今日推广人数
     */
    @Excel(name = "今日推广人数", width = 15)
    @ApiModelProperty(value = "今日推广人数")
    @TableField(exist = false)
    private Integer todayPublicizeNumber;
}
