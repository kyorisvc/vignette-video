package org.jeecg.modules.basics.allocat.service;

import org.jeecg.modules.basics.allocat.entity.AllocatMember;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * @Description: 会员配置
 * @Author: jeecg-boot
 * @Date:   2024-04-26
 * @Version: V1.0
 */
public interface IAllocatMemberService extends IService<AllocatMember> {

    AllocatMember selectAllocatMember(AllocatMember allocatMember);

    void saveOne(AllocatMember allocatStorage);

    AllocatMember infoByDepartId(String departId);
}
