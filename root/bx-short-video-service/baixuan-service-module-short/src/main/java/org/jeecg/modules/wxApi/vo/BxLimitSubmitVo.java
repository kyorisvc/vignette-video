package org.jeecg.modules.wxApi.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
public class BxLimitSubmitVo {

    @ApiModelProperty(value = "会员id")
    private String memberId;//会员id
    @ApiModelProperty(value = "租户ID")
    private Integer tenantId;
    @ApiModelProperty(value = "部门编码")
    private java.lang.String sysOrgCode;
    @ApiModelProperty(value = "剧目id")
    private String dramaId;//剧目id
    @ApiModelProperty(value = "剧集集数")
    private String seriesSeries;//剧集集数
    @ApiModelProperty(value = "解锁状态")
    private Boolean unlockState;//解锁状态
    @ApiModelProperty(value = "剧集集数")
    private String dramaSeries;//剧集集数

}
