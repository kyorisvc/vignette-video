package org.jeecg.modules.basics.allocat.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.jeecg.modules.basics.allocat.entity.AllocatFunction;

import java.util.List;

/**
 * @Description: 功能管理表
 * @Author: jeecg-boot
 * @Date:   2024-04-27
 * @Version: V1.0
 */
public interface AllocatFunctionMapper extends BaseMapper<AllocatFunction> {

    List<AllocatFunction> listAllocatFunction(AllocatFunction allocatFunction);

    void deleteAllocatFunctionById(String id);

    void deleteAllocatFunctionByIds(List<String> idsList);

}
