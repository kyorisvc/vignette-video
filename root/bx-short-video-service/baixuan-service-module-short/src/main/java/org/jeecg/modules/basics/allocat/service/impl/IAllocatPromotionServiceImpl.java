package org.jeecg.modules.basics.allocat.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.jeecg.common.constant.CommonConstant;
import org.jeecg.common.exception.JeecgBootException;
import org.jeecg.common.system.api.ISysBaseAPI;
import org.jeecg.common.system.vo.SysDepartModel;
import org.jeecg.modules.basics.allocat.entity.AllocatPromotion;
import org.jeecg.modules.basics.allocat.mapper.AllocatPromotionMapper;
import org.jeecg.modules.basics.allocat.service.IAllocatPromotionService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Optional;

@Service
public class IAllocatPromotionServiceImpl implements IAllocatPromotionService {

    @Resource
    private AllocatPromotionMapper allocatPromotionMapper;
    @Resource
    private ISysBaseAPI sysBaseAPI;

    @Override
    public void save(AllocatPromotion allocatPromotion) {
        SysDepartModel depart = sysBaseAPI.selectAllById(allocatPromotion.getDepartId());
        allocatPromotion.setSysOrgCode(depart.getOrgCode());
        allocatPromotion.setDelFlag(CommonConstant.DEL_FLAG_0);
        allocatPromotionMapper.insert(allocatPromotion);
    }

    @Override
    public AllocatPromotion detailByDepartId(String departId) {
        Optional.ofNullable(departId).orElseThrow(() -> new JeecgBootException("请指定查询主体"));
        SysDepartModel depart = sysBaseAPI.selectAllById(departId);
        QueryWrapper<AllocatPromotion> wrapper = new QueryWrapper<>();
        wrapper.eq("sys_org_code", depart.getOrgCode());
        AllocatPromotion data = Optional.ofNullable(allocatPromotionMapper.selectOne(wrapper)).orElseThrow(() -> new JeecgBootException("未找到指定配置"));
        data.setDepartId(departId);
        return data;
    }
}
