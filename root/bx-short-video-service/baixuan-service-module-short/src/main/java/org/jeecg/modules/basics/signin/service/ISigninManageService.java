package org.jeecg.modules.basics.signin.service;

import org.jeecg.modules.basics.signin.entity.SigninManage;
import com.baomidou.mybatisplus.extension.service.IService;
import org.jeecg.modules.basics.vo.SigninVo;

import java.util.Map;

/**
 * @Description: 签到设置
 * @Author: jeecg-boot
 * @Date:   2024-08-16
 * @Version: V1.0
 */
public interface ISigninManageService extends IService<SigninManage> {

    Map<String, Object> signinManage(SigninVo signinVo);
}
