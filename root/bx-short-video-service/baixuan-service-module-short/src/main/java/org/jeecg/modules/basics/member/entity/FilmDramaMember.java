package org.jeecg.modules.basics.member.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;
import org.jeecg.common.aspect.annotation.Dict;
import org.jeecg.common.system.base.entity.JeecgEntity;
import org.jeecgframework.poi.excel.annotation.Excel;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @Description: 会员管理表
 * @Author: jeecg-boot
 * @Date: 2024-04-30
 * @Version: V1.0
 */
@Data
@TableName("bx_film_drama_member")
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
@ApiModel(value = "bx_film_drama_member对象", description = "会员管理表")
public class FilmDramaMember extends JeecgEntity {

    /**
     * 会员ID
     */
    @Excel(name = "会员ID", width = 15)
    @ApiModelProperty(value = "会员ID")
    private Integer memberId;
    /**
     * 会员昵称
     */
    @Excel(name = "会员昵称", width = 15)
    @ApiModelProperty(value = "会员昵称")
    private String memberName;
    /**
     * 微信登录openid
     */
    @Excel(name = "微信登录openid", width = 15)
    @ApiModelProperty(value = "微信登录openid")
    private String weixinOpenid;
    /**
     * 微信登录会话KEY
     */
    @Excel(name = "微信登录会话KEY", width = 15)
    @ApiModelProperty(value = "微信登录会话KEY")
    private String sessionKey;
    /**
     * 总计余额
     */
    @Excel(name = "总计余额", width = 15)
    @ApiModelProperty(value = "总计余额")
    private BigDecimal totalBalance;
    /**
     * 充值余额
     */
    @Excel(name = "充值余额", width = 15)
    @ApiModelProperty(value = "充值余额")
    private BigDecimal unrealBalance;
    /**
     * 赠送余额
     */
    @Excel(name = "赠送余额", width = 15)
    @ApiModelProperty(value = "赠送余额")
    private BigDecimal giftsBalance;
    /**
     * 累积金额
     */
    @Excel(name = "累积金额", width = 15)
    @ApiModelProperty(value = "累积金额")
    private BigDecimal accumulatedRecharge;
    /**
     * 累积消费
     */
    @Excel(name = "累积消费", width = 15)
    @ApiModelProperty(value = "累积消费")
    private BigDecimal accumulatedConsumption;
    /**
     * 累积充值
     */
    @Excel(name = "累积充值", width = 15)
    @ApiModelProperty(value = "累积充值")
    private BigDecimal accumulatedUnreal;
    /**
     * 累积赠送
     */
    @Excel(name = "累积赠送", width = 15)
    @ApiModelProperty(value = "累积赠送")
    private BigDecimal accumulatedGifts;
    /**
     * 注册时间
     */
    @Excel(name = "注册时间", width = 20, format = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "注册时间")
    private Date registerTime;
    /**
     * 会员状态（1-启用显示,0-禁用隐藏)
     */
    @Excel(name = "会员状态", width = 15, dicCode = "member_status")
    @ApiModelProperty(value = "会员状态")
    @Dict(dicCode = "member_status")
    private String memberStatus;
    /**
     * 租户ID
     */
    @Excel(name = "租户ID", width = 15)
    @ApiModelProperty(value = "租户ID")
    private Integer tenantId;
    /**
     * 删除状态(0-正常,1-删除)
     */
    @Excel(name = "删除状态", width = 15, dicCode = "del_flag")
    @ApiModelProperty(value = "删除状态")
    @TableLogic
    private Integer delFlag;
    /**
     * 部门编码
     */
    @Excel(name = "部门编码", width = 25)
    @ApiModelProperty(value = "部门编码")
    private String sysOrgCode;
    /**
     * 到期时间
     */
    @Excel(name = "到期时间", width = 20, format = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "到期时间")
    private Date expireTime;
    /**
     * 扣费设置（1.开启，2.关闭）
     */
    @Excel(name = "扣费设置", width = 15, dicCode = "member_status")
    @ApiModelProperty(value = "扣费设置")
    @Dict(dicCode = "renew_status")
    private Integer renewStatus;
    /**
     * 账号
     */
    @Excel(name = "账号", width = 15)
    @ApiModelProperty(value = "账号")
    private String accountNumber;
    /**
     * 密码
     */
    @Excel(name = "密码", width = 15)
    @ApiModelProperty(value = "密码")
    private String password;
    /**
     * 登录唯一标识
     */
    @Excel(name = "登录唯一标识", width = 15)
    @ApiModelProperty(value = "登录唯一标识")
    private String logonOnly;
    /**
     * 登录类型
     */
    @Excel(name = "登录类型", width = 15)
    @ApiModelProperty(value = "登录类型")
    private String logonType;

}
