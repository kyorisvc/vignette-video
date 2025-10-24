package org.jeecg.modules.basics.order.mapper;

import java.util.List;

import org.jeecg.modules.basics.order.entity.OrderVipRecharge;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * @Description: VIP充值
 * @Author: jeecg-boot
 * @Date:   2024-05-09
 * @Version: V1.0
 */
public interface OrderVipRechargeMapper extends BaseMapper<OrderVipRecharge> {

    List<OrderVipRecharge> queryList(OrderVipRecharge orderVipRecharge);

    List<OrderVipRecharge> orderVipRechargeList(String memberId);
}
