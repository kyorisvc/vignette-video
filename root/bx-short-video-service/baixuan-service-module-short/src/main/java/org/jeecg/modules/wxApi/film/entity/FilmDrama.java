package org.jeecg.modules.wxApi.film.entity;

import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.jeecg.common.aspect.annotation.Dict;
import org.jeecg.common.system.base.entity.JeecgEntity;
import org.jeecgframework.poi.excel.annotation.Excel;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

/**
 * @Description: 微信剧目信息
 * @Author: jeecg-boot
 * @Date: 2024-04-30
 * @Version: V1.0
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("bx_film_drama")
@ApiModel(value = "bx_film_drama对象", description = "剧目信息")
public class FilmDrama extends JeecgEntity {

    /**
     * 剧目名称
     */
    @Excel(name = "剧目名称", width = 15)
    @ApiModelProperty(value = "剧目名称")
    private String dramaName;
    /**
     * 剧目id
     */
    @Excel(name = "剧目id", width = 15)
    @ApiModelProperty(value = "剧目id")
    private String dramaId;
    /**
     * 制作方名称
     */
    @Excel(name = "制作方名称", width = 15)
    @ApiModelProperty(value = "制作方名称")
    private String producerName;
    /**
     * 推荐语
     */
    @Excel(name = "推荐语", width = 15)
    @ApiModelProperty(value = "推荐语")
    private String recommendationLanguage;
    /**
     * 制作方id
     */
    @Excel(name = "制作方id", width = 15)
    @ApiModelProperty(value = "制作方id")
    private String producerId;
    /**
     * 总集数
     */
    @Excel(name = "总集数", width = 15)
    @ApiModelProperty(value = "总集数")
    private Integer totalEpisodes;
    /**
     * 资质类型 1-剧目备案号，2-网络剧片发行许可
     */
    @Excel(name = "资质类型", width = 15)
    @ApiModelProperty(value = "资质类型:1-剧目备案号，2-网络剧片发行许可")
    @Dict(dicCode = "qualifications_category")
    private String qualificationsCategory;

    @Excel(name = "备案号", width = 15)
    @ApiModelProperty(value = "备案号")
    private String recordNumber;
    /**
     * 发行许可
     */
    @Excel(name = "发行许可", width = 15)
    @ApiModelProperty(value = "发行许可")
    private String issuanceLicense;
    /**
     * 发行许可图片
     */
    @Excel(name = "发行许可图片", width = 15)
    @ApiModelProperty(value = "发行许可图片")
    private String issuanceLicensePhoto;
    /**
     * 成本配置文件
     */
    @Excel(name = "成本配置文件", width = 15)
    @ApiModelProperty(value = "成本配置文件")
    private String costCommitmentLetter;
    /**
     * 剧目制作成本（单位：万元）
     */
    @Excel(name = "剧目制作成本（单位：万元）", width = 15)
    @ApiModelProperty(value = "剧目制作成本（单位：万元）")
    private String costOfProduction;
    /**
     * 剧目海报
     */
    @Excel(name = "剧目海报", width = 15)
    @ApiModelProperty(value = "剧目海报")
    private String dramaPoster;

    /**
     * 推广海报
     */
    @Excel(name = "推广海报", width = 15)
    @ApiModelProperty(value = "推广海报")
    private String promotionPoster;

    /**
     * 授权材料
     */
    @Excel(name = "授权材料", width = 15)
    @ApiModelProperty(value = "授权材料")
    private String licenseMaterial;
    /**
     * 短剧模式(1-免费模式,2-付费模式)
     */
    @Excel(name = "短剧模式", width = 15, dicCode = "drama_mode")
    @ApiModelProperty(value = "短剧模式")
    @Dict(dicCode = "drama_mode")
    private String dramaMode;
    /**
     * 所属频道(1-男生,2-女生)
     */
    @Excel(name = "所属频道", width = 15, dicCode = "channel")
    @ApiModelProperty(value = "所属频道")
    @Dict(dicCode = "dramaChannel")
    private String dramaChannel;
    /**
     * 短剧标志(1-推荐,2-精选)
     */
    @Excel(name = "短剧标志", width = 15, dicCode = "drama_sign")
    @ApiModelProperty(value = "短剧标志")
    @Dict(dicCode = "drama_sign")
    private String dramaSign;
    /**
     * 地区分类
     */
    @Excel(name = "地区分类", width = 15, dicCode = "region_classify")
    @ApiModelProperty(value = "地区分类(字典配置)")
    @Dict(dicCode = "region_classify")
    private String regionClassify;
    /**
     * 短剧分类 储存选择短剧分类的id
     */
    @Excel(name = "短剧分类", width = 15)
    @ApiModelProperty(value = "短剧分类")
    private String dramaClassify;
    /**
     * 所属年份
     */
    @Excel(name = "所属年份", width = 15)
    @ApiModelProperty(value = "所属年份")
    private String dramaYear;
    /**
     * 上线时间
     */
    @Excel(name = "上线时间", width = 15)
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "上线时间")
    private Date onlineTime;

    @ApiModelProperty(value = "短剧授权类型(1-指定，2-长期)")
    @Dict(dicCode = "drama_auth_type")
    private String dramaAuthType;

    @ApiModelProperty(value = "短剧授权开始时间")
    private String dramaAuthTimeStart;

    @ApiModelProperty(value = "短剧授权结束时间")
    private String dramaAuthTimeEnd;
    /**
     * 免费起始剧集
     */
    @Excel(name = "免费起始剧集", width = 15)
    @ApiModelProperty(value = "免费起始剧集")
    private Integer dramaFreeStart;
    /**
     * 免费结束剧集
     */
    @Excel(name = "免费结束剧集", width = 15)
    @ApiModelProperty(value = "免费结束剧集")
    private Integer dramaFreeEnd;
    /**
     * 解锁模式(1-广告解锁,2-付费解锁)
     */
    @Excel(name = "解锁模式", width = 15, dicCode = "unlock_mode")
    @ApiModelProperty(value = "解锁模式")
    @Dict(dicCode = "unlock_mode")
    private String unlockMode;
    /**
     * 解锁集数
     */
    @Excel(name = "解锁集数", width = 15)
    @ApiModelProperty(value = "解锁集数")
    private Integer unlockNumber;
    /**
     * 短剧状态（1-上架,0-下架)
     */
    @Excel(name = "短剧状态", width = 15, dicCode = "drama_status")
    @ApiModelProperty(value = "短剧状态")
    @Dict(dicCode = "drama_status")
    private String dramaStatus;
    /**
     * 短剧介绍
     */
    @Excel(name = "短剧介绍", width = 15)
    @ApiModelProperty(value = "短剧介绍")
    private String dramaDescribe;
    /**
     * 排序
     */
    @Excel(name = "排序", width = 15)
    @ApiModelProperty(value = "排序")
    private Integer sort;
    /**
     * 租户ID
     */
    @Excel(name = "租户ID", width = 15)
    @ApiModelProperty(value = "租户ID")
    private Integer tenantId;
    /**
     * 删除状态(0-正常,1-已删除)
     */
    @Excel(name = "删除状态", width = 15, dicCode = "del_flag")
    @ApiModelProperty(value = "删除状态")
    @TableLogic
    private Integer delFlag;
    /**
     * 备注
     */
    @Excel(name = "备注", width = 15)
    @ApiModelProperty(value = "备注")
    private String remarks;
    /**
     * 审核状态(1-通过,0-拒绝)
     */
    @Excel(name = "审核状态", width = 15, dicCode = "auditing_status")
    @ApiModelProperty(value = "审核状态(0-未审核,1-审核中,2-审核通过，3-审核失败，4-中断审核)")
    @Dict(dicCode = "auditing_status")
    private String auditingStatus;
    /**
     * 部门编码
     */
    @Excel(name = "部门编码", width = 25)
    @ApiModelProperty(value = "部门编码")
    private String sysOrgCode;
    /**
     * 转发虚拟次数
     */
    @Excel(name = "转发虚拟次数", width = 15)
    @ApiModelProperty(value = "转发虚拟次数")
    private Integer transmitUnreal;

    /**
     * 提审失败信息
     */
    @Excel(name = "提审失败信息", width = 15)
    @ApiModelProperty(value = "提审失败信息")
    private String errorMsg;

    /**
     * 解锁起始剧集
     */
    @Excel(name = "解锁起始剧集", width = 15)
    @ApiModelProperty(value = "解锁起始剧集")
    private Integer unlockFreeStart;
    /**
     * 解锁结束剧集
     */
    @Excel(name = "解锁结束剧集", width = 15)
    @ApiModelProperty(value = "解锁结束剧集")
    private Integer unlockFreeEnd;
    /**
     * 本地剧目ID
     */
    @Excel(name = "本地剧目ID", width = 15)
    @ApiModelProperty(value = "本地剧目ID")
    private String baseFilmId;
}
