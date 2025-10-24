package org.jeecg.modules.basics.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class WxDramaSeriesSecondVo {

    private String seriesId;//剧集ID
    private Integer secondType;//操作分类 1播放、2点赞、3收藏、4转发
    private Integer calculateType;//计算分类 1加、2减
    private String memberId;//会员ID

    private String dramaId;//剧目ID

    private String dramaSeries;//剧集集数

    @ApiModelProperty(value = "租户ID")
    private Integer tenantId;
    /**
     * 部门编码
     */
    @ApiModelProperty(value = "部门编码")
    private java.lang.String sysOrgCode;

    @ApiModelProperty(value = "剧集集数")
    private String seriesSeries;//剧集集数

    @ApiModelProperty(value = "解锁状态")
    private Boolean unlockState;//解锁状态

}
