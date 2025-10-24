package org.jeecg.modules.wxApi.allocat.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.jeecg.common.constant.CommonConstant;
import org.jeecg.common.exception.JeecgBootException;
import org.jeecg.common.system.api.ISysBaseAPI;
import org.jeecg.common.system.vo.SysDepartModel;
import org.jeecg.modules.wxApi.allocat.entity.AllocatProgram;
import org.jeecg.modules.wxApi.allocat.mapper.AllocatProgramMapper;
import org.jeecg.modules.wxApi.allocat.service.IAllocatProgramService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Optional;

/**
 * @Description: 微信小程序配置
 * @Author: jeecg-boot
 * @Date: 2024-04-26
 * @Version: V1.0
 */
@Service
public class AllocatProgramServiceImpl extends ServiceImpl<AllocatProgramMapper, AllocatProgram> implements IAllocatProgramService {

    @Resource
    private AllocatProgramMapper allocatProgramMapper;

    @Resource
    private ISysBaseAPI sysBaseAPI;

    @Override
    public void saveOne(AllocatProgram allocatProgram) {
        SysDepartModel depart = sysBaseAPI.selectAllById(allocatProgram.getDepartId());
        allocatProgram.setSysOrgCode(depart.getOrgCode());
        allocatProgramMapper.insert(allocatProgram);
    }

    @Override
    public AllocatProgram infoByDepartId(String departId) {
        Optional.ofNullable(departId).orElseThrow(() -> new JeecgBootException("请传入部门ID"));
        SysDepartModel depart = sysBaseAPI.selectAllById(departId);
        QueryWrapper<AllocatProgram> wrapper = new QueryWrapper<>();
        wrapper.eq("sys_org_code", depart.getOrgCode());
        AllocatProgram data = allocatProgramMapper.selectOne(wrapper);
        if (ObjectUtil.isNotNull(data)) {
            data.setDepartId(departId);
        }
        return data;
    }

    @Override
    public AllocatProgram selectAllocatProgram(AllocatProgram allocatProgram) {
        return allocatProgramMapper.selectAllocatProgram(allocatProgram);
    }

    @Override
    public List<AllocatProgram> queryAllAllocatProgram() {
        LambdaQueryWrapper<AllocatProgram> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(AllocatProgram::getDelFlag, CommonConstant.DEL_FLAG_0);
        return allocatProgramMapper.selectList(wrapper);
    }

    @Override
    public Boolean getUnlockUpperLimit(Integer count, String sysOrgCode) {
        QueryWrapper<AllocatProgram> wrapper = new QueryWrapper<>();
        wrapper.eq("sys_org_code", sysOrgCode)
                .eq("unlock_state", 1);
        AllocatProgram program = allocatProgramMapper.selectOne(wrapper);
        Integer unlockUpperLimit = ObjectUtil.isNull(program) || program.getUnlockUpperLimit() == null ? 0 : program.getUnlockUpperLimit();
        Integer counts = count == null ? 0 : count;
        return unlockUpperLimit.compareTo(counts)>0;
    }


}
