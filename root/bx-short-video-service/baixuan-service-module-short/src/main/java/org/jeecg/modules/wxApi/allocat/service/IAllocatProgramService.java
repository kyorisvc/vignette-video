package org.jeecg.modules.wxApi.allocat.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.jeecg.modules.wxApi.allocat.entity.AllocatProgram;

import java.util.List;

/**
 * @Description: 微信小程序配置
 * @Author: jeecg-boot
 * @Date: 2024-04-26
 * @Version: V1.0
 */
public interface IAllocatProgramService extends IService<AllocatProgram> {

    void saveOne(AllocatProgram allocatStorage);

    AllocatProgram infoByDepartId(String departId);

    AllocatProgram selectAllocatProgram(AllocatProgram allocatProgram);

    List<AllocatProgram> queryAllAllocatProgram();

    Boolean getUnlockUpperLimit(Integer count, String sysOrgCode);
}
