package org.jeecg.modules.wxApi.allocat.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.jeecg.common.exception.JeecgBootException;
import org.jeecg.common.system.api.ISysBaseAPI;
import org.jeecg.common.system.vo.SysDepartModel;
import org.jeecg.modules.wxApi.allocat.entity.AllocatOfficialAccount;
import org.jeecg.modules.wxApi.allocat.mapper.AllocatOfficialAccountMapper;
import org.jeecg.modules.wxApi.allocat.service.IAllocatOfficialAccountService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Optional;

/**
 * @Description: 微信公众号配置
 * @Author: jeecg-boot
 * @Date:   2024-07-24
 * @Version: V1.0
 */
@Service
public class AllocatOfficialAccountServiceImpl extends ServiceImpl<AllocatOfficialAccountMapper, AllocatOfficialAccount> implements IAllocatOfficialAccountService {

    @Resource
    private AllocatOfficialAccountMapper mapper;
    @Resource
    private ISysBaseAPI sysBaseAPI;


    @Override
    public AllocatOfficialAccount infoByDepartId(String departId) {
        Optional.ofNullable(departId).orElseThrow(() -> new JeecgBootException("请传入部门ID"));
        SysDepartModel depart = sysBaseAPI.selectAllById(departId);
        QueryWrapper<AllocatOfficialAccount> wrapper = new QueryWrapper<>();
        wrapper.eq("sys_org_code", depart.getOrgCode());
        AllocatOfficialAccount data = mapper.selectOne(wrapper);
        if (ObjectUtil.isNotNull(data)) {
            data.setDepartId(departId);
        }
        return data;
    }

}
