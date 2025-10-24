package org.jeecg.modules.basics.allocat.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.jeecg.modules.basics.allocat.entity.AllocatRechargePackage;

import java.util.List;

/**
 * @Description: 充值套餐表
 * @Author: jeecg-boot
 * @Date: 2024-04-27
 * @Version: V1.0
 */
public interface AllocatRechargePackageMapper extends BaseMapper<AllocatRechargePackage> {

    List<AllocatRechargePackage> listAllocatRechargePackage(AllocatRechargePackage allocatRechargePackage);

    void deleteAllocatRechargePackageById(String id);

    void deleteAllocatRechargePackageByIds(List<String> idsList);

}
