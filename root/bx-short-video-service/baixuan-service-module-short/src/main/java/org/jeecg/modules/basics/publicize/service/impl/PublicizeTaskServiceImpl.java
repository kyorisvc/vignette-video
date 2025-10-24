package org.jeecg.modules.basics.publicize.service.impl;

import org.jeecg.modules.basics.publicize.entity.PublicizeTask;
import org.jeecg.modules.basics.publicize.mapper.PublicizeTaskMapper;
import org.jeecg.modules.basics.publicize.service.IPublicizeTaskService;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import javax.annotation.Resource;
import java.util.List;

/**
 * @Description: 推广任务
 * @Author: jeecg-boot
 * @Date:   2024-07-15
 * @Version: V1.0
 */
@Service
public class PublicizeTaskServiceImpl extends ServiceImpl<PublicizeTaskMapper, PublicizeTask> implements IPublicizeTaskService {

    @Resource
    private PublicizeTaskMapper mapper;

    @Override
    public List<PublicizeTask> publicizeTaskList(PublicizeTask publicizeTask) {
        return mapper.publicizeTaskList(publicizeTask);
    }

    @Override
    public PublicizeTask publicizeTaskById(String id) {
        return mapper.publicizeTaskById(id);
    }
}
