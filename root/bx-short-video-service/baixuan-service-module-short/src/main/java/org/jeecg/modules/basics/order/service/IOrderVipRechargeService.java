package org.jeecg.modules.basics.order.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.jeecg.modules.basics.allocat.entity.AllocatVipPackage;
import org.jeecg.modules.basics.order.entity.OrderVipRecharge;

import java.math.BigDecimal;
import java.util.List;

/**
 * @Description: VIP充值
 * @Author: jeecg-boot
 * @Date:   2024-05-09
 * @Version: V1.0
 */
public interface IOrderVipRechargeService extends IService<OrderVipRecharge> {

    List<OrderVipRecharge> queryList(OrderVipRecharge orderVipRecharge);

    List<OrderVipRecharge> orderVipRechargeList(String memberId);

    void insertOrderVipRecharge(AllocatVipPackage allocatVipPackage,
                                String code, BigDecimal packageMoney,
                                String memberId, String memberName,
                                String payMethod);

    void editOrderVipRecharge(String orderSn);
}
