package org.jeecg.modules.basics.signin.mapper;

import java.util.List;

import org.jeecg.modules.basics.signin.entity.SigninTask;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.jeecg.modules.basics.vo.SigninVo;

/**
 * @Description: 任务设置
 * @Author: jeecg-boot
 * @Date:   2024-08-16
 * @Version: V1.0
 */
public interface SigninTaskMapper extends BaseMapper<SigninTask> {

    List<SigninTask> selectTaskList(SigninVo signinVo);
}
