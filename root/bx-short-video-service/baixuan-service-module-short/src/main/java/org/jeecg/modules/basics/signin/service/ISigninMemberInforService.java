package org.jeecg.modules.basics.signin.service;

import org.jeecg.modules.basics.signin.entity.SigninMemberInfor;
import com.baomidou.mybatisplus.extension.service.IService;
import org.jeecg.modules.basics.vo.SigninVo;

import java.util.Map;

/**
 * @Description: 会员信息
 * @Author: jeecg-boot
 * @Date:   2024-08-16
 * @Version: V1.0
 */
public interface ISigninMemberInforService extends IService<SigninMemberInfor> {

    Map<Object, Object> memberGoldCoin(SigninVo signinVo);

    SigninMemberInfor selectByMemberId(String memberId);

    SigninMemberInfor editSigninMemberInfor(String memberId, Integer currency);

    void signinMemberInforEdit(SigninVo signinVo);

    void signinExchange(SigninMemberInfor signinMemberInfor);
}
