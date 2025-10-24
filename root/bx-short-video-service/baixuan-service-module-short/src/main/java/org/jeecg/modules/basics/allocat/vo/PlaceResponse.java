package org.jeecg.modules.basics.allocat.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;

/**
 * 微信支付下单响应
 */
@Data
public class PlaceResponse {

    private MiniPayRequest miniPayRequest;

    private String connectSys;

    private String delegatedFlag;

    private String merName;

    private String mid;

    private String settleRefId;

    private String tid;

    private String totalAmount;

    private String targetMid;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date responseTimestamp;

    private String errCode;

    private String errMsg;

    private String targetStatus;

    private String seqId;

    private String merOrderId;

    private String status;

    private String targetSys;

}
