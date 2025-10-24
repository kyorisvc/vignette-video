package org.jeecg.modules.basics.allocat.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.apache.shiro.SecurityUtils;
import org.jeecg.common.constant.CommonConstant;
import org.jeecg.common.exception.JeecgBootException;
import org.jeecg.common.system.api.ISysBaseAPI;
import org.jeecg.common.system.vo.LoginUser;
import org.jeecg.common.system.vo.SysDepartModel;
import org.jeecg.modules.basics.allocat.entity.AllocatRecharge;
import org.jeecg.modules.basics.allocat.mapper.AllocatRechargeMapper;
import org.jeecg.modules.basics.allocat.service.IAllocatRechargeService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Optional;

/**
 * @Description: 充值设置
 * @Author: jeecg-boot
 * @Date: 2024-04-26
 * @Version: V1.0
 */
@Service
public class AllocatRechargeServiceImpl extends ServiceImpl<AllocatRechargeMapper, AllocatRecharge> implements IAllocatRechargeService {

    @Resource
    private AllocatRechargeMapper allocatRechargeMapper;
    @Resource
    private ISysBaseAPI sysBaseAPI;

    @Override
    public void saveOne(AllocatRecharge allocatStorage) {
        SysDepartModel depart = sysBaseAPI.selectAllById(allocatStorage.getDepartId());
        allocatStorage.setSysOrgCode(depart.getOrgCode());
        allocatRechargeMapper.insert(allocatStorage);
    }

    @Override
    public AllocatRecharge infoByDepartId(String departId) {
        Optional.ofNullable(departId).orElseThrow(() -> new JeecgBootException("请传入部门ID"));
        SysDepartModel depart = sysBaseAPI.selectAllById(departId);
        QueryWrapper<AllocatRecharge> wrapper = new QueryWrapper<>();
        wrapper.eq("sys_org_code", depart.getOrgCode());
        AllocatRecharge data = allocatRechargeMapper.selectOne(wrapper);
        if (ObjectUtil.isNotNull(data)) {
            data.setDepartId(departId);
        }
        return data;
    }

    @Override
    public AllocatRecharge getUserAllocatRechargeConfig() {
        LoginUser sysUser = (LoginUser) SecurityUtils.getSubject().getPrincipal();
        String orgCode = sysUser.getOrgCode();
        // 每个用户最多有一个配置，如果有多个的话说明出BUG了
        QueryWrapper<AllocatRecharge> wrapper = new QueryWrapper<>();
        wrapper.eq("sys_org_code", orgCode);
        wrapper.eq("del_flag", CommonConstant.DEL_FLAG_0);
        return allocatRechargeMapper.selectOne(wrapper);
    }

    @Override
    public AllocatRecharge listAllocatRecharge(AllocatRecharge allocatRecharge) {
        return allocatRechargeMapper.listAllocatRecharge(allocatRecharge);
    }

    @Override
    public String getCurrencyName(AllocatRecharge allcoatRecharge){
        String currencyName = "币";
        allcoatRecharge.setRechargeState("1");
        AllocatRecharge recharge = listAllocatRecharge(allcoatRecharge);
        if (ObjectUtil.isNotNull(recharge)) {
            currencyName = recharge.getCurrencyName();
        }
        return currencyName;
    }

}
