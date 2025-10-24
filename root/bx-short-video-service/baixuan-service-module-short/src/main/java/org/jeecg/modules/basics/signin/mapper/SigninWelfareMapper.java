package org.jeecg.modules.basics.signin.mapper;

import org.jeecg.modules.basics.signin.entity.SigninWelfare;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * @Description: 领取记录
 * @Author: jeecg-boot
 * @Date:   2024-08-16
 * @Version: V1.0
 */
public interface SigninWelfareMapper extends BaseMapper<SigninWelfare> {

    SigninWelfare getYesterdayWelfare(SigninWelfare signinWelfare);
    SigninWelfare getTodayWelfare(SigninWelfare signinWelfare);
}
