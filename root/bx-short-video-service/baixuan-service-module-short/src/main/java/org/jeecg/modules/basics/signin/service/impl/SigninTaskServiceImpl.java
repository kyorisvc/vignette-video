package org.jeecg.modules.basics.signin.service.impl;

import org.jeecg.modules.basics.signin.mapper.SigninTaskMapper;
import org.jeecg.modules.basics.signin.entity.SigninTask;
import org.jeecg.modules.basics.signin.service.ISigninTaskService;
import org.jeecg.modules.basics.vo.SigninVo;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import javax.annotation.Resource;
import java.util.List;

/**
 * @Description: 任务设置
 * @Author: jeecg-boot
 * @Date:   2024-08-16
 * @Version: V1.0
 */
@Service
public class SigninTaskServiceImpl extends ServiceImpl<SigninTaskMapper, SigninTask> implements ISigninTaskService {

    @Resource
    private SigninTaskMapper mapper;


    @Override
    public List<SigninTask> signinTask(SigninVo signinVo) {
        return mapper.selectTaskList(signinVo);
    }
}
