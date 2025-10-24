package org.jeecg.modules.basics.allocat.service.impl;

import cn.hutool.core.util.ObjectUtil;
import org.jeecg.modules.basics.allocat.entity.AllocatVipEequity;
import org.jeecg.modules.basics.allocat.mapper.AllocatVipEequityMapper;
import org.jeecg.modules.basics.allocat.service.IAllocatVipEequityService;
import org.jeecg.modules.basics.allocat.util.ObtainUserUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;

/**
 * @Description: 权益管理
 * @Author: jeecg-boot
 * @Date:   2024-04-24
 * @Version: V1.0
 */
@Service
public class AllocatVipEequityServiceImpl extends ServiceImpl<AllocatVipEequityMapper, AllocatVipEequity> implements IAllocatVipEequityService {

    @Autowired
    private AllocatVipEequityMapper allocatVipEequityMapper;

    @Override
    public List<AllocatVipEequity> listAllVipEequity(AllocatVipEequity vipEequity) {
        if(ObjectUtil.isNotNull(ObtainUserUtils.getUser())){
            vipEequity.setSysOrgCode(ObtainUserUtils.getUser().getOrgCode());
        }
        return allocatVipEequityMapper.listAllVipEequity(vipEequity);
    }

    /**
     * @description: 根据id单数据假删
     * @author hy
     * @date 2024/4/26 17:08
     */
    @Override
    public void deleteVipEequityById(String id) {
        allocatVipEequityMapper.deleteVipEequityById(id);
    }

    /**
     * @description: 根据id批量数据假删
     * @author hy
     * @date 2024/4/26 17:09
     */
    @Override
    public void deleteVipEequityByIds(List<String> idsList) {
        allocatVipEequityMapper.deleteVipEequityByIds(idsList);
    }


}
