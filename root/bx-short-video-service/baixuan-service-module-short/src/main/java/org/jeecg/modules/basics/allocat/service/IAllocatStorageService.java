package org.jeecg.modules.basics.allocat.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.jeecg.modules.basics.allocat.entity.AllocatStorage;

/**
 * @Description: 云存储配置
 * @Author: jeecg-boot
 * @Date: 2024-04-26
 * @Version: V1.0
 */
public interface IAllocatStorageService extends IService<AllocatStorage> {

    void saveOne(AllocatStorage allocatStorage);

    AllocatStorage infoByDepartId(String departId);

    void edit(AllocatStorage allocatStorage);

    void logicRemove(String id);
}
