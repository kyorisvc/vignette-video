package org.jeecg.modules.basics.allocat.entity;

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

/**
 * @Description: 充值设置
 * @Author: jeecg-boot
 * @Date: 2024-04-26
 * @Version: V1.0
 */
@Data
@TableName("bx_allocat_recharge")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value = "bx_allocat_recharge对象", description = "充值设置")
public class AllocatRecharge extends JeecgEntity {

    /**
     * 币值名称
     */
    @Excel(name = "币值名称", width = 15)
    @ApiModelProperty(value = "币值名称")
    private String currencyName;
    /**
     * 比例设置
     */
    @Excel(name = "比例设置", width = 15)
    @ApiModelProperty(value = "比例设置")
    private Integer proportSetUp;
    /**
     * 期限设置
     */
    @Excel(name = "期限设置", width = 15)
    @ApiModelProperty(value = "期限设置")
    private Integer termSetUp;
    /**
     * 充值开关(1-启用,0-禁用)
     */
    @Excel(name = "充值开关", width = 15, dicCode = "recharge_state")
    @ApiModelProperty(value = "充值开关")
    @Dict(dicCode = "recharge_state")
    private String rechargeState;
    /**
     * 删除状态(0-正常,1-已删除)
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
     * 部门编码
     */
    @Excel(name = "部门编码", width = 25)
    @ApiModelProperty(value = "部门编码")
    private java.lang.String sysOrgCode;

    @TableField(exist = false)
    private String departId;
}
