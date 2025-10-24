package org.jeecg.modules.basics.allocat.service;

import org.jeecg.modules.basics.allocat.entity.AllocatVirtualPayment;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * @Description: 虚拟支付配置
 * @Author: jeecg-boot
 * @Date:   2024-04-26
 * @Version: V1.0
 */
public interface IAllocatVirtualPaymentService extends IService<AllocatVirtualPayment> {

    void saveOne(AllocatVirtualPayment allocatStorage);

    AllocatVirtualPayment infoByDepartId(String departId);
}
