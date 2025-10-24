package org.jeecg.modules.basics.publicize.service.impl;

import org.jeecg.modules.basics.publicize.constant.PublicizeConstant;
import org.jeecg.modules.basics.publicize.entity.PublicizeData;
import org.jeecg.modules.basics.publicize.entity.PublicizeWithdraw;
import org.jeecg.modules.basics.publicize.mapper.PublicizeWithdrawMapper;
import org.jeecg.modules.basics.publicize.vo.PublicizeWithdrawVo;
import org.jeecg.modules.basics.publicize.service.IPublicizeDataService;
import org.jeecg.modules.basics.publicize.service.IPublicizeWithdrawService;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

/**
 * @Description: 提现记录
 * @Author: jeecg-boot
 * @Date:   2024-07-15
 * @Version: V1.0
 */
@Service
public class PublicizeWithdrawServiceImpl extends ServiceImpl<PublicizeWithdrawMapper, PublicizeWithdraw> implements IPublicizeWithdrawService {

    @Resource
    private PublicizeWithdrawMapper mapper;
    @Resource
    private IPublicizeDataService publicizeDataService;

    @Override
    public void addPublicizeWithdraw(PublicizeWithdrawVo publicizeWithdrawVo){

        String sysOrgCode = publicizeWithdrawVo.getSysOrgCode();
        String memberId = publicizeWithdrawVo.getMemberId();

        PublicizeData publicizeData = publicizeDataService.getPublicizeData(sysOrgCode, memberId);

        //新增提现记录信息
        PublicizeWithdraw publicizeWithdraw = new PublicizeWithdraw();
        publicizeWithdraw.setWithdrawState(PublicizeConstant.PUBLICIZE_PUBLIC_STATE_1);
        publicizeWithdraw.setWithdrawAmount(publicizeWithdrawVo.getWithdrawAmount());
        publicizeWithdraw.setWithdrawTime(new Date());
        publicizeWithdraw.setMemberId(publicizeData.getMemberId());
        publicizeWithdraw.setMemberName(publicizeData.getMemberName());
        publicizeWithdraw.setRealName(publicizeData.getRealName());
        publicizeWithdraw.setPhone(publicizeData.getPhone());
        publicizeWithdraw.setPaymentCode(publicizeData.getPaymentCode());
        publicizeWithdraw.setDelFlag(0);
        publicizeWithdraw.setTenantId(publicizeData.getTenantId());
        publicizeWithdraw.setSysOrgCode(publicizeData.getSysOrgCode());
        mapper.insert(publicizeWithdraw);

    }

    @Override
    public List<PublicizeWithdraw> withdrawList(String memberId) {
        return mapper.withdrawList(memberId);
    }

}
