package org.jeecg.modules.basics.allocat.entity;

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
 * @Description: 功能管理表
 * @Author: jeecg-boot
 * @Date: 2024-04-27
 * @Version: V1.0
 */
@Data
@TableName("bx_allocat_function")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value = "bx_allocat_function对象", description = "功能管理表")
public class AllocatFunction extends JeecgEntity {

    /**
     * 功能名称
     */
    @Excel(name = "功能名称", width = 15)
    @ApiModelProperty(value = "功能名称")
    private String functionName;
    /**
     * 功能状态（1-启用显示,0-禁用隐藏)
     */
    @Excel(name = "功能状态", width = 15, dicCode = "function_status")
    @ApiModelProperty(value = "功能状态")
    @Dict(dicCode = "function_status")
    private String functionStatus;
    /**
     * 跳转链接
     */
    @Excel(name = "跳转链接", width = 15)
    @ApiModelProperty(value = "跳转链接")
    private String functionUrl;
    /**
     * 功能图标
     */
    @Excel(name = "功能图标", width = 15)
    @ApiModelProperty(value = "功能图标")
    private Object functionLogo;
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
}
