package org.jeecg.modules.wxApi.vo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class VirtualOrderPayVo {

    public String order_id;
    public String biz_meta;
    public String token;
    public String wx_order_id;
    public String wxpay_order_id;
    public String channel_order_id;
    public Integer update_time;
    public Integer create_time;
    public Integer status;
    public Integer biz_type;
    public Integer order_fee;
    public Integer paid_fee;
    public Integer order_type;
    public Integer paid_time;
    public Integer provide_time;
    public Integer env_type;
    public Integer left_fee;
    public Integer sett_time;
    public Integer sett_state;


}
