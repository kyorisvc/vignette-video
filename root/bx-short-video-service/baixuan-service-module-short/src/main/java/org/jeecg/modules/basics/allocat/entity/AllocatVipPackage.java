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
 * @Description: 套餐管理
 * @Author: jeecg-boot
 * @Date: 2024-04-24
 * @Version: V1.0
 */
@Data
@TableName("bx_allocat_vip_package")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value = "bx_allocat_vip_package对象", description = "套餐管理")
public class AllocatVipPackage extends JeecgEntity {

    /**
     * 套餐名称
     */
    @Excel(name = "套餐名称", width = 15)
    @ApiModelProperty(value = "套餐名称")
    private String packageName;
    /**
     * 套餐模式(1-天,2-周,3-月,4-年)
     */
    @Excel(name = "套餐模式", width = 15, dicCode = "package_type")
    @Dict(dicCode = "package_type")
    private String packageType;
    /**
     * 套餐时长
     */
    @Excel(name = "套餐时长", width = 15)
    @ApiModelProperty(value = "套餐时长")
    private Integer packageDuration;
    /**
     * 套餐原价
     */
    @Excel(name = "套餐原价", width = 15)
    @ApiModelProperty(value = "套餐原价")
    private java.math.BigDecimal packagePrice;
    /**
     * 套餐金额
     */
    @Excel(name = "套餐金额", width = 15)
    @ApiModelProperty(value = "套餐金额")
    private java.math.BigDecimal packageMoney;
    /**
     * 套餐描述
     */
    @Excel(name = "套餐描述", width = 15)
    @ApiModelProperty(value = "套餐描述")
    private String packageDescribe;
    /**
     * 套餐状态（1-启用显示,0-禁用隐藏)
     */
    @Excel(name = "套餐状态", width = 15, dicCode = "package_status")
    @ApiModelProperty(value = "套餐状态")
    @Dict(dicCode = "package_status")
    private String packageStatus;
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
    /** 部门编码 */
    @Excel(name="部门编码",width=25)
    @ApiModelProperty(value = "部门编码")
    private java.lang.String sysOrgCode;
    /**
     * 道具图片
     */
    @Excel(name = "道具图片", width = 25)
    @ApiModelProperty(value = "道具图片")
    private String itemUrl;
    /**
     * 道具标识(1.虚拟支付,2.微信支付)
     */
    @Excel(name = "道具标识", width = 25, dicCode = "prop_mark")
    @ApiModelProperty(value = "道具标识")
    @Dict(dicCode = "prop_mark")
    private Integer propMark;
    /**
     * 发布状态(0-上传中 1-id已经存在 2-发布成功 3-发布失败 4-未发布)
     */
    @Excel(name = "发布状态", width = 25)
    @ApiModelProperty(value = "发布状态")
    private Integer publishStatus;
    /**
     * 发布错误码
     */
    @Excel(name = "发布错误码", width = 25)
    @ApiModelProperty(value = "发布错误码")
    private Integer publishErrcode;
    /**
     * 发布错误信息
     */
    @Excel(name = "发布错误信息", width = 25)
    @ApiModelProperty(value = "发布错误信息")
    private String publishErrmsg;
    /**
     * 上传状态(0-上传中 1-id已经存在 2-上传成功 3-上传失败 4-未上传)
     */
    @Excel(name = "上传状态", width = 25)
    @ApiModelProperty(value = "上传状态")
    private Integer uploadStatus;
    /**
     * 上传错误码
     */
    @Excel(name = "上传错误码", width = 25)
    @ApiModelProperty(value = "上传错误码")
    private Integer uploadErrcode;
    /**
     * 上传错误信息
     */
    @Excel(name = "上传错误信息", width = 25)
    @ApiModelProperty(value = "上传错误信息")
    private String uploadErrmsg;

    /*
    * 充值图标
    * */
    @Excel(name = "充值图标", width = 25)
    @ApiModelProperty(value = "充值图标")
    private String packageUrl;

}
