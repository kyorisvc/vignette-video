package org.jeecg.modules.basics.publicize.service;

import org.jeecg.modules.basics.publicize.entity.PublicizeDivide;
import org.jeecg.modules.basics.publicize.entity.PublicizeRecord;
import com.baomidou.mybatisplus.extension.service.IService;
import org.jeecg.modules.basics.vo.OrderVipRechargeVo;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * @Description: 分成记录
 * @Author: jeecg-boot
 * @Date:   2024-07-15
 * @Version: V1.0
 */
public interface IPublicizeDivideService extends IService<PublicizeDivide> {

    void addPublicizeDivide(PublicizeRecord publicizeRecord, OrderVipRechargeVo orderVipRecharge,
                            BigDecimal amount, BigDecimal taskRatio, Integer divideType);

    Map<Object, Object> getWithdrawAmount(String memberId);

    List<PublicizeDivide> publicizeDivideList(String memberId);

    void settlementBatchByIds(List<String> ids);

    void settlementAll();
}
