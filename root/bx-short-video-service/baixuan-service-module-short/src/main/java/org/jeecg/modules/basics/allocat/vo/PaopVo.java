package org.jeecg.modules.basics.allocat.vo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class PaopVo {

    public String id;
    public String name;
    public Integer price;
    public String remark;
    public Integer upload_status;
    public Integer publish_status;
    public String item_url;
    public String errmsg;

}
