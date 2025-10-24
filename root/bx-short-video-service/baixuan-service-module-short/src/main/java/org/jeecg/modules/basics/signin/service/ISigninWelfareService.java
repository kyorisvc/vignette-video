package org.jeecg.modules.basics.signin.service;

import org.jeecg.modules.basics.signin.entity.SigninWelfare;
import com.baomidou.mybatisplus.extension.service.IService;
import org.jeecg.modules.basics.vo.SigninVo;

import java.util.List;

/**
 * @Description: 领取记录
 * @Author: jeecg-boot
 * @Date:   2024-08-16
 * @Version: V1.0
 */
public interface ISigninWelfareService extends IService<SigninWelfare> {

    void addSigninWelfare(SigninVo signinVo) throws Exception;

    List<SigninWelfare> signInWelfareList(SigninVo signinVo);

}
