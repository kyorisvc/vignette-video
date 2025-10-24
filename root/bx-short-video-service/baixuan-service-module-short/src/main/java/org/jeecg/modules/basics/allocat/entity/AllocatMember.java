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
 * @Description: 会员配置
 * @Author: jeecg-boot
 * @Date: 2024-04-26
 * @Version: V1.0
 */
@Data
@TableName("bx_allocat_member")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value = "bx_allocat_member对象", description = "会员配置")
public class AllocatMember extends JeecgEntity {

    /**
     * 会员背景
     */
    @Excel(name = "会员背景", width = 15)
    @ApiModelProperty(value = "会员背景")
    private String backgRound;
    /**
     * 会员图标
     */
    @Excel(name = "会员图标", width = 15)
    @ApiModelProperty(value = "会员图标")
    private String backgLogo;
    /**
     * 会员状态(1-启用,0-禁用)
     */
    @Excel(name = "会员状态", width = 15, dicCode = "sys_member_state")
    @ApiModelProperty(value = "会员状态")
    @Dict(dicCode = "sys_member_state")
    private String sysMemberState;
    /**
     * 引导描述
     */
    @Excel(name = "引导描述", width = 15)
    @ApiModelProperty(value = "引导描述")
    private String remarks;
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
