package org.jeecg.modules.wxApi.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

@Data
public class ViewHistoryVo {

    private String historyId;//观看历史id
    private String collectId;//收藏id
    private String memberId;//会员ID
    private String dramaId;//剧目id
    private String dramaName;//剧目名称
    private String dramaPoster;//剧目海报
    private String seriesId;//剧集id
    private Integer dramaSeries;//剧集集数
    /**播放次数总*/
    private String totalPlay;


}
