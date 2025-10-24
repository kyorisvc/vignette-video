package org.jeecg.modules.basics.member.service.impl;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.jeecg.common.config.TenantContext;
import org.jeecg.common.constant.CommonConstant;
import org.jeecg.common.exception.JeecgBootException;
import org.jeecg.common.system.api.ISysBaseAPI;
import org.jeecg.common.util.oConvertUtils;
import org.jeecg.modules.basics.allocat.entity.AllocatMember;
import org.jeecg.modules.basics.allocat.entity.AllocatRecharge;
import org.jeecg.modules.basics.allocat.service.IAllocatMemberService;
import org.jeecg.modules.basics.allocat.service.IAllocatRechargeService;
import org.jeecg.modules.basics.allocat.util.ObtainUserUtils;
import org.jeecg.modules.basics.common.constant.Constant;
import org.jeecg.modules.basics.member.entity.FilmDramaMember;
import org.jeecg.modules.basics.member.enums.FilmDramaMemberStatusEnum;
import org.jeecg.modules.basics.member.mapper.FilmDramaMemberMapper;
import org.jeecg.modules.basics.member.service.IFilmDramaMemberService;
import org.jeecg.modules.basics.member.util.MemberIDUtils;
import org.jeecg.modules.basics.member.vo.FilmDramaMemberVo;
import org.jeecg.modules.basics.order.constant.OrderConstant;
import org.jeecg.modules.basics.order.util.OrderUtils;
import org.jeecg.modules.basics.order.vo.OrderRechargeVo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Optional;

/**
 * @Description: 会员管理表
 * @Author: jeecg-boot
 * @Date: 2024-04-30
 * @Version: V1.0
 */
@Service
public class FilmDramaMemberServiceImpl extends ServiceImpl<FilmDramaMemberMapper, FilmDramaMember> implements IFilmDramaMemberService {

    @Resource
    private FilmDramaMemberMapper filmDramaMemberMapper;
    @Resource
    private IAllocatMemberService allocatMemberService;
    @Resource
    private IAllocatRechargeService allocatRechargeService;

    @Resource
    private ISysBaseAPI sysBaseAPI;

    @Override
    public List<FilmDramaMember> listFilmDramaMember(FilmDramaMember filmDramaMember) {
        filmDramaMember.setSysOrgCode(ObtainUserUtils.getUser().getOrgCode());
        return filmDramaMemberMapper.listFilmDramaMember(filmDramaMember);
    }

    @Override
    public void delFilmDramaMemberById(String id) {
        filmDramaMemberMapper.delFilmDramaMemberById(id);
    }

    @Override
    public void delFilmDramaMemberByIds(List<String> asList) {
        filmDramaMemberMapper.delFilmDramaMemberByIds(asList);
    }


    //新增会员信息
    @Override
    public FilmDramaMember addMember(Integer tenantId, String sysOrgCode,
                                      String openid, String sessionKey, String logonType){

        TenantContext.setTenant(String.valueOf(tenantId));
        FilmDramaMemberVo filmDramaMemberVo = new FilmDramaMemberVo();
        filmDramaMemberVo.setSysOrgCode(sysOrgCode);
        filmDramaMemberVo.setTenantId(tenantId);
        filmDramaMemberVo.setWeixinOpenid(openid);
        FilmDramaMemberVo member = filmDramaMemberMapper.selectFilmDramaMemberVo(filmDramaMemberVo);
        //没有会员信息 创建会员信息
        if (oConvertUtils.isEmpty(member)) {
            member = new FilmDramaMemberVo();
            member.setCreateTime(new Date());
            member.setRegisterTime(new Date());
            member.setMemberStatus(FilmDramaMemberStatusEnum.START.getValue());
            member.setDelFlag(CommonConstant.DEL_FLAG_0);
            // 生成会员ID和会员名称
            int memberID = MemberIDUtils.getMemberID();
            member.setMemberId(memberID);
            member.setMemberName(MemberIDUtils.getMemberName(memberID));
            member.setWeixinOpenid(openid);
            member.setSessionKey(sessionKey);
            member.setLogonType(logonType);
            member.setSysOrgCode(sysOrgCode);
            member.setTenantId(tenantId);
            member.setRenewStatus(OrderConstant.RENEW_STATUS_G);
            this.save(member);
        }
        return member;
    }

    @Override
    public FilmDramaMember memberAccountNumberAdd(String sysOrgCode, String accountNumber) {

        Optional.ofNullable(sysOrgCode).orElseThrow(() -> new JeecgBootException("请传入部门编号，字段名：sysOrgCode!"));
        Optional.ofNullable(accountNumber).orElseThrow(() -> new JeecgBootException("请传入登录账号，字段名：accountNumber!"));

        List<JSONObject> jsonObjects = sysBaseAPI.queryDepartsByOrgcodes(sysOrgCode);
        Integer tenantId = (Integer) jsonObjects.get(0).get("tenantId");
        TenantContext.setTenant(String.valueOf(tenantId));
        FilmDramaMemberVo filmDramaMemberVo = new FilmDramaMemberVo();
        filmDramaMemberVo.setSysOrgCode(sysOrgCode);
        filmDramaMemberVo.setAccountNumber(accountNumber);
        filmDramaMemberVo.setTenantId(tenantId);
        FilmDramaMemberVo member = filmDramaMemberMapper.selectFilmDramaMemberVo(filmDramaMemberVo);
        //没有会员信息 创建会员信息
        if (oConvertUtils.isEmpty(member)) {
            member = new FilmDramaMemberVo();
            member.setCreateTime(new Date());
            member.setRegisterTime(new Date());
            member.setMemberStatus(FilmDramaMemberStatusEnum.START.getValue());
            member.setDelFlag(CommonConstant.DEL_FLAG_0);
            // 生成会员ID和会员名称
            int memberID = MemberIDUtils.getMemberID();
            member.setMemberId(memberID);
            member.setMemberName(MemberIDUtils.getMemberName(memberID));
            member.setAccountNumber(accountNumber);
            member.setLogonType("账号登录");
            member.setSysOrgCode(sysOrgCode);
            member.setTenantId(tenantId);
            member.setRenewStatus(OrderConstant.RENEW_STATUS_G);
            this.save(member);
        }
        return member;
    }

