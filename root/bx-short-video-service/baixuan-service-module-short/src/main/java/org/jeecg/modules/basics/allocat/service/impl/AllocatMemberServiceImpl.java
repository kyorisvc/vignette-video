package org.jeecg.modules.basics.allocat.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.jeecg.common.exception.JeecgBootException;
import org.jeecg.common.system.api.ISysBaseAPI;
import org.jeecg.common.system.vo.SysDepartModel;
import org.jeecg.modules.basics.allocat.entity.AllocatMember;
import org.jeecg.modules.basics.allocat.mapper.AllocatMemberMapper;
import org.jeecg.modules.basics.allocat.service.IAllocatMemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Optional;

/**
 * @Description: 会员配置
 * @Author: jeecg-boot
 * @Date: 2024-04-26
 * @Version: V1.0
 */
@Service
public class AllocatMemberServiceImpl extends ServiceImpl<AllocatMemberMapper, AllocatMember> implements IAllocatMemberService {

    @Autowired
    private AllocatMemberMapper allocatMemberMapper;

    @Resource
    private ISysBaseAPI sysBaseAPI;

    @Override
    public AllocatMember selectAllocatMember(AllocatMember allocatMember) {
        return allocatMemberMapper.selectAllocatMember(allocatMember);
    }

    @Override
    public void saveOne(AllocatMember allocatStorage) {
        SysDepartModel depart = sysBaseAPI.selectAllById(allocatStorage.getDepartId());
        allocatStorage.setSysOrgCode(depart.getOrgCode());
        allocatMemberMapper.insert(allocatStorage);
    }

    @Override
    public AllocatMember infoByDepartId(String departId) {
        Optional.ofNullable(departId).orElseThrow(() -> new JeecgBootException("请传入部门ID"));
        SysDepartModel depart = sysBaseAPI.selectAllById(departId);
        QueryWrapper<AllocatMember> wrapper = new QueryWrapper<>();
        wrapper.eq("sys_org_code", depart.getOrgCode());
        AllocatMember data = allocatMemberMapper.selectOne(wrapper);
        if (ObjectUtil.isNotNull(data)) {
            data.setDepartId(departId);
        }
        return data;
    }
}
