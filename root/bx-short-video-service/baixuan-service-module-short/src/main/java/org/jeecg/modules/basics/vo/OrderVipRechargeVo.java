package org.jeecg.modules.basics.vo;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class OrderVipRechargeVo {

    private String memberId;
    private String orderSn;
    private String payMethod;
    private Date payTime;
    private String sysOrgCode;
    private BigDecimal unrealMoney;

}
