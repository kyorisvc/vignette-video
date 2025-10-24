package org.jeecg.modules.basics.common.constant;

public class RedisKeyConstant {

    public static final String ACCESS_TOKEN = "accesstoken:";
    /**
     * 抖音token键
     */
    public static final String DY_TOKEN = "dytoken:";
    /**
     * 抖音媒资
     */
    public static final String DY_MEIZI = "dymeizi";
    /**
     * 媒资上传任务ID
     */
    public static final String UPLOAD_TASK_ID = "meizi:taskid";
    /**
     * 剧目审核键
     */
    public static final String AUDIT_TASK_ID = "meizi:audit";
    /**
     * 替换审核键
     */
    public static final String AUDIT_REPLACE_DRAMA_SET = "meizi:replace:drama";
    public static final String AUDIT_REPLACE_DRAMA_SERIES = "meizi:replace:series";

    public static final String APPID_SECRET = "appid:appsecret:";

    public static final String APPID_SECRET_KEY = "appid:appsecret:appkey";//微信虚拟支付

    public static final String CALC_PAY_SIG = "calcpaysig:";//微信虚拟支付签名

    public static final String CALC_SIGNATURE = "calcsignature:";//微信虚拟支付签名

    public static final String PROPERTY_UPLOAD_STATUS_TENANT_ID = "property:tenantId";//当前上传的tenantId
    public static final String PROPERTY_UPLOAD_STATUS_ID_SET = "property:status:";//指定tenantId中的上传任务

    public static final String PROPERTY_PUBLISH_STATUS_TENANT_ID = "property:pub:tenantId";//当前发布的tenantId
    public static final String PROPERTY_PUBLISH_STATUS_ID_SET = "property:pub:status:";//指定tenantId中的发布任务
}
