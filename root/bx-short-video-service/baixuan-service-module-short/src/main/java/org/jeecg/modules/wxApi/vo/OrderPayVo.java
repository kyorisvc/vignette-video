package org.jeecg.modules.wxApi.vo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 订单调取微信支付返回数据
 */
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
@ApiModel(value = "OrderPayVo", description = "订单支付返回数据")
public class OrderPayVo {

    /**
     * appid
     */
    @ApiModelProperty(value = "appid")
    private String appId;

    /**
     * 时间戳
     */
    @ApiModelProperty(value = "时间戳")
    private String timeStamp;

    /**
     * nonceStr
     */
    @ApiModelProperty(value = "nonceStr")
    private String nonceStr;

    /**
     * package
     */
    @ApiModelProperty(value = "package")
    @JsonProperty("package")
    private String packages;

    /**
     * 签名类型
     */
    @ApiModelProperty(value = "签名类型")
    private String signType;

    /**
     * 签名
     */
    @ApiModelProperty(value = "签名")
    private String paySign;


    /**
     * h5支付链接
     */
    @ApiModelProperty(value = "h5支付链接")
    private String mwebUrl;

    /**
     * 商户号
     */
    @ApiModelProperty(value = "商户号")
    private String partnerId;


    private String codeUrl;
    private String description;
    private String provider;
    private String order_no;
    private String total_fee;
    private String out_trade_no;

}
