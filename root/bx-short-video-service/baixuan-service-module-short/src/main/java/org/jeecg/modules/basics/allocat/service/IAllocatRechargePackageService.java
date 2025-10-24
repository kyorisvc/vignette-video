package org.jeecg.modules.basics.allocat.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.jeecg.modules.basics.allocat.entity.AllocatRechargePackage;

import java.math.BigDecimal;
import java.util.List;

/**
 * @Description: 充值套餐表
 * @Author: jeecg-boot
 * @Date: 2024-04-27
 * @Version: V1.0
 */
public interface IAllocatRechargePackageService extends IService<AllocatRechargePackage> {

    List<AllocatRechargePackage> listAllocatRechargePackage(AllocatRechargePackage allocatRechargePackage);

    void deleteAllocatRechargePackageById(String id);

    void deleteAllocatRechargePackageByIds(List<String> asList);

    /**
     * @param packageMoney - 套餐金额
     * @param giftCoins    - 赠送币
     * @Title:用户充值比例换算
     * @author: c_huan
     * @date: 2024/5/18 0018 16:16
     * @Version: 1.0
     * @apiNote: 实际到账 = 充值金额 * 换算比例 + 赠送币
     * @return
     */
    BigDecimal rechargeScaling(BigDecimal packageMoney, BigDecimal giftCoins);
}
