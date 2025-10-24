package org.jeecg.modules.basics.allocat.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.jeecg.common.exception.JeecgBootException;
import org.jeecg.common.system.api.ISysBaseAPI;
import org.jeecg.common.system.vo.SysDepartModel;
import org.jeecg.modules.basics.allocat.entity.AllocatSigninWelfare;
import org.jeecg.modules.basics.allocat.mapper.AllocatSigninWelfareMapper;
import org.jeecg.modules.basics.allocat.service.IAllocatSigninWelfareService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Optional;

/**
 * @Description: 签到福利配置
 * @Author: jeecg-boot
 * @Date:   2024-08-16
 * @Version: V1.0
 */
@Service
public class AllocatSigninWelfareServiceImpl extends ServiceImpl<AllocatSigninWelfareMapper, AllocatSigninWelfare> implements IAllocatSigninWelfareService {

    @Resource
    private AllocatSigninWelfareMapper mapper;
    @Resource
    private ISysBaseAPI sysBaseAPI;


    @Override
    public AllocatSigninWelfare infoByDepartId(String departId) {
        Optional.ofNullable(departId).orElseThrow(() -> new JeecgBootException("请传入部门ID"));
        SysDepartModel depart = sysBaseAPI.selectAllById(departId);
        QueryWrapper<AllocatSigninWelfare> wrapper = new QueryWrapper<>();
        wrapper.eq("sys_org_code", depart.getOrgCode());
        AllocatSigninWelfare data = mapper.selectOne(wrapper);
        if (ObjectUtil.isNotNull(data)) {
            data.setDepartId(departId);
        }
        return data;
    }

    @Override
    public AllocatSigninWelfare signInWelfare(String sysOrgCode) {
        QueryWrapper<AllocatSigninWelfare> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("sys_org_code", sysOrgCode);
        AllocatSigninWelfare allocatSigninWelfare = mapper.selectOne(queryWrapper);
        Optional.ofNullable(allocatSigninWelfare).orElseThrow(() -> new JeecgBootException("请确定签到福利配置是否配置"));
        return allocatSigninWelfare;
    }
}
