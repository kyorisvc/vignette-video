package org.jeecg.modules.basics.member.enums;

public enum FilmDramaMemberStatusEnum {

    START("1"), STOP("0");

    private final String value;

    FilmDramaMemberStatusEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return this.value;
    }

    public static FilmDramaMemberStatusEnum getStatusByValue(String value) {
        for (FilmDramaMemberStatusEnum color : FilmDramaMemberStatusEnum.values()) {
            if (color.getValue().equals(value)) {
                return color;
            }
        }
        return null; // 或者抛出一个异常，如果你确定这个值总是有效的
    }
}
