package org.jeecg.modules.basics.signin.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.jeecg.common.constant.CommonConstant;
import org.jeecg.modules.basics.signin.constant.SignInEnum;
import org.jeecg.modules.basics.signin.entity.SigninManage;
import org.jeecg.modules.basics.signin.entity.SigninMemberInfor;
import org.jeecg.modules.basics.signin.mapper.SigninWelfareMapper;
import org.jeecg.modules.basics.signin.service.ISigninManageService;
import org.jeecg.modules.basics.signin.service.ISigninMemberInforService;
import org.jeecg.modules.basics.signin.constant.SignInConstant;
import org.jeecg.modules.basics.signin.entity.SigninTask;
import org.jeecg.modules.basics.signin.entity.SigninWelfare;
import org.jeecg.modules.basics.signin.service.ISigninTaskService;
import org.jeecg.modules.basics.signin.service.ISigninWelfareService;
import org.jeecg.modules.basics.vo.SigninVo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

/**
 * @Description: 领取记录
 * @Author: jeecg-boot
 * @Date:   2024-08-16
 * @Version: V1.0
 */
@Service
public class SigninWelfareServiceImpl extends ServiceImpl<SigninWelfareMapper, SigninWelfare> implements ISigninWelfareService {

    @Resource
    private SigninWelfareMapper mapper;
    @Resource
    private ISigninMemberInforService signinMemberInforService;
    @Resource
    private ISigninTaskService signinTaskService;
    @Resource
    private ISigninManageService signinManageService;


    @Override
    public void addSigninWelfare(SigninVo signinVo) throws Exception {
        String valueByKey = SignInEnum.getValueByKey(signinVo.getTaskKey());
        String signInId = signinVo.getSignInId();
        Integer currency = 0;
        if (signinVo.getTaskKey().equals(SignInConstant.SIGN_IN_TASK_KEY_QD)) {
            SigninManage signinManage = signinManageService.getById(signInId);
            currency = signinManage.getCurrencyQuantity();
        } else {
            SigninTask signinTask = signinTaskService.signinTask(signinVo).get(0);
            Integer taskCeiling = signinTask.getTaskCeiling();//任务上限
            Integer ledFrequency = signinTask.getLedFrequency();//今日领取
            if (ledFrequency >= taskCeiling) {
                throw new Exception(signinTask.getTaskName() + "今日领取已达上限。");
            }
            currency = signinTask.getCurrencyQuantity();
        }
        SigninWelfare signinWelfare = new SigninWelfare();
        signinWelfare.setMemberId(signinVo.getMemberId());
        signinWelfare.setSysOrgCode(signinVo.getSysOrgCode());
        signinWelfare.setSignInId(signinVo.getSignInId());
        signinWelfare.setCurrencyQuantity(currency);
        signinWelfare.setWelfareName(valueByKey);
        signinWelfare.setTaskKey(signinVo.getTaskKey());
        signinWelfare.setDelFlag(CommonConstant.DEL_FLAG_0);
        signinWelfare.setWelfareTime(new Date());

        SigninMemberInfor memberInfor = signinMemberInforService.editSigninMemberInfor(signinVo.getMemberId(), currency);
        signinWelfare.setTenantId(memberInfor.getTenantId());
        signinWelfare.setMemberName(memberInfor.getMemberName());

        mapper.insert(signinWelfare);
    }

    @Override
    public List<SigninWelfare> signInWelfareList(SigninVo signinVo) {

        String sysOrgCode = signinVo.getSysOrgCode();
        String memberId = signinVo.getMemberId();

        QueryWrapper<SigninWelfare> pWrapper = new QueryWrapper<>();
        pWrapper.eq("member_id", memberId)
                .eq("sys_org_code", sysOrgCode)
                .orderByDesc("welfare_time");
        return mapper.selectList(pWrapper);
    }
}
