package org.jeecg.modules.basics.allocat.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.jeecg.common.exception.JeecgBootException;
import org.jeecg.common.system.api.ISysBaseAPI;
import org.jeecg.common.system.vo.SysDepartModel;
import org.jeecg.modules.basics.allocat.entity.AllocatSystem;
import org.jeecg.modules.basics.allocat.mapper.AllocatSystemMapper;
import org.jeecg.modules.basics.allocat.service.IAllocatSystemService;
import org.jeecg.modules.basics.allocat.util.ObtainUserUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Optional;

/**
 * @Description: 系统配置
 * @Author: jeecg-boot
 * @Date: 2024-04-26
 * @Version: V1.0
 */
@Service
public class AllocatSystemServiceImpl extends ServiceImpl<AllocatSystemMapper, AllocatSystem> implements IAllocatSystemService {


    @Resource
    private AllocatSystemMapper allocatSystemMapper;
    @Resource
    private ISysBaseAPI sysBaseAPI;

    @Override
    public void saveOne(AllocatSystem allocatStorage) {
        SysDepartModel depart = sysBaseAPI.selectAllById(allocatStorage.getDepartId());
        allocatStorage.setSysOrgCode(depart.getOrgCode());
        allocatSystemMapper.insert(allocatStorage);
    }

    @Override
    public AllocatSystem infoByDepartId(String departId) {
        Optional.ofNullable(departId).orElseThrow(() -> new JeecgBootException("请传入部门ID"));
        List<SysDepartModel> departInfo = sysBaseAPI.getAllSysDepart();
        SysDepartModel depart = departInfo.stream().filter(item->item.getId().equals(departId)).findFirst()
                .orElseThrow(()->new JeecgBootException("未找到该部门信息，请检查配置"));

        QueryWrapper<AllocatSystem> wrapper = new QueryWrapper<>();
        wrapper.eq("sys_org_code", depart.getOrgCode());
        AllocatSystem data = allocatSystemMapper.selectOne(wrapper);
        if (ObjectUtil.isNotNull(data)) {
            data.setDepartId(departId);
        }
        return data;
    }

    @Override
    public String getDepartId() {
        return sysBaseAPI.getDepartIdsByOrgCode(ObtainUserUtils.getUser().getOrgCode());
    }
}
