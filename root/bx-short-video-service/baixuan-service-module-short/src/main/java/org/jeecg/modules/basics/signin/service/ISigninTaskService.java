package org.jeecg.modules.basics.signin.service;

import org.jeecg.modules.basics.signin.entity.SigninTask;
import com.baomidou.mybatisplus.extension.service.IService;
import org.jeecg.modules.basics.vo.SigninVo;

import java.util.List;

/**
 * @Description: 任务设置
 * @Author: jeecg-boot
 * @Date:   2024-08-16
 * @Version: V1.0
 */
public interface ISigninTaskService extends IService<SigninTask> {

    List<SigninTask> signinTask(SigninVo signinVo);
}
