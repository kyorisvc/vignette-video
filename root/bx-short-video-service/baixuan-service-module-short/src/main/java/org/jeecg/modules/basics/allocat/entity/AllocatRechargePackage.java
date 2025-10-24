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

import java.math.BigDecimal;

/**
 * @Description: 充值套餐表
 * @Author: jeecg-boot
 * @Date: 2024-04-27
 * @Version: V1.0
 */
@Data
@TableName("bx_allocat_recharge_package")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value = "bx_allocat_recharge_package对象", description = "充值套餐表")
public class AllocatRechargePackage extends JeecgEntity {

    /**
     * 充值名称
     */
    @Excel(name = "充值名称", width = 15)
    @ApiModelProperty(value = "充值名称")
    private String packageName;
    /**
     * 套餐金额
     */
    @Excel(name = "套餐金额", width = 15)
    @ApiModelProperty(value = "套餐金额")
    private BigDecimal packageMoney;
    /**
     * 赠送币
     */
    @Excel(name = "赠送币", width = 15)
    @ApiModelProperty(value = "赠送币")
    private BigDecimal giftCoins;
    /**
     * 实际到账
     */
    @Excel(name = "实际到账", width = 15)
    @ApiModelProperty(value = "实际到账")
    private BigDecimal actualReceipt;
    /**
     * 充值状态（1-启用显示,0-禁用隐藏)
     */
    @Excel(name = "充值状态", width = 15, dicCode = "package_status")
    @ApiModelProperty(value = "充值状态")
    @Dict(dicCode = "package_status")
    private String packageStatus;
    /**
     * 充值描述
     */
    @Excel(name = "充值描述", width = 15)
    @ApiModelProperty(value = "充值描述")
    private String packageDescribe;
    /**
     * 排序
     */
    @Excel(name = "排序", width = 15)
    @ApiModelProperty(value = "排序")
    private Integer sort;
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

    @ApiModelProperty(value = "剧目id")
    @TableField(exist = false)
    private String dramaId;

    @ApiModelProperty(value = "剧集集数")
    @TableField(exist = false)
    private String dramaSeries;

    @ApiModelProperty(value = "充值币")
    @TableField(exist = false)
    private BigDecimal rechargeCoins;
    /**
     * 充值标识(1.虚拟支付,2.微信支付)
     */
    @Excel(name = "道具标识", width = 25, dicCode = "prop_mark")
    @ApiModelProperty(value = "道具标识")
    @Dict(dicCode = "prop_mark")
    private Integer package_mark;

    /*
     * 充值图标
     * */
    @Excel(name = "充值图标", width = 25)
    @ApiModelProperty(value = "充值图标")
    private String packageUrl;
}
