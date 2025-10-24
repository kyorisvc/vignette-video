package org.jeecg.modules.basics.allocat.service.impl;

import org.jeecg.modules.basics.allocat.entity.AllocatFunction;
import org.jeecg.modules.basics.allocat.mapper.AllocatFunctionMapper;
import org.jeecg.modules.basics.allocat.service.IAllocatFunctionService;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import javax.annotation.Resource;
import java.util.List;

/**
 * @Description: 功能管理表
 * @Author: jeecg-boot
 * @Date:   2024-04-27
 * @Version: V1.0
 */
@Service
public class AllocatFunctionServiceImpl extends ServiceImpl<AllocatFunctionMapper, AllocatFunction> implements IAllocatFunctionService {

    @Resource
    private AllocatFunctionMapper allocatFunctionMapper;

    @Override
    public List<AllocatFunction> listAllocatFunction(AllocatFunction allocatFunction) {
        return allocatFunctionMapper.listAllocatFunction(allocatFunction);
    }

    @Override
    public void deleteAllocatFunctionById(String id) {

    }

    @Override
    public void deleteAllocatFunctionByIds(List<String> asList) {

    }
}
