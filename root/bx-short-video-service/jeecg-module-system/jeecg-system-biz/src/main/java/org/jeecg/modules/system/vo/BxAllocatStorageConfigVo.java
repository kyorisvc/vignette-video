package org.jeecg.modules.system.vo;

import lombok.Data;

@Data
public class BxAllocatStorageConfigVo {

    /**
     * 存储类型
     */
    private String storageType;
    /**
     * CDN地址
     */
    private String cdnUrl;
    /**
     * AccessKeyID
     */
    private String accessKeyId;
    /**
     * AccessKeySecret
     */
    private String accessKeySecret;
    /**
     * BucketName
     */
    private String bucketName;
    /**
     * Endpoin
     */
    private String endpoint;
    /**
     * 最大可传
     */
    private String passMax;
    /**
     * 存储状态(1-启用,0-禁用)
     */
    private String storageStatus;
    /**
     * 同步删除(1-启用,0-禁用)
     */
    private String togetherDel;
    /**
     * API接口使用云存储(1-启用,0-禁用)
     */
    private String applyState;
    /**
     * 免登录上传类型(1-API,2-前台,3-后台)
     */
    private String passType;
    /**
     * 删除状态(0-正常,1-已删除)
     */
    private Integer delFlag;
    /**
     * 租户ID
     */
    private Integer tenantId;
    /**
     * 部门编码
     */
    private java.lang.String sysOrgCode;

    private String departId;
}
