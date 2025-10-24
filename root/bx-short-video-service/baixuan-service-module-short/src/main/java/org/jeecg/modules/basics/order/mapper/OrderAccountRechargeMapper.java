package org.jeecg.modules.basics.order.mapper;

import java.util.List;

import org.jeecg.modules.basics.order.entity.OrderAccountRecharge;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * @Description: 账户充值
 * @Author: jeecg-boot
 * @Date:   2024-05-09
 * @Version: V1.0
 */
public interface OrderAccountRechargeMapper extends BaseMapper<OrderAccountRecharge> {

    List<OrderAccountRecharge> queryList(OrderAccountRecharge orderAccountRecharge);

    List<OrderAccountRecharge> orderAccountRechargeList(String memberId);
}
