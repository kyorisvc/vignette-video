package org.jeecg.modules.wxApi.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class VirtualPaymentVo {

    @ApiModelProperty(value = "buyQuantity")
    public Integer buyQuantity;
    @ApiModelProperty(value = "productId")
    public String productId;
    @ApiModelProperty(value = "goodsPrice")
    public BigDecimal goodsPrice;
    @ApiModelProperty(value = "code")
    private String code;
    @ApiModelProperty(value = "会员id")
    private String memberId;//会员id
    @ApiModelProperty(value = "租户ID")
    private Integer tenantId;
    @ApiModelProperty(value = "部门编码")
    private String sysOrgCode;

    private String openId;

    private String sessionKey;

    private String memberName;

    private String outTradeNo;

    private String attach;

    private String appKey;

    public String offerId;

    public Integer env;
}
