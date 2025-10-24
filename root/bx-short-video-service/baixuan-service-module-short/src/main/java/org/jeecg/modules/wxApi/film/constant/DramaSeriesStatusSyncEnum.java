package org.jeecg.modules.wxApi.film.constant;

/**
 * 视频同步状态
 */
public enum DramaSeriesStatusSyncEnum {

    // "同步状态，0-未同步，1-同步中，2-已同步，3-同步失败，4-同步异常"
    NOT_START("0"),
    ON_GOING("1"),
    SUCCESS("2"),
    FAILURE("3"),
    EXCEPTION("4");


    private String value;

    DramaSeriesStatusSyncEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    // 静态方法，根据值获取enum实例
    public static DramaSeriesStatusSyncEnum getStatusByValue(String value) {
        for (DramaSeriesStatusSyncEnum color : DramaSeriesStatusSyncEnum.values()) {
            if (color.getValue().equals(value)) {
                return color;
            }
        }
        return null; // 或者抛出一个异常，如果值不合法
    }
}
