package org.jeecg.modules.wxApi.allocat.mapper;

import org.jeecg.modules.wxApi.allocat.entity.AllocatWxPayment;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * @Description: 微信支付配置
 * @Author: jeecg-boot
 * @Date:   2024-04-26
 * @Version: V1.0
 */
public interface AllocatWxPaymentMapper extends BaseMapper<AllocatWxPayment> {

    AllocatWxPayment selectWxPayment(AllocatWxPayment allocatWxPayment);
}
