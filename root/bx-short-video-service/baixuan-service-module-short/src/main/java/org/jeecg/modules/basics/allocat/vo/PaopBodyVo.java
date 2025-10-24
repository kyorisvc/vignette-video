package org.jeecg.modules.basics.allocat.vo;

import cn.hutool.json.JSONArray;
import lombok.Data;

@Data
public class PaopBodyVo {

    public String openid;//用户的openid
    public Integer env;//-正式环境 1-沙箱环境
    public String user_ip;//用户ip，例如:1.1.1.1
    public Integer amount;//支付的代币数量,退款金额
    public String order_id;//订单号,本次退款单的单号
    public JSONArray payitem = new JSONArray();//物品信息。记录到账户流水中。如:[{"productid":"物品id", "unit_price": 单价, "quantity": 数量}]
    public String remark;//备注
    public Integer device_type;//平台类型1-安卓 2-苹果
    public String pay_order_id;//代币支付(调用currency_pay接口时)时传的order_id

}
