package org.jeecg.modules.basics.allocat.mapper;

import org.jeecg.modules.basics.allocat.entity.AllocatMember;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * @Description: 会员配置
 * @Author: jeecg-boot
 * @Date:   2024-04-26
 * @Version: V1.0
 */
public interface AllocatMemberMapper extends BaseMapper<AllocatMember> {

    AllocatMember listAllocatMember(AllocatMember allocatMember);

    AllocatMember selectAllocatMember(AllocatMember allocatMember);
}
