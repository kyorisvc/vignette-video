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
 * @Description: 云存储配置
 * @Author: jeecg-boot
 * @Date: 2024-04-26
 * @Version: V1.0
 */
@Data
@TableName("bx_allocat_storage")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value = "bx_allocat_storage对象", description = "云存储配置")
public class AllocatStorage extends JeecgEntity {


    /**
     * 存储类型
     */
    @Excel(name = "存储类型", width = 15)
    @ApiModelProperty(value = "存储类型")
    private String storageType;
    /**
     * CDN地址
     */
    @Excel(name = "CDN地址", width = 15)
    @ApiModelProperty(value = "CDN地址")
    private String cdnUrl;
    /**
     * AccessKeyID
     */
    @Excel(name = "AccessKeyID", width = 15)
    @ApiModelProperty(value = "AccessKeyID")
    private String accessKeyId;
    /**
     * AccessKeySecret
     */
    @Excel(name = "AccessKeySecret", width = 15)
    @ApiModelProperty(value = "AccessKeySecret")
    private String accessKeySecret;
    /**
     * BucketName
     */
    @Excel(name = "BucketName", width = 15)
    @ApiModelProperty(value = "BucketName")
    private String bucketName;
    /**
     * Endpoin
     */
    @Excel(name = "Endpoin", width = 15)
    @ApiModelProperty(value = "Endpoin")
    private String endpoint;
    /**
     * 最大可传
     */
    @Excel(name = "最大可传", width = 15)
    @ApiModelProperty(value = "最大可传")
    private String passMax;
    /**
     * 存储状态(1-启用,0-禁用)
     */
    @Excel(name = "存储状态", width = 15, dicCode = "storage_status")
    @ApiModelProperty(value = "存储状态")
    @Dict(dicCode = "storage_status")
    private String storageStatus;
    /**
     * 同步删除(1-启用,0-禁用)
     */
    @Excel(name = "同步删除", width = 15, dicCode = "together_del")
    @ApiModelProperty(value = "同步删除")
    @Dict(dicCode = "together_del")
    private String togetherDel;
    /**
     * API接口使用云存储(1-启用,0-禁用)
     */
    @Excel(name = "API接口使用云存储", width = 15, dicCode = "apply_state")
    @ApiModelProperty(value = "API接口使用云存储")
    @Dict(dicCode = "apply_state")
    private String applyState;
    /**
     * 免登录上传类型(1-API,2-前台,3-后台)
     */
    @Excel(name = "免登录上传类型", width = 15, dicCode = "storage_pass_type")
    @ApiModelProperty(value = "免登录上传类型")
    @Dict(dicCode = "storage_pass_type")
    private String passType;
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
