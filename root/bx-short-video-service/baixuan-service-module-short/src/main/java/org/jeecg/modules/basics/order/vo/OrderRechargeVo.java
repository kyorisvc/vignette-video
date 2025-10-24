package org.jeecg.modules.basics.order.vo;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class OrderRechargeVo {

    private String memberId;//会员id
    /**套餐模式(1-天,2-周,3-月,4-年)*/
    private String packageType;
    /**套餐时长*/
    private Integer packageDuration;
    /**计算类型 VIP */
    private String editType;
    /*充值金额*/
    private BigDecimal unrealMoney;
    /**购买数量*/
    private BigDecimal purchaseQuantity;
    /**赠送数量*/
    private BigDecimal giftQuantity;

}
