package org.jeecg.modules.wxApi.allocat.mapper;

import org.jeecg.modules.wxApi.allocat.entity.AllocatProgram;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * @Description: 微信小程序配置
 * @Author: jeecg-boot
 * @Date:   2024-04-26
 * @Version: V1.0
 */
public interface AllocatProgramMapper extends BaseMapper<AllocatProgram> {

    AllocatProgram selectAllocatProgram(AllocatProgram allocatProgram);
}
