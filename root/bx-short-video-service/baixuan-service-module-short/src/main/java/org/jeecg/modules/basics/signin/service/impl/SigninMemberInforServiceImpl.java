package org.jeecg.modules.basics.signin.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.jeecg.common.constant.CommonConstant;
import org.jeecg.common.exception.JeecgBootException;
import org.jeecg.modules.basics.allocat.entity.AllocatRecharge;
import org.jeecg.modules.basics.allocat.entity.AllocatSigninWelfare;
import org.jeecg.modules.basics.allocat.service.IAllocatRechargeService;
import org.jeecg.modules.basics.allocat.service.IAllocatSigninWelfareService;
import org.jeecg.modules.basics.member.entity.FilmDramaMember;
import org.jeecg.modules.basics.member.service.IFilmDramaMemberService;
import org.jeecg.modules.basics.signin.entity.SigninMemberInfor;
import org.jeecg.modules.basics.signin.mapper.SigninMemberInforMapper;
import org.jeecg.modules.basics.signin.service.ISigninMemberInforService;
import org.jeecg.modules.basics.vo.SigninVo;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * @Description: 会员信息
 * @Author: jeecg-boot
 * @Date:   2024-08-16
 * @Version: V1.0
 */
@Service
public class SigninMemberInforServiceImpl extends ServiceImpl<SigninMemberInforMapper, SigninMemberInfor> implements ISigninMemberInforService {

    @Resource
    private SigninMemberInforMapper mapper;
    @Resource
    private IAllocatRechargeService allocatRechargeService;
    @Resource
    private IAllocatSigninWelfareService allocatSigninWelfareService;
    @Resource
    private IFilmDramaMemberService memberService;

    @Override
    public Map<Object, Object> memberGoldCoin(SigninVo signinVo) {

        String memberId = signinVo.getMemberId();
        String sysOrgCode = signinVo.getSysOrgCode();

        SigninMemberInfor signinMemberInfor = addSigninMemberInfor(memberId);
        int totalPrice = 0;
        int exchangeRatio = 0;
        String exchange;
        String goldCoin;
        if (ObjectUtil.isNotEmpty(signinMemberInfor)) {
            totalPrice = signinMemberInfor.getCurrency();
        }
        QueryWrapper<AllocatRecharge> wrapper = new QueryWrapper<>();
        wrapper.eq("sys_org_code", sysOrgCode);
        AllocatRecharge allocatRecharge = allocatRechargeService.getOne(wrapper);
        Optional.ofNullable(allocatRecharge).orElseThrow(() -> new JeecgBootException("请确定充值设置是否配置"));
        AllocatSigninWelfare allocatSigninWelfare = allocatSigninWelfareService.signInWelfare(sysOrgCode);

        exchange = allocatSigninWelfare.getExchangeRatio() + allocatSigninWelfare.getCurrencyName() + "=1" + allocatRecharge.getCurrencyName();
        goldCoin = "我的" + allocatSigninWelfare.getCurrencyName();
        Map<Object, Object> map = new HashMap<>();

        map.put("goldCoin", goldCoin);
        map.put("totalPrice", totalPrice);//用户金币余额
        map.put("exchange", exchange);//兑换提示
        map.put("exchangeRatio", allocatSigninWelfare.getExchangeRatio());//兑换比例

        return map;
    }

    private SigninMemberInfor addSigninMemberInfor(String memberId) {

        SigninMemberInfor signinMemberInfor = selectByMemberId(memberId);
        if (ObjectUtil.isEmpty(signinMemberInfor)) {
            FilmDramaMember member = memberService.getById(memberId);
            signinMemberInfor = new SigninMemberInfor();
            signinMemberInfor.setMemberId(member.getId());
            signinMemberInfor.setMemberName(member.getMemberName());
            signinMemberInfor.setTenantId(member.getTenantId());
            signinMemberInfor.setSysOrgCode(member.getSysOrgCode());
            signinMemberInfor.setDelFlag(CommonConstant.DEL_FLAG_0);
            signinMemberInfor.setCurrency(0);
            signinMemberInfor.setTotalCurrency(0);
            mapper.insert(signinMemberInfor);
        }
        return signinMemberInfor;
    }

    @Override
    public SigninMemberInfor selectByMemberId(String memberId) {
        QueryWrapper<SigninMemberInfor> pWrapper = new QueryWrapper<>();
        pWrapper.eq("member_id", memberId);
        return mapper.selectOne(pWrapper);
    }

    @Override
    public SigninMemberInfor editSigninMemberInfor(String memberId, Integer currency) {
        SigninMemberInfor signinMemberInfor = selectByMemberId(memberId);
        Integer totalCurrency = signinMemberInfor.getTotalCurrency();
        Integer currency1 = signinMemberInfor.getCurrency();

        if (currency == null) {
            currency = 0;
        }

        totalCurrency = totalCurrency + currency;
        currency1 = currency + currency1;

        signinMemberInfor.setCurrency(currency1);
        signinMemberInfor.setTotalCurrency(totalCurrency);
        mapper.updateById(signinMemberInfor);
        return signinMemberInfor;
    }

    @Override
    public void signinMemberInforEdit(SigninVo signinVo) {
        SigninMemberInfor signinMemberInfor = selectByMemberId(signinVo.getMemberId());
        signinMemberInfor.setRealName(signinVo.getRealName());
        signinMemberInfor.setPhone(signinVo.getPhone());
        signinMemberInfor.setArea(signinVo.getArea());
        signinMemberInfor.setAddress(signinVo.getAddress());
        mapper.updateById(signinMemberInfor);
    }

    @Override
    public void signinExchange(SigninMemberInfor signinMemberInfor) {
        mapper.updateById(signinMemberInfor);
    }
}
