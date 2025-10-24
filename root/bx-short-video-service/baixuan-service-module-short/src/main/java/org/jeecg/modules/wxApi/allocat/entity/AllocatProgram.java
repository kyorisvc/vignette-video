package org.jeecg.modules.wxApi.allocat.entity;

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
 * @Description: 微信小程序配置
 * @Author: jeecg-boot
 * @Date: 2024-04-26
 * @Version: V1.0
 */
@Data
@TableName("bx_allocat_program")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value = "bx_allocat_program对象", description = "微信小程序配置")
public class AllocatProgram extends JeecgEntity {

    /**
     * 小程序名称
     */
    @Excel(name = "小程序名称", width = 15)
    @ApiModelProperty(value = "小程序名称")
    private String programName;
    /**
     * 配置域名
     */
    @Excel(name = "配置域名", width = 15)
    @ApiModelProperty(value = "配置域名")
    private String domainUrl;
    /**
     * AppID
     */
    @Excel(name = "AppID", width = 15)
    @ApiModelProperty(value = "AppID")
    private String appId;
    /**
     * AppSecret
     */
    @Excel(name = "AppSecret", width = 15)
    @ApiModelProperty(value = "AppSecret")
    private String appSecret;
    /**
     * 版本编号
     */
    @Excel(name = "版本编号", width = 15)
    @ApiModelProperty(value = "版本编号")
    private String version;
    /**
     * 首页主题(1-默认,2-其他)
     */
    @Excel(name = "首页主题", width = 15, dicCode = "program_theme_type")
    @ApiModelProperty(value = "首页主题")
    @Dict(dicCode = "program_theme_type")
    private Integer themeType;
    /**
     * 品牌标志
     */
    @Excel(name = "品牌标志", width = 15)
    @ApiModelProperty(value = "品牌标志")
    private String brandLogo;
    /**
     * 默认头像
     */
    @Excel(name = "默认头像", width = 15)
    @ApiModelProperty(value = "默认头像")
    private String themeLogo;
    /**
     * 头像背景
     */
    @Excel(name = "头像背景", width = 15)
    @ApiModelProperty(value = "头像背景")
    private String avatarLogo;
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
     * 播放插件(1.短剧播放器,2.自研播放器)
     */
    @Excel(name = "首页主题", width = 15, dicCode = "play_plugin")
    @ApiModelProperty(value = "首页主题")
    @Dict(dicCode = "play_plugin")
    private Integer playPlugin;
    /**
     * 广告解锁剧集(1-启用,0-禁用)
     */
    @Excel(name = "广告解锁剧集", width = 15, dicCode = "unlock_state")
    @ApiModelProperty(value = "广告解锁剧集")
    @Dict(dicCode = "unlock_state")
    private Integer unlockState;
    /**
     * 解锁上限
     */
    @Excel(name = "解锁上限", width = 15)
    @ApiModelProperty(value = "解锁上限")
    private Integer unlockUpperLimit;
    /**
     * 登录设置(1.微信登录,2.密码登录,3.验证码登录,4.手机快捷登录)
     */
    @Excel(name = "登录设置", width = 15, dicCode = "login_settings")
    @ApiModelProperty(value = "登录设置")
    @Dict(dicCode = "login_settings")
    private Integer loginSettings;
    /** 运营图标 */
    @Excel(name = "运营图标", width = 15)
    @ApiModelProperty(value = "运营图标")
    private String operateLogo;



    @TableField(exist = false)
    private String departId;
}
