package org.jeecg.modules.basics.allocat.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.jeecg.modules.basics.allocat.entity.AllocatRecharge;

/**
 * @Description: 充值设置
 * @Author: jeecg-boot
 * @Date: 2024-04-26
 * @Version: V1.0
 */
public interface IAllocatRechargeService extends IService<AllocatRecharge> {

    void saveOne(AllocatRecharge allocatStorage);

    AllocatRecharge infoByDepartId(String departId);

    /**
    * @Title:
    * @author: c_huan
    * @date: 2024/5/18 0018 16:32
    * @Version: 1.0
    * @apiNote: 获取用户所属的比例配置
    */
    AllocatRecharge getUserAllocatRechargeConfig();

    AllocatRecharge listAllocatRecharge(AllocatRecharge allocatRecharge);

    String getCurrencyName(AllocatRecharge allcoatRecharge);
}
