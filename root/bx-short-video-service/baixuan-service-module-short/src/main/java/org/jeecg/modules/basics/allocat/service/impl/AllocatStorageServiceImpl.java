package org.jeecg.modules.basics.allocat.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.jeecg.common.constant.CommonConstant;
import org.jeecg.common.exception.JeecgBootException;
import org.jeecg.common.system.api.ISysBaseAPI;
import org.jeecg.common.system.vo.SysDepartModel;
import org.jeecg.common.util.RedisUtil;
import org.jeecg.modules.basics.allocat.entity.AllocatStorage;
import org.jeecg.modules.basics.allocat.mapper.AllocatStorageMapper;
import org.jeecg.modules.basics.allocat.service.IAllocatStorageService;
import org.jeecg.modules.basics.allocat.util.ObtainUserUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Date;
import java.util.Optional;

/**
 * @Description: 云存储配置
 * @Author: jeecg-boot
 * @Date: 2024-04-26
 * @Version: V1.0
 */
@Service
public class AllocatStorageServiceImpl extends ServiceImpl<AllocatStorageMapper, AllocatStorage> implements IAllocatStorageService {

    @Resource
    private AllocatStorageMapper allocatStorageMapper;
    @Resource
    private ISysBaseAPI sysBaseAPI;
    @Resource
    private RedisUtil redisUtil;

    @Override
    public void saveOne(AllocatStorage allocatStorage) {
        SysDepartModel depart = sysBaseAPI.selectAllById(allocatStorage.getDepartId());
        allocatStorage.setSysOrgCode(depart.getOrgCode());
        allocatStorageMapper.insert(allocatStorage);
    }

    @Override
    public AllocatStorage infoByDepartId(String departId) {
        Optional.ofNullable(departId).orElseThrow(() -> new JeecgBootException("请传入部门ID"));
        SysDepartModel depart = sysBaseAPI.selectAllById(departId);
        QueryWrapper<AllocatStorage> wrapper = new QueryWrapper<>();
        wrapper.eq("sys_org_code", depart.getOrgCode());
        AllocatStorage data = allocatStorageMapper.selectOne(wrapper);
        if (ObjectUtil.isNotNull(data)) {
            data.setDepartId(departId);
        }
        return data;
    }

    @Override
    public void edit(AllocatStorage allocatStorage) {
        String key = CommonConstant.BX_CACHE_STORAGE_KEY + String.format("%s:%s", allocatStorage.getTenantId(), allocatStorage.getSysOrgCode());
        redisUtil.del(key);
        allocatStorage.setUpdateTime(new Date());
        allocatStorage.setCreateBy(ObtainUserUtils.getUserName());
        updateById(allocatStorage);
    }

    @Override
    public void logicRemove(String id) {
        AllocatStorage allocatStorage = Optional.ofNullable(allocatStorageMapper.selectById(id))
                .orElseThrow(() -> new JeecgBootException("找不到指定对象"));

        String key = CommonConstant.BX_CACHE_STORAGE_KEY + String.format("%s:%s", allocatStorage.getTenantId(), allocatStorage.getSysOrgCode());
        redisUtil.del(key);
        removeById(id);
    }
}
