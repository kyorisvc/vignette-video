package org.jeecg.modules.basics.publicize.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.jeecg.modules.basics.publicize.entity.PublicizeRecord;
import org.jeecg.modules.basics.vo.OrderVipRechargeVo;
import org.jeecg.modules.basics.vo.PublicizeRecordVo;

import java.util.Date;
import java.util.List;

/**
 * @Description: 推广记录
 * @Author: jeecg-boot
 * @Date:   2024-07-15
 * @Version: V1.0
 */
public interface IPublicizeRecordService extends IService<PublicizeRecord> {

    String publicizeRecordBind(PublicizeRecordVo publicizeRecordVo);

    //绑定关系是否过期
    Boolean selectBindState(Date unbindTime);

    PublicizeRecord queryPublicizeRecord(String sysOrgCode, String memberId);

    void editPublicizeData(OrderVipRechargeVo orderVipRecharge);

    List<PublicizeRecord> oneLevelPublicize(String memberId);

    List<PublicizeRecord> twoLevelPublicize(String memberId);
}
