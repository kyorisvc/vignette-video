package org.jeecg.modules.basics.allocat.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.jeecg.common.exception.JeecgBootException;
import org.jeecg.common.system.api.ISysBaseAPI;
import org.jeecg.common.system.vo.SysDepartModel;
import org.jeecg.modules.basics.allocat.entity.AllocatVirtualPayment;
import org.jeecg.modules.basics.allocat.mapper.AllocatVirtualPaymentMapper;
import org.jeecg.modules.basics.allocat.service.IAllocatVirtualPaymentService;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import javax.annotation.Resource;
import java.util.Optional;

/**
 * @Description: 虚拟支付配置
 * @Author: jeecg-boot
 * @Date: 2024-04-26
 * @Version: V1.0
 */
@Service
public class AllocatVirtualPaymentServiceImpl extends ServiceImpl<AllocatVirtualPaymentMapper, AllocatVirtualPayment> implements IAllocatVirtualPaymentService {

    @Resource
    private AllocatVirtualPaymentMapper allocatVirtualPaymentMapper;
    @Resource
    private ISysBaseAPI sysBaseAPI;

    @Override
    public void saveOne(AllocatVirtualPayment allocatStorage) {
        SysDepartModel depart = sysBaseAPI.selectAllById(allocatStorage.getDepartId());
        allocatStorage.setSysOrgCode(depart.getOrgCode());
        allocatVirtualPaymentMapper.insert(allocatStorage);
    }

    @Override
    public AllocatVirtualPayment infoByDepartId(String departId) {
        Optional.ofNullable(departId).orElseThrow(() -> new JeecgBootException("请传入部门ID"));
        SysDepartModel depart = sysBaseAPI.selectAllById(departId);
        QueryWrapper<AllocatVirtualPayment> wrapper = new QueryWrapper<>();
        wrapper.eq("sys_org_code", depart.getOrgCode());
        AllocatVirtualPayment data = allocatVirtualPaymentMapper.selectOne(wrapper);
        if (ObjectUtil.isNotNull(data)) {
            data.setDepartId(departId);
        }
        return data;
    }
}
