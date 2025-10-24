package org.jeecg.modules.basics.signin.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.jeecg.common.constant.CommonConstant;
import org.jeecg.modules.basics.allocat.entity.AllocatSigninWelfare;
import org.jeecg.modules.basics.allocat.mapper.AllocatSigninWelfareMapper;
import org.jeecg.modules.basics.signin.constant.SignInConstant;
import org.jeecg.modules.basics.signin.constant.SignInEnum;
import org.jeecg.modules.basics.signin.entity.SigninManage;
import org.jeecg.modules.basics.signin.entity.SigninWelfare;
import org.jeecg.modules.basics.signin.mapper.SigninManageMapper;
import org.jeecg.modules.basics.signin.mapper.SigninWelfareMapper;
import org.jeecg.modules.basics.signin.service.ISigninManageService;
import org.jeecg.modules.basics.vo.SigninVo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @Description: 签到设置
 * @Author: jeecg-boot
 * @Date:   2024-08-16
 * @Version: V1.0
 */
@Service
public class SigninManageServiceImpl extends ServiceImpl<SigninManageMapper, SigninManage> implements ISigninManageService {

    @Resource
    private SigninManageMapper mapper;
    @Resource
    private SigninWelfareMapper signinWelfareMapper;
    @Resource
    private AllocatSigninWelfareMapper allocatSigninWelfareMapper;

    @Override
    public Map<String, Object> signinManage(SigninVo signinVo) {

        String memberId = signinVo.getMemberId();
        String sysOrgCode = signinVo.getSysOrgCode();

        Map<String, Object> map = new HashMap<>();

        //查询签到福利配置表，已方便获取已领/未领图标/金币名称
        QueryWrapper<AllocatSigninWelfare> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("sys_org_code", sysOrgCode)
                .eq("del_flag", CommonConstant.DEL_FLAG_0);
        AllocatSigninWelfare allocatSigninWelfare = allocatSigninWelfareMapper.selectOne(queryWrapper);

        //查询签到列表
        QueryWrapper<SigninManage> wrapper = new QueryWrapper<>();
        wrapper.eq("sys_org_code", sysOrgCode)
                .eq("del_flag", CommonConstant.DEL_FLAG_0)
                .orderByAsc("sort");
        List<SigninManage> list = mapper.selectList(wrapper);

        //查询昨天是否签到
        SigninWelfare signinWelfare = new SigninWelfare();
        signinWelfare.setMemberId(memberId);
        signinWelfare.setSysOrgCode(sysOrgCode);
        signinWelfare.setWelfareName(SignInEnum.getValueByKey(SignInConstant.SIGN_IN_TASK_KEY_QD));
        SigninWelfare welfare = signinWelfareMapper.getYesterdayWelfare(signinWelfare);

        String receiveYesIcon = allocatSigninWelfare.getReceiveYesIcon();
        String receiveNoIcon = allocatSigninWelfare.getReceiveNoIcon();

        String signInId = null;
        int total = 0;//连续签到获得多少金币
        int today = 0;//今天签到获得多少金币
        int receiveStatus = 1;//今天是否签到 1已签到 2未签到
        int size = list.size();
        int e = size - 1;
        String id = list.get(e).getId();//最后一条签到信息得id，用于判断昨天签到id是否是最后一条签到id

        //判断昨天是否签到且不是最后一天
        if (ObjectUtil.isNotEmpty(welfare) && !welfare.getSignInId().equals(id)) {
            String sid = welfare.getSignInId();
            int l = size;
            for (int i = 0; i < list.size(); i++) {
                total = total + list.get(i).getCurrencyQuantity();
                if (sid.equals(list.get(i).getId())) {
                    l = i + 1;
                }
                if (i > l) {
                    list.get(i).setIcon(receiveNoIcon);//未领图标
                    list.get(i).setReceive(list.get(i).getSignInName());//签到标题
                } else if (i == l) {
                    today = list.get(i).getCurrencyQuantity();
                    //查询今天是否已签到
                    SigninWelfare todayWelfare = signinWelfareMapper.getTodayWelfare(signinWelfare);
                    if (ObjectUtil.isNotEmpty(todayWelfare)) {
                        list.get(i).setIcon(receiveYesIcon);//已领图标
                        list.get(i).setReceive("已领");//已领
                    } else {
                        list.get(i).setIcon(receiveNoIcon);//未领图标
                        list.get(i).setReceive("今天");//今天
                        receiveStatus = 2;
                        signInId = list.get(i).getId();
                    }
                } else{
                    list.get(i).setIcon(receiveYesIcon);//已领图标
                    list.get(i).setReceive("已领");//已领
                }
            }
        } else {
            //昨天未签到 重新从第一天签到
            //昨天是最后一天 重新循环 从第一天开始签到
            for (int i = 0; i < list.size(); i++) {
                total = total + list.get(i).getCurrencyQuantity();
                if (i==0){
                    today = list.get(i).getCurrencyQuantity();
                    //查询今天是否已签到
                    SigninWelfare todayWelfare = signinWelfareMapper.getTodayWelfare(signinWelfare);
                    if (ObjectUtil.isNotEmpty(todayWelfare)) {
                        list.get(0).setIcon(receiveYesIcon);//已领图标
                        list.get(0).setReceive("已领");//已领
                    } else {
                        list.get(i).setIcon(receiveNoIcon);//未领图标
                        list.get(i).setReceive("今天");//今天
                        receiveStatus = 2;
                        signInId = list.get(i).getId();
                    }
                } else {
                    list.get(i).setIcon(receiveNoIcon);//未领图标
                    list.get(i).setReceive(list.get(i).getSignInName());//签到标题
                }

            }
        }
        map.put("list", list);
        map.put("total", total);
        map.put("today", today);
        map.put("currencyName", allocatSigninWelfare.getCurrencyName());
        map.put("receiveStatus", receiveStatus);
        map.put("signInId", signInId);
        return map;
    }


}
