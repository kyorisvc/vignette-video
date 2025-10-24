package org.jeecg.modules.basics.common.constant;

public interface DramaStatusConstant {

    /**
     * 1-上架
     */
    String DRAMA_STATUS_1 = "1";

    /**
     * 0-下架
     */
    String DRAMA_STATUS_0 = "0";

    /**
     * 2-剧集特殊状态，待处理，用于替换剧集前的操作
     */
    String DRAMA_STATUS_2 = "2";
    /**
     * 3-剧集特殊状态，被替换，用于替换剧集后的操作
     */
    String DRAMA_STATUS_3 = "3";

    /**
     * 正常状态
     */
    String STATUS_NORMAL = "1";

    /**
     * 禁用状态
     */
    String STATUS_DISABLE = "0";

    /**
     * 短剧审核状态(0-未审核,1-审核中,2-审核通过，3-审核失败，4-中断审核)
     */
    String AUDITING_STATUS_0 = "0";
    String AUDITING_STATUS_1 = "1";
    String AUDITING_STATUS_2 = "2";
    String AUDITING_STATUS_3 = "3";
    String AUDITING_STATUS_4 = "4";
    String AUDITING_STATUS_5 = "5";

    /**
     * 设置播放量小于1万时显示具体的播放数量，大于等于1万时单位万
     */
    Integer PLAYBACK_VOLUME = 10000;

    //解锁模式(1-广告解锁,2-付费解锁)

    String UNLOCK_MODE_GG = "1";
    String UNLOCK_MODE_FF = "2";

}
