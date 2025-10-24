package org.jeecg.modules.basics.publicize.vo;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class DataRecordVo {

    private String sysOrgCode;
    private String memberId;
    private String bindMemberId;
    private BigDecimal amount;//分成金额
    private BigDecimal packageMoney;//充值金额
    private String taskId;
    private Integer publicizeType;

}
