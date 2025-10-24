package org.jeecg.modules.basics.order.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import org.jeecg.common.api.vo.Result;
import org.jeecg.modules.basics.order.entity.OrderPayRecharge;
import org.jeecg.modules.basics.order.vo.DramaSeriesVo;
import org.jeecg.modules.basics.order.vo.OrderPayRechargeVo;

import java.util.List;

/**
 * @Description: 消费订单
 * @Author: jeecg-boot
 * @Date:   2024-05-09
 * @Version: V1.0
 */
public interface IOrderPayRechargeService extends IService<OrderPayRecharge> {

    List<OrderPayRecharge> queryList(OrderPayRecharge orderPayRecharge);

    Page<OrderPayRechargeVo> queryListVo(OrderPayRechargeVo vo,Integer pageNo,Integer pageSize);

    List<OrderPayRecharge> orderPayRechargeList(String memberId);

    Result<?> getBuyDramaSeries(String memberId, String dramaId,
                                String sysOrgCode, String seriesSeries,
                                Integer tenantId, Boolean unlockState,
                                DramaSeriesVo filmDramaSeries, String msg,
                                boolean unlockUpperLimit);

    Integer getUnlockUpperLimit(String sysOrgCode, String memberId);
}
