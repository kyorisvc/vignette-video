package org.jeecg.modules.basics.allocat.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.jeecg.common.exception.JeecgBootException;
import org.jeecg.modules.basics.allocat.entity.AllocatRecharge;
import org.jeecg.modules.basics.allocat.entity.AllocatRechargePackage;
import org.jeecg.modules.basics.allocat.mapper.AllocatRechargePackageMapper;
import org.jeecg.modules.basics.allocat.service.IAllocatRechargePackageService;
import org.jeecg.modules.basics.allocat.service.IAllocatRechargeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * @Description: 充值套餐表
 * @Author: jeecg-boot
 * @Date: 2024-04-27
 * @Version: V1.0
 */
@Service
public class AllocatRechargePackageServiceImpl extends ServiceImpl<AllocatRechargePackageMapper, AllocatRechargePackage> implements IAllocatRechargePackageService {

    @Autowired
    private AllocatRechargePackageMapper allocatRechargePackageMapper;
    @Resource
    private IAllocatRechargeService allocatRechargeService;

    @Override
    public List<AllocatRechargePackage> listAllocatRechargePackage(AllocatRechargePackage allocatRechargePackage) {
        return allocatRechargePackageMapper.listAllocatRechargePackage(allocatRechargePackage);
    }

    @Override
    public void deleteAllocatRechargePackageById(String id) {
        allocatRechargePackageMapper.deleteAllocatRechargePackageById(id);
    }

    @Override
    public void deleteAllocatRechargePackageByIds(List<String> asList) {
        allocatRechargePackageMapper.deleteAllocatRechargePackageByIds(asList);
    }

    @Override
    public BigDecimal rechargeScaling(BigDecimal packageMoney, BigDecimal giftCoins) {
        Optional.ofNullable(packageMoney).orElseThrow(() -> new JeecgBootException("充值金额不能为空"));
        AllocatRecharge rechargeConfig = Optional.ofNullable(allocatRechargeService.getUserAllocatRechargeConfig())
                .orElseThrow(() -> new JeecgBootException("用户充值配置未找到，请先配置"));
        Integer proportSetUp = rechargeConfig.getProportSetUp();
        // 实际到账 = 用户实际充值金额 * 充值换算比例 + 赠送币
        return packageMoney.multiply(BigDecimal.valueOf(proportSetUp)).add(giftCoins);
    }
}
