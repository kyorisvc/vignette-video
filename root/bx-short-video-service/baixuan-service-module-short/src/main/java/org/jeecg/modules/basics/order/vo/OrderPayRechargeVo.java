package org.jeecg.modules.basics.order.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;

import java.util.Date;

@Data
public class OrderPayRechargeVo {

    /**订单编号*/
    private String orderSn;
    /**消费金额*/
    private java.math.BigDecimal payMoney;
    /**剧目ID*/
    private String filmDramaId;
    /**剧集ID*/
    private String dramaSeriesId;
    /**消费类型(1-单集,2-广告解锁,3-VIP会员)*/
    private Integer payType;
    /**支付方式*/
    private String payMethod;
    /**支付状态(1-已支付,2-未支付)*/
    private Integer payStatus;
    /**生成时间*/
    @JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    private Date generateTime;
    /**支付时间*/
    @JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    private Date payTime;
    /**会员ID*/
    private String memberId;
    /**会员名称*/
    private String memberName;
    /**剧目名称*/
    private String dramaName;
    /**集数*/
    private String dramaSeries;
    /**制片方名称*/
    private String producerName;

    @JsonIgnore
    private String sysOrgCode;
}
