package org.jeecg.modules.basics.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.jeecgframework.poi.excel.annotation.Excel;

@Data
public class PublicizeDataVo {

    @ApiModelProperty(value = "任务id")
    private String taskId;

    @ApiModelProperty(value = "会员ID")
    private String memberId;
    @ApiModelProperty(value = "会员昵称")
    private String memberName;

    @ApiModelProperty(value = "真实姓名")
    private String realName;

    @ApiModelProperty(value = "联系电话")
    private String phone;

    @ApiModelProperty(value = "收款码")
    private String paymentCode;

    @ApiModelProperty(value = "所属部门")
    private String sysOrgCode;
    @ApiModelProperty(value = "租户ID")
    private Integer tenantId;

}
