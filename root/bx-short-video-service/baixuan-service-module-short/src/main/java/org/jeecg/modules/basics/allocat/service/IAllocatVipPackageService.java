package org.jeecg.modules.basics.allocat.service;

import org.jeecg.modules.basics.allocat.entity.AllocatVipPackage;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * @Description: 套餐管理
 * @Author: jeecg-boot
 * @Date:   2024-04-24
 * @Version: V1.0
 */
public interface IAllocatVipPackageService extends IService<AllocatVipPackage> {

    List<AllocatVipPackage> listAllVipPackage(AllocatVipPackage vipPackage);

    void deleteVipEequityById(String id);

    void deleteVipEequityByIds(List<String> idsList);

    String startUploadGoods(String ids);

    /**
     * 上传道具状态检查，定时任务执行
     * @param ids
     * @return
     */
    void uploadGoodsTask();

    String getQueryUploadGoods();

    String getStartPublishGoods(String ids);

    /**
     * 发布道具状态检查，定时任务
     */
    void publishGoodsTask();

    String getQueryPublishGoods();

    List<AllocatVipPackage> vipPackageList(AllocatVipPackage allocatVipPackage);
}
