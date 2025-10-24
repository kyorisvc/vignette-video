package org.jeecg.modules.basics.publicize.service;

import org.jeecg.modules.basics.publicize.entity.PublicizeTask;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * @Description: 推广任务
 * @Author: jeecg-boot
 * @Date:   2024-07-15
 * @Version: V1.0
 */
public interface IPublicizeTaskService extends IService<PublicizeTask> {

    List<PublicizeTask> publicizeTaskList(PublicizeTask publicizeTask);

    PublicizeTask publicizeTaskById(String id);

}
