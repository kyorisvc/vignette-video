package org.jeecg.modules.basics.allocat.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.jeecg.modules.basics.allocat.entity.AllocatProtocol;

import java.util.List;

/**
 * @Description: 协议管理表
 * @Author: jeecg-boot
 * @Date:   2024-04-27
 * @Version: V1.0
 */
public interface AllocatProtocolMapper extends BaseMapper<AllocatProtocol> {

    List<AllocatProtocol> listAllocatProtocol(AllocatProtocol allocatProtocol);

    void deleteAllocatProtocolById(String id);

    void deleteAllocatProtocolByIds(List<String> idsList);

}
