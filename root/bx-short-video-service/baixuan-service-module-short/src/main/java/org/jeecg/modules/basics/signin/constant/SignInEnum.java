package org.jeecg.modules.basics.signin.constant;

public enum SignInEnum {

    SIGN_IN_TASK_KEY_QD("qd", "每日签到奖励"), SIGN_IN_TASK_KEY_AD("ad", "看广告"),
    SIGN_IN_TASK_KEY_LIKE("like", "点赞"), SIGN_IN_TASK_KEY_BW("bw", "追剧"),
    SIGN_IN_TASK_KEY_FW("fw", "转发好友"), SIGN_IN_TASK_KEY_STM("stm", "转发朋友圈");

    private final String key;
    private final String value;

    SignInEnum(String key, String value) {
        this.key = key;
        this.value = value;
    }

    public String getKey() {
        return key;
    }

    public String getValue() {
        return value;
    }

    public static String getValueByKey(String key) {
        String value = null;
        for (SignInEnum color : SignInEnum.values()) {
            if (color.getKey().equals(key)) {
                value = color.value;
            }
        }
        return value; // 或者抛出一个异常，如果值不合法
    }

}
