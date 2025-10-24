package org.jeecg.modules.basics.publicize.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.jeecg.common.exception.JeecgBootException;
import org.jeecg.modules.basics.allocat.util.ObtainUserUtils;
import org.jeecg.modules.basics.publicize.constant.PublicizeConstant;
import org.jeecg.modules.basics.publicize.entity.PublicizeDivide;
import org.jeecg.modules.basics.publicize.entity.PublicizeRecord;
import org.jeecg.modules.basics.publicize.vo.PublicizeDivideVo;
import org.jeecg.modules.basics.publicize.mapper.PublicizeDivideMapper;
import org.jeecg.modules.basics.publicize.service.IPublicizeDivideService;
import org.jeecg.modules.basics.vo.OrderVipRechargeVo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @Description: 分成记录
 * @Author: jeecg-boot
 * @Date:   2024-07-15
 * @Version: V1.0
 */
@Service
public class PublicizeDivideServiceImpl extends ServiceImpl<PublicizeDivideMapper, PublicizeDivide> implements IPublicizeDivideService {

    @Resource
    private PublicizeDivideMapper mapper;

    @Override
    public void addPublicizeDivide(PublicizeRecord publicizeRecord, OrderVipRechargeVo orderVipRecharge,
                                   BigDecimal amount, BigDecimal taskRatio, Integer divideType) {

        PublicizeDivide publicizeDivide = new PublicizeDivide();
        publicizeDivide.setTaskId(publicizeRecord.getTaskId());
        publicizeDivide.setTaskName(publicizeRecord.getTaskName());
        publicizeDivide.setDramaId(publicizeRecord.getDramaId());
        publicizeDivide.setDramaName(publicizeRecord.getDramaName());
        publicizeDivide.setDramaPoster(publicizeRecord.getDramaPoster());
        publicizeDivide.setSettleAccountsState(PublicizeConstant.PUBLICIZE_PUBLIC_STATE_2);
        publicizeDivide.setBindMemberId(publicizeRecord.getBindMemberId());
        publicizeDivide.setBindMemberName(publicizeRecord.getBindMemberName());
        publicizeDivide.setMemberId(publicizeRecord.getMemberId());
        publicizeDivide.setMemberName(publicizeRecord.getMemberName());
        publicizeDivide.setTaskRatio(taskRatio);
        publicizeDivide.setDivideAmount(amount);
        publicizeDivide.setDivideType(divideType);
        publicizeDivide.setOrderSn(orderVipRecharge.getOrderSn());
        publicizeDivide.setUnrealMoney(orderVipRecharge.getUnrealMoney());
        publicizeDivide.setPayMethod(orderVipRecharge.getPayMethod());
        publicizeDivide.setPayTime(orderVipRecharge.getPayTime());
        publicizeDivide.setDelFlag(0);
        publicizeDivide.setTenantId(publicizeRecord.getTenantId());
        publicizeDivide.setSysOrgCode(publicizeRecord.getSysOrgCode());

        mapper.insert(publicizeDivide);
    }

    @Override
    public Map<Object, Object> getWithdrawAmount(String memberId) {
        Map<Object, Object> map = new HashMap<>();

        PublicizeDivideVo publicizeDivideVo = mapper.getWithdrawAmount(memberId);
        BigDecimal withdrawalAmount = new BigDecimal(0);
        BigDecimal settlementAmount = new BigDecimal(0);
        if (ObjectUtil.isNotEmpty(publicizeDivideVo)) {
            withdrawalAmount = publicizeDivideVo.getWithdrawalAmount();
            settlementAmount = publicizeDivideVo.getSettlementAmount();
        }
        map.put("withdrawalAmount", withdrawalAmount);
        map.put("settlementAmount", settlementAmount);
        return map;
    }

    @Override
    public List<PublicizeDivide> publicizeDivideList(String memberId) {
        return mapper.publicizeDivideList(memberId);
    }


    public void settlementBatchByIds(List<String> ids){
        if(CollUtil.isEmpty(ids)){
            throw new JeecgBootException("请指定结算对象");
        }
        mapper.updateSettleAccountsStateBatch(ids, ObtainUserUtils.getUser().getUsername(),ObtainUserUtils.getUser().getOrgCode());
    }

    @Override
    public void settlementAll() {
        String username = ObtainUserUtils.getUser().getUsername();
        String sysOrgCode = ObtainUserUtils.getUser().getOrgCode();
        mapper.updateSettleAccountsStateAll(username,sysOrgCode);
    }
}
