package org.jeecg.modules.basics.allocat.mapper;

import org.jeecg.modules.basics.allocat.entity.AllocatRecharge;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * @Description: 充值设置
 * @Author: jeecg-boot
 * @Date:   2024-04-26
 * @Version: V1.0
 */
public interface AllocatRechargeMapper extends BaseMapper<AllocatRecharge> {

    AllocatRecharge listAllocatRecharge(AllocatRecharge allocatRecharge);

}