    @Override
    public void changeMemberStatus(String id) {
        Optional.ofNullable(id).orElseThrow(() -> new JeecgBootException("请指定修改会员"));
        QueryWrapper<FilmDramaMember> wrapper = new QueryWrapper<>();
        wrapper.eq("id", id);
        FilmDramaMember data = Optional.ofNullable(filmDramaMemberMapper.selectOne(wrapper)).orElseThrow(() -> new JeecgBootException("找不到数据"));
        if (StrUtil.equals(data.getMemberStatus(), FilmDramaMemberStatusEnum.START.getValue())) {
            data.setMemberStatus(FilmDramaMemberStatusEnum.STOP.getValue());
        } else {
            data.setMemberStatus(FilmDramaMemberStatusEnum.START.getValue());
        }
        filmDramaMemberMapper.updateById(data);
    }

    @Override
    public void editDramaMember(OrderRechargeVo orderRechargeVo) {
        FilmDramaMember member = filmDramaMemberMapper.selectById(orderRechargeVo.getMemberId());
        if (Constant.PAY_ORDER_FORM_VIP.equals(orderRechargeVo.getEditType())) {
            Date expireTime = OrderUtils.getExpireTime(orderRechargeVo.getPackageType(), orderRechargeVo.getPackageDuration(), member.getExpireTime());
            member.setExpireTime(expireTime);
        } else if (Constant.PAY_ORDER_FORM_XLB.equals(orderRechargeVo.getEditType())) {
            BigDecimal totalBalance = member.getTotalBalance().add(orderRechargeVo.getPurchaseQuantity()).add(orderRechargeVo.getGiftQuantity());
            BigDecimal unrealBalance = member.getUnrealBalance().add(orderRechargeVo.getPurchaseQuantity());
            BigDecimal giftsBalance = member.getGiftsBalance().add(orderRechargeVo.getGiftQuantity());
            BigDecimal accumulatedRecharge = member.getAccumulatedRecharge().add(orderRechargeVo.getUnrealMoney());
            BigDecimal accumulatedUnreal = member.getAccumulatedUnreal().add(orderRechargeVo.getPurchaseQuantity());
            BigDecimal accumulatedGifts = member.getAccumulatedGifts().add(orderRechargeVo.getGiftQuantity());
            member.setTotalBalance(totalBalance);
            member.setUnrealBalance(unrealBalance);
            member.setGiftsBalance(giftsBalance);
            member.setAccumulatedRecharge(accumulatedRecharge);
            member.setAccumulatedUnreal(accumulatedUnreal);
            member.setAccumulatedGifts(accumulatedGifts);
        }
        filmDramaMemberMapper.updateById(member);
    }

    //根据会员id查询会员判断会员是否到期或不是会员
    @Override
    public Boolean memberOverdueState(String memberId) {
        try {
            FilmDramaMember filmDramaMember = filmDramaMemberMapper.selectById(memberId);//查询会员信息
            if (oConvertUtils.isNotEmpty(filmDramaMember.getExpireTime())) {
                return filmDramaMember.getExpireTime().compareTo(new Date()) >= 0;
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public FilmDramaMemberVo filmDramaMember(String memberId) {
        FilmDramaMemberVo filmDramaMemberVo = new FilmDramaMemberVo();
        filmDramaMemberVo.setId(memberId);
        FilmDramaMemberVo member = filmDramaMemberMapper.selectFilmDramaMemberVo(filmDramaMemberVo);
        if (ObjectUtil.isNotEmpty(member)) {
            String activate = "未开通";
            boolean rechargeVal = false;
            String backgLogo = null;
            // 获取会员配置信息
            QueryWrapper<AllocatMember> queryWrapper = new QueryWrapper<>();
            queryWrapper.eq("sys_org_code", member.getSysOrgCode())
                    .eq("tenant_id", member.getTenantId())
                    .eq("sys_member_state", "1");
            AllocatMember allocatMember = allocatMemberService.getOne(queryWrapper);
            if (ObjectUtil.isNotNull(allocatMember)) {
                member.setBackgRound(allocatMember.getBackgRound());//会员背景
                member.setRemarks(allocatMember.getRemarks());//引导描述
                backgLogo = allocatMember.getBackgLogo();//会员图标
                rechargeVal = true;
            }

            if (ObjectUtil.isNotNull(member)) {
                //判断会员是否成为会员或会员是否到期
                if (oConvertUtils.isNotEmpty(member.getExpireTime())){
                    if (member.getExpireTime().compareTo(new Date())>=0) {
                        member.setBackgLogo(backgLogo);//会员图标
                        activate = "已开通";
                    } else if (member.getExpireTime().compareTo(new Date()) < 0) {
                        activate = "已过期";
                    }
                }
            }

            AllocatRecharge allcoatRecharge = new AllocatRecharge();
            allcoatRecharge.setSysOrgCode(member.getSysOrgCode()).setTenantId(member.getTenantId());
            member.setCurrencyName(allocatRechargeService.getCurrencyName(allcoatRecharge));
            member.setActivate(activate);
            member.setRechargeVal(rechargeVal);

        }
        return member;
    }
}
