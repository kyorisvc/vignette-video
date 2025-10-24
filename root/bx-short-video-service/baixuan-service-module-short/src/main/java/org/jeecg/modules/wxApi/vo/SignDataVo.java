package org.jeecg.modules.wxApi.vo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.math.BigDecimal;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class SignDataVo {

    public String offerId;
    public Integer buyQuantity;
    public Integer env;
    public BigDecimal goodsPrice;
    public String currencyType;
    public String productId;
    public String outTradeNo;
    public String attach;

}
