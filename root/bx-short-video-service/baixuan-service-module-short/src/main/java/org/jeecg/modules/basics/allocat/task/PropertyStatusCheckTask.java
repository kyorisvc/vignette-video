package org.jeecg.modules.basics.allocat.task;

import org.jeecg.modules.basics.allocat.service.IAllocatVipPackageService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * 道具上传与发布状态检查
 */
@Component
public class PropertyStatusCheckTask {

    @Resource
    private IAllocatVipPackageService allocatVipPackageService;

    @Scheduled(cron = "0/30 * * * * ?")
    public void uploadStatusCheck(){
        allocatVipPackageService.uploadGoodsTask();
    }

    @Scheduled(cron = "0/30 * * * * ?")
    public void publishGoodsTask(){
        allocatVipPackageService.publishGoodsTask();
    }
}
