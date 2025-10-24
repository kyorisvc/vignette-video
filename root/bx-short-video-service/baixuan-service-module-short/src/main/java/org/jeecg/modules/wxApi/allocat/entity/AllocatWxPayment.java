package org.jeecg.modules.wxApi.allocat.entity;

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
 * @Description: 微信支付配置
 * @Author: jeecg-boot
 * @Date: 2024-04-26
 * @Version: V1.0
 */
@Data
@TableName("bx_allocat_wx_payment")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value = "bx_allocat_wx_payment对象", description = "微信支付配置")
public class AllocatWxPayment extends JeecgEntity {

    /**
     * 应用平台类型(1-APP,2-小程序,3-公众号,4-H5)
     */
    @Excel(name = "应用平台类型", width = 15, dicCode = "platform_type")
    @ApiModelProperty(value = "应用平台类型")
    @Dict(dicCode = "platform_type")
    private String platformType;
    /**
     * 商户号名称
     */
    @Excel(name = "商户号名称", width = 15)
    @ApiModelProperty(value = "商户号名称")
    private String merchantName;
    /**
     * 商户号
     */
    @Excel(name = "商户号", width = 15)
    @ApiModelProperty(value = "商户号")
    private String merchantId;
    /**
     * 商户证书
     */
    @Excel(name = "商户证书", width = 15)
    @ApiModelProperty(value = "商户证书")
    private String merchantCard;
    /**
     * 商户Key证书
     */
    @Excel(name = "商户Key证书", width = 15)
    @ApiModelProperty(value = "商户Key证书")
    private String merchantKeyCard;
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
    /**
     * 支付回调URL
     */
    @Excel(name = "支付回调URL", width = 25)
    @ApiModelProperty(value = "支付回调URL")
    private String notifyUrl;
    /**
     * 支付APIKEY
     */
    @Excel(name = "支付APIKEY", width = 25)
    @ApiModelProperty(value = "支付APIKEY")
    private String apiKey;
    /**
     * H5跳转链接
     */
    @Excel(name = "H5跳转链接", width = 25)
    @ApiModelProperty(value = "H5跳转链接")
    private String redirectUrl;

    @TableField(exist = false)
    private String departId;
}
