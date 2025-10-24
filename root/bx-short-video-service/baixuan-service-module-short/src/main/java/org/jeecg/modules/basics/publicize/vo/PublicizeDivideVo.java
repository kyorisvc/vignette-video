package org.jeecg.modules.basics.publicize.vo;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class PublicizeDivideVo {

    private BigDecimal withdrawalAmount;
    private BigDecimal settlementAmount;

}
