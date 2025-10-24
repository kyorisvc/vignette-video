package org.jeecg.modules.basics.allocat.service;

import org.jeecg.modules.basics.allocat.entity.AllocatPromotion;

public interface IAllocatPromotionService {

    void save(AllocatPromotion allocatPromotion);

    AllocatPromotion detailByDepartId(String departId);
}
