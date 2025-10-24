package org.jeecg.modules.wxApi.film.constant;

/**
 * 1为审核中；2为审核驳回；3为审核通过；4为驳回重填
 */
public enum DramaSeriesStatusAuditinEnum {

    // 审核状态，0-未审核，1为审核中；2为审核驳回；3为审核通过；4为驳回重填
    NOT_START("0"),
    ON_GOING("1"),
    FAILURE("2"),
    SUCCESS("3"),
    ADJUST("4");


    private String value;

    DramaSeriesStatusAuditinEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    // 静态方法，根据值获取enum实例
    public static DramaSeriesStatusAuditinEnum getStatusByValue(String value) {
        for (DramaSeriesStatusAuditinEnum color : DramaSeriesStatusAuditinEnum.values()) {
            if (color.getValue().equals(value)) {
                return color;
            }
        }
        return null; // 或者抛出一个异常，如果值不合法
    }
}
