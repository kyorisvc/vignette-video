package org.jeecg.modules.basics.signin.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.jeecg.common.constant.CommonConstant;
import org.jeecg.modules.basics.allocat.entity.AllocatSigninWelfare;
import org.jeecg.modules.basics.allocat.service.IAllocatSigninWelfareService;
import org.jeecg.modules.basics.member.service.IFilmDramaMemberService;
import org.jeecg.modules.basics.signin.entity.SigninCurrencyExchange;
import org.jeecg.modules.basics.signin.entity.SigninMemberInfor;
import org.jeecg.modules.basics.signin.mapper.SigninCurrencyExchangeMapper;
import org.jeecg.modules.basics.signin.service.ISigninMemberInforService;
import org.jeecg.modules.basics.member.entity.FilmDramaMember;
import org.jeecg.modules.basics.signin.service.ISigninCurrencyExchangeService;
import org.jeecg.modules.basics.vo.SigninVo;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * @Description: 币值兑换
 * @Author: jeecg-boot
 * @Date:   2024-08-16
 * @Version: V1.0
 */
@Service
public class SigninCurrencyExchangeServiceImpl extends ServiceImpl<SigninCurrencyExchangeMapper, SigninCurrencyExchange> implements ISigninCurrencyExchangeService {

    @Resource
    private SigninCurrencyExchangeMapper mapper;
    @Resource
    private IAllocatSigninWelfareService allocatSigninWelfareService;
    @Resource
    private IFilmDramaMemberService memberService;
    @Resource
    private ISigninMemberInforService signinMemberInforService;

    @Override
    public void signinExchange(SigninVo signinVo) throws Exception {
        String sysOrgCode = signinVo.getSysOrgCode();
        String memberId = signinVo.getMemberId();
        Integer currencyQuantity = signinVo.getCurrencyQuantity();
        AllocatSigninWelfare allocatSigninWelfare = allocatSigninWelfareService.signInWelfare(sysOrgCode);
        SigninMemberInfor signinMemberInfor = signinMemberInforService.selectByMemberId(memberId);

        FilmDramaMember member = memberService.getById(memberId);

        Integer exchangeRatio = allocatSigninWelfare.getExchangeRatio();
        Integer totalRatio = exchangeRatio * currencyQuantity;
        Integer currency = signinMemberInfor.getCurrency();
        int i = currency / exchangeRatio;
        if (totalRatio > currency) {
            throw new Exception("您的余额不足，只够兑换" + i + "。");
        }
        Integer balance = currency - totalRatio;
        signinMemberInfor.setCurrency(balance);
        BigDecimal totalBalance = member.getTotalBalance();
        BigDecimal bigDecimal = new BigDecimal(currencyQuantity);
        BigDecimal add = totalBalance.add(bigDecimal);
        member.setTotalBalance(add);

        SigninCurrencyExchange signinCurrencyExchange = new SigninCurrencyExchange();
        signinCurrencyExchange.setCurrencyQuantity(totalRatio);
        signinCurrencyExchange.setMemberId(memberId);
        signinCurrencyExchange.setMemberName(signinMemberInfor.getMemberName());
        signinCurrencyExchange.setVirtualQuantity(add.intValue());
        signinCurrencyExchange.setExchangeRatio(exchangeRatio);
        signinCurrencyExchange.setExchangeTime(new Date());
        signinCurrencyExchange.setDelFlag(CommonConstant.DEL_FLAG_0);
        signinCurrencyExchange.setSysOrgCode(sysOrgCode);
        signinCurrencyExchange.setTenantId(signinMemberInfor.getTenantId());

        memberService.updateById(member);
        signinMemberInforService.signinExchange(signinMemberInfor);
        mapper.insert(signinCurrencyExchange);

    }

    @Override
    public List<SigninCurrencyExchange> signinCurrencyExchangeList(SigninVo signinVo) {
        String sysOrgCode = signinVo.getSysOrgCode();
        String memberId = signinVo.getMemberId();
        QueryWrapper<SigninCurrencyExchange> pWrapper = new QueryWrapper<>();
        pWrapper.eq("member_id", memberId)
                .eq("sys_org_code", sysOrgCode)
                .orderByDesc("exchange_time");
        return mapper.selectList(pWrapper);
    }
}
