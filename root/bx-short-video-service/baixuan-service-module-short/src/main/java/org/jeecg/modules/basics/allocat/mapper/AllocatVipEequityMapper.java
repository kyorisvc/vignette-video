package org.jeecg.modules.basics.allocat.mapper;

import java.util.List;

import org.jeecg.modules.basics.allocat.entity.AllocatVipEequity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * @Description: 权益管理
 * @Author: jeecg-boot
 * @Date:   2024-04-24
 * @Version: V1.0
 */
public interface AllocatVipEequityMapper extends BaseMapper<AllocatVipEequity> {

    List<AllocatVipEequity> listAllVipEequity(AllocatVipEequity vipEequity);

    void deleteVipEequityById(String id);

    void deleteVipEequityByIds(List<String> idsList);
}
