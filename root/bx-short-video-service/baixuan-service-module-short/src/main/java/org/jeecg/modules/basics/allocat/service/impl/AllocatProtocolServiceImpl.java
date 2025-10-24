package org.jeecg.modules.basics.allocat.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.jeecg.modules.basics.allocat.entity.AllocatProtocol;
import org.jeecg.modules.basics.allocat.mapper.AllocatProtocolMapper;
import org.jeecg.modules.basics.allocat.service.IAllocatProtocolService;
import org.jeecg.modules.basics.allocat.util.ObtainUserUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @Description: 协议管理表
 * @Author: jeecg-boot
 * @Date:   2024-04-27
 * @Version: V1.0
 */
@Service
public class AllocatProtocolServiceImpl extends ServiceImpl<AllocatProtocolMapper, AllocatProtocol> implements IAllocatProtocolService {

    @Autowired
    private AllocatProtocolMapper allocatProtocolMapper;

    @Override
    public List<AllocatProtocol> listAllocatProtocol(AllocatProtocol allocatProtocol) {
        if(ObjectUtil.isNotNull(ObtainUserUtils.getUser())){
            allocatProtocol.setSysOrgCode(ObtainUserUtils.getUser().getOrgCode());
        }
        return allocatProtocolMapper.listAllocatProtocol(allocatProtocol);
    }

    @Override
    public void deleteAllocatProtocolById(String id) {
        allocatProtocolMapper.deleteAllocatProtocolById(id);
    }

    @Override
    public void deleteAllocatProtocolByIds(List<String> asList) {
        allocatProtocolMapper.deleteAllocatProtocolByIds(asList);
    }
}
