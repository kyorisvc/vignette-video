package org.jeecg.modules.basics.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class PublicizeRecordVo {

    @ApiModelProperty(value = "任务id")
    private String taskId;
    @ApiModelProperty(value = "上级会员ID")
    private String bindMemberId;
    @ApiModelProperty(value = "会员ID")
    private String memberId;
    @ApiModelProperty(value = "所属部门")
    private String sysOrgCode;
}
