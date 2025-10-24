package org.jeecg.modules.basics.order.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.jeecg.modules.basics.order.entity.OrderPayRecharge;
import org.jeecg.modules.basics.order.vo.OrderPayRechargeVo;

import java.util.List;

/**
 * @Description: 消费订单
 * @Author: jeecg-boot
 * @Date:   2024-05-09
 * @Version: V1.0
 */
public interface OrderPayRechargeMapper extends BaseMapper<OrderPayRecharge> {

    List<OrderPayRecharge> queryList(OrderPayRecharge orderPayRecharge);

    List<OrderPayRecharge> orderPayRechargeList(String memberId);

    Page<OrderPayRechargeVo> queryRecord4Admin(OrderPayRechargeVo vo, IPage<OrderPayRechargeVo> page);

    Integer getUnlockUpperLimit(OrderPayRecharge orderPayRecharge);
}
