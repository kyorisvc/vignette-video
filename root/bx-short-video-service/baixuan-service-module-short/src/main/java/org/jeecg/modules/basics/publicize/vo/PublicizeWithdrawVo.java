package org.jeecg.modules.basics.publicize.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.jeecgframework.poi.excel.annotation.Excel;

import java.math.BigDecimal;

@Data
public class PublicizeWithdrawVo {

    @ApiModelProperty(value = "提现金额")
    private BigDecimal withdrawAmount;
    @ApiModelProperty(value = "会员ID")
    private String memberId;
    @ApiModelProperty(value = "所属部门")
    private String sysOrgCode;
}
