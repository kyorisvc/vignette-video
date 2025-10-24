package org.jeecg.modules.wxApi.film.vo;

import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class FilmDramSubmitVo {

    private String id;

    private String dramaName;
    /**
     * 剧目id，由微信生成，不可自信编辑
     */
    private String dramaId;
    /**
     * 制作方名称
     */
    private String producerName;
    /**
     * 推荐语
     */
    private String recommendationLanguage;
    /**
     * 制作方id
     */
    private String producerId;
    /**
     * 总集数
     */
    private Integer totalEpisodes;
    /**
     * 资质类型 1-剧目备案号，2-网络剧片发行许可
     */
    private String qualificationsCategory;
    /**
     * 备案号
     */
    private String recordNumber;
    /**
     * 发行许可
     */
    private String issuanceLicense;
    /**
     * 发行许可图片
     */
    private String issuanceLicensePhoto;
    /**
     * 成本配置文件
     */
    private String costCommitmentLetter;
    /**
     * 剧目制作成本（单位：万元）
     */
    private String costOfProduction;
    /**
     * 剧目海报
     */
    private String dramaPoster;

    /**
     * 推广海报
     */
    private String promotionPoster;
    /**
     * 授权材料
     */
    private String licenseMaterial;
    /**
     * 短剧模式(1-免费模式,2-付费模式)
     */
    private String dramaMode;
    /**
     * 所属频道(1-男生,2-女生)
     */
    private String dramaChannel;
    /**
     * 短剧标志(1-推荐,2-精选)
     */
    private String dramaSign;
    /**
     * 地区分类
     */
    private String regionClassify;
    /**
     * 短剧分类 储存选择短剧分类的id
     */
    private String dramaClassify;
    /**
     * 所属年份
     */
    private String dramaYear;
    /**
     * 上线时间
     */
    private Date onlineTime;
    /**
     * 免费起始剧集
     */
    private Integer dramaFreeStart;
    /**
     * 免费结束剧集
     */
    private Integer dramaFreeEnd;
    /**
     * 解锁模式(1-广告解锁,2-付费解锁)
     */
    private String unlockMode;
    /**
     * 解锁集数
     */
    private Integer unlockNumber;
    /**
     * 短剧状态（1-上架,0-下架)
     */
    private String dramaStatus;
    /**
     * 短剧介绍
     */
    private Object dramaDescribe;
    /**
     * 排序
     */
    private Integer sort;
    /**
     * 租户ID
     */
    private Integer tenantId;
    /**
     * 删除状态(0-正常,1-已删除)
     */
    private Integer delFlag;
    /**
     * 备注
     */
    private String remarks;
    /**
     * 审核状态(1-通过,0-拒绝)
     */
    private String auditingStatus;
    /**
     * 部门编码
     */
    private String sysOrgCode;
    /**
     * 转发虚拟次数
     */
    private Integer transmitUnreal;
    /**
     * 演员信息
     */
    private List<FilmActorVo> actorInfo;

    /**
     * 授权时间类型 1- 指定范围，2-长期
     */
    private String dramaAuthType;
    /**
     * 授权开始时间
     */
    private String dramaAuthTimeStart;
    /**
     * 授权结束时间
     */
    private String dramaAuthTimeEnd;
}
