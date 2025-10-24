package org.jeecg.modules.basics.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class PublicizeDataRecordVo {


    @ApiModelProperty(value = "会员ID")
    private String memberId;
    @ApiModelProperty(value = "所属部门")
    private String sysOrgCode;

}
