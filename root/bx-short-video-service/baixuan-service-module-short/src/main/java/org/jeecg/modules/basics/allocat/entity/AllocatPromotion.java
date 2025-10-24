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
@TableName("bx_allocat_promotion")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value = "bx_allocat_promotion对象", description = "推广配置")
public class AllocatPromotion extends JeecgEntity {

    /**
     * 推广状态
     */
    @Excel(name = "推广状态", width = 15)
    @ApiModelProperty(value = "推广状态，1-启，0-停")
    private String promotionStatus;
    /**
     * 一级比例
     */
    @Excel(name = "一级比例", width = 15)
    @ApiModelProperty(value = "一级比例")
    private Integer firstRatio;
    /**
     * 二级比例
     */
    @Excel(name = "二级比例", width = 15)
    @ApiModelProperty(value = "二级比例")
    private Integer secondRatio;
    /**
     * 绑定类型(1-无限制,2-设置期限)
     */
    @Excel(name = "绑定类型", width = 15, dicCode = "promotion_bind_type")
    @ApiModelProperty(value = "会员状态")
    private String promotionBindType;
    /**
     * 期限天数,绑定类型为2时必填
     */
    @Excel(name = "期限天数", width = 15)
    @ApiModelProperty(value = "期限天数")
    private Integer promotionBindDays;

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
    private String sysOrgCode;

    @TableField(exist = false)
    private String departId;
}
