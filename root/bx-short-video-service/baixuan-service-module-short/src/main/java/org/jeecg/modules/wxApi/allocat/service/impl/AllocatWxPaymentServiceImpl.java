package org.jeecg.modules.wxApi.allocat.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.jeecg.common.exception.JeecgBootException;
import org.jeecg.common.system.api.ISysBaseAPI;
import org.jeecg.common.system.vo.SysDepartModel;
import org.jeecg.modules.wxApi.allocat.entity.AllocatWxPayment;
import org.jeecg.modules.wxApi.allocat.mapper.AllocatWxPaymentMapper;
import org.jeecg.modules.wxApi.allocat.service.IAllocatWxPaymentService;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import javax.annotation.Resource;
import java.util.Optional;

/**
 * @Description: 微信支付配置
 * @Author: jeecg-boot
 * @Date:   2024-04-26
 * @Version: V1.0
 */
@Service
public class AllocatWxPaymentServiceImpl extends ServiceImpl<AllocatWxPaymentMapper, AllocatWxPayment> implements IAllocatWxPaymentService {

    @Resource
    private AllocatWxPaymentMapper allocatWxPaymentMapper;
    @Resource
    private ISysBaseAPI sysBaseAPI;

    @Override
    public void saveOne(AllocatWxPayment allocatStorage) {
        SysDepartModel depart = sysBaseAPI.selectAllById(allocatStorage.getDepartId());
        allocatStorage.setSysOrgCode(depart.getOrgCode());
        allocatWxPaymentMapper.insert(allocatStorage);
    }

    @Override
    public AllocatWxPayment infoByDepartId(String departId) {
        Optional.ofNullable(departId).orElseThrow(() -> new JeecgBootException("请传入部门ID"));
        SysDepartModel depart = sysBaseAPI.selectAllById(departId);
        QueryWrapper<AllocatWxPayment> wrapper = new QueryWrapper<>();
        wrapper.eq("sys_org_code", depart.getOrgCode());
        AllocatWxPayment data = allocatWxPaymentMapper.selectOne(wrapper);
        if (ObjectUtil.isNotNull(data)) {
            data.setDepartId(departId);
        }
        return data;
    }

    @Override
    public AllocatWxPayment selectWxPayment(AllocatWxPayment allocatWxPayment) {
        return allocatWxPaymentMapper.selectWxPayment(allocatWxPayment);
    }
}
