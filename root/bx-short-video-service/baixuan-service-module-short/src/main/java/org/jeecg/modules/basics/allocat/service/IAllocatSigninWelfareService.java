package org.jeecg.modules.basics.allocat.service;

import org.jeecg.modules.basics.allocat.entity.AllocatSigninWelfare;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * @Description: 签到福利配置
 * @Author: jeecg-boot
 * @Date:   2024-08-16
 * @Version: V1.0
 */
public interface IAllocatSigninWelfareService extends IService<AllocatSigninWelfare> {

    AllocatSigninWelfare infoByDepartId(String departId);

    AllocatSigninWelfare signInWelfare(String sysOrgCode);

}
