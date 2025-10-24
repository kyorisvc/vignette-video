package org.jeecg.modules.basics.order.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.jeecg.modules.basics.allocat.entity.AllocatRechargePackage;
import org.jeecg.modules.basics.order.entity.OrderAccountRecharge;

import java.math.BigDecimal;
import java.util.List;

/**
 * @Description: 账户充值
 * @Author: jeecg-boot
 * @Date:   2024-05-09
 * @Version: V1.0
 */
public interface IOrderAccountRechargeService extends IService<OrderAccountRecharge> {

    List<OrderAccountRecharge> queryList(OrderAccountRecharge orderAccountRecharge);

    void editOrderAccountRecharge(String orderSn);

    List<OrderAccountRecharge> orderAccountRechargeList(String memberId);

    void insertOrderAccountRecharge(AllocatRechargePackage allocatRechargePackage,
                                    String code, BigDecimal packageMoney,
                                    String memberId, String memberName,
                                    String payMethod);
}
