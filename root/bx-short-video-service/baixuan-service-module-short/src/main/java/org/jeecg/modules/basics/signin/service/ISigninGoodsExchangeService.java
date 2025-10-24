package org.jeecg.modules.basics.signin.service;

import org.jeecg.common.api.vo.Result;
import org.jeecg.modules.basics.signin.entity.SigninGoodsExchange;
import com.baomidou.mybatisplus.extension.service.IService;
import org.jeecg.modules.basics.vo.SigninVo;

import java.util.List;

/**
 * @Description: 商品兑换
 * @Author: jeecg-boot
 * @Date:   2024-08-16
 * @Version: V1.0
 */
public interface ISigninGoodsExchangeService extends IService<SigninGoodsExchange> {

    Result<?> addSigninGoodsExchange(SigninVo signinVo) throws Exception;
    List<SigninGoodsExchange> signinGoodsExchangeList(SigninVo signinVo);
}
