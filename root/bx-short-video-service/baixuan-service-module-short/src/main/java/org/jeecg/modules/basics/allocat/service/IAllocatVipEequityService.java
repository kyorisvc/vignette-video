package org.jeecg.modules.basics.allocat.service;

import org.jeecg.modules.basics.allocat.entity.AllocatVipEequity;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * @Description: 权益管理
 * @Author: jeecg-boot
 * @Date:   2024-04-24
 * @Version: V1.0
 */
public interface IAllocatVipEequityService extends IService<AllocatVipEequity> {

    List<AllocatVipEequity> listAllVipEequity(AllocatVipEequity vipEequity);

    void deleteVipEequityById(String id);

    void deleteVipEequityByIds(List<String> idsList);

}
