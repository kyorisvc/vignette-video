package org.jeecg.modules.basics.allocat.service;

import org.jeecg.modules.basics.allocat.entity.AllocatSystem;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * @Description: 系统配置
 * @Author: jeecg-boot
 * @Date:   2024-04-26
 * @Version: V1.0
 */
public interface IAllocatSystemService extends IService<AllocatSystem> {

    void saveOne(AllocatSystem allocatStorage);

    AllocatSystem infoByDepartId(String departId);
    String  getDepartId();


}
