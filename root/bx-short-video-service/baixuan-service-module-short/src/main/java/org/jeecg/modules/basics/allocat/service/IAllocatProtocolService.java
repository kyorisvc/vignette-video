package org.jeecg.modules.basics.allocat.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.jeecg.modules.basics.allocat.entity.AllocatProtocol;

import java.util.List;

/**
 * @Description: 协议管理表
 * @Author: jeecg-boot
 * @Date:   2024-04-27
 * @Version: V1.0
 */
public interface IAllocatProtocolService extends IService<AllocatProtocol> {

    List<AllocatProtocol> listAllocatProtocol(AllocatProtocol allocatProtocol);

    void deleteAllocatProtocolById(String id);

    void deleteAllocatProtocolByIds(List<String> asList);

}
