package org.jeecg.modules.basics.publicize.mapper;

import java.util.List;

import org.jeecg.modules.basics.publicize.entity.PublicizeTask;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * @Description: 推广任务
 * @Author: jeecg-boot
 * @Date:   2024-07-15
 * @Version: V1.0
 */
public interface PublicizeTaskMapper extends BaseMapper<PublicizeTask> {

    List<PublicizeTask> publicizeTaskList(PublicizeTask publicizeTask);

    PublicizeTask publicizeTaskById(String id);

}
