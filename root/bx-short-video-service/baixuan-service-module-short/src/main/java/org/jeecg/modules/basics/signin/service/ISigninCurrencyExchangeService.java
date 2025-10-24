package org.jeecg.modules.basics.signin.service;

import org.jeecg.modules.basics.signin.entity.SigninCurrencyExchange;
import com.baomidou.mybatisplus.extension.service.IService;
import org.jeecg.modules.basics.vo.SigninVo;

import java.util.List;

/**
 * @Description: 币值兑换
 * @Author: jeecg-boot
 * @Date:   2024-08-16
 * @Version: V1.0
 */
public interface ISigninCurrencyExchangeService extends IService<SigninCurrencyExchange> {



    void signinExchange(SigninVo signinVo) throws Exception;

    List<SigninCurrencyExchange> signinCurrencyExchangeList(SigninVo signinVo);
}
