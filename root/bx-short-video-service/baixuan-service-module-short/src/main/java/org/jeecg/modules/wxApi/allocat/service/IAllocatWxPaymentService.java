package org.jeecg.modules.wxApi.allocat.service;

import org.jeecg.modules.wxApi.allocat.entity.AllocatWxPayment;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * @Description: 微信支付配置
 * @Author: jeecg-boot
 * @Date:   2024-04-26
 * @Version: V1.0
 */
public interface IAllocatWxPaymentService extends IService<AllocatWxPayment> {

    void saveOne(AllocatWxPayment allocatStorage);

    AllocatWxPayment infoByDepartId(String departId);

    AllocatWxPayment selectWxPayment(AllocatWxPayment allocatWxPayment);
}
