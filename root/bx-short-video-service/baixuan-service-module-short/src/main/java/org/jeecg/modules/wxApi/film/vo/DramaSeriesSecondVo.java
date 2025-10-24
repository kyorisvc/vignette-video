package org.jeecg.modules.wxApi.film.vo;

import lombok.Data;

@Data
public class DramaSeriesSecondVo {

    /**播放次数总*/
    private Integer playTotal;
    /**点赞次数总*/
    private Integer likeTotal;
    /**收藏次数总*/
    private Integer collectTotal;
    /**转发次数总*/
    private Integer transmitTotal;
    /**播放次数*/
    private Integer playSecondSum;
    /**点赞次数*/
    private Integer likeSecondSum;
    /**收藏次数*/
    private Integer collectSecondSum;
    /**转发次数*/
    private Integer transmitSecondSum;
    /**播放虚拟次数*/
    private Integer playUnrealSum;
    /**点赞虚拟次数*/
    private Integer likeUnrealSum;
    /**收藏虚拟次数*/
    private Integer collectUnrealSum;
    private String operateType;

}
