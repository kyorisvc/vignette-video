package org.jeecg.modules.basics.allocat.service;

import org.jeecg.modules.basics.allocat.entity.AllocatFunction;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * @Description: 功能管理表
 * @Author: jeecg-boot
 * @Date:   2024-04-27
 * @Version: V1.0
 */
public interface IAllocatFunctionService extends IService<AllocatFunction> {

    List<AllocatFunction> listAllocatFunction(AllocatFunction allocatFunction);

    void deleteAllocatFunctionById(String id);

    void deleteAllocatFunctionByIds(List<String> asList);

}
