package org.jeecg.modules.basics.allocat.util;

import org.apache.shiro.SecurityUtils;
import org.jeecg.common.system.vo.LoginUser;

public class ObtainUserUtils {

    //获取登录人信息
    public static LoginUser getUser(){
        return (LoginUser) SecurityUtils.getSubject().getPrincipal();
    }

    //获取登陆人账号
    public static String getUserName() {
        return getUser().getUsername();
    };

    //获取登陆人登录租户id
    public static Integer getLoginTenantId() {
        return getUser().getLoginTenantId();
    };

}
