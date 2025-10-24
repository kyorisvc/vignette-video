package org.jeecg.modules.basics.controller;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.aspect.annotation.AutoLog;
import org.jeecg.common.exception.JeecgBootException;
import org.jeecg.modules.basics.allocat.service.IAllocatSigninWelfareService;
import org.jeecg.modules.basics.signin.constant.SignInConstant;
import org.jeecg.modules.basics.signin.service.*;
import org.jeecg.modules.basics.vo.SigninVo;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.Map;
import java.util.Optional;

@Slf4j
@Api(tags = "签到API")
@RestController
@RequestMapping("/wxSignInApi")
public class WxSignInApiController {

    @Resource
    private IAllocatSigninWelfareService allocatSigninWelfareService;
    @Resource
    private ISigninMemberInforService signinMemberInforService;
    @Resource
    private ISigninManageService signinManageService;
    @Resource
    private ISigninTaskService signinTaskService;
    @Resource
    private ISigninWelfareService signinWelfareService;
    @Resource
    private ISigninCurrencyExchangeService signinCurrencyExchangeService;
    @Resource
    private ISigninGoodsService signinGoodsService;
    @Resource
    private ISigninGoodsExchangeService signinGoodsExchangeService;


    /*============================================签到管理接口==================================================*/

    @AutoLog(value = "微信API-我的金币")
    @ApiOperation(value = "微信API-我的金币", notes = "微信API-我的金币")
    @GetMapping(value = "/memberGoldCoin")
    public Result<?> memberGoldCoin(SigninVo signinVo) {
        Map<Object, Object> map = signinMemberInforService.memberGoldCoin(signinVo);
        return Result.OK(map);
    }

    @AutoLog(value = "微信API-修改我的信息")
    @ApiOperation(value = "微信API-修改我的信息", notes = "微信API-修改我的信息")
    @PostMapping(value = "/signinMemberInforEdit")
    public Result<?> signinMemberInforEdit(@RequestBody SigninVo signinVo) {
        signinMemberInforService.signinMemberInforEdit(signinVo);
        return Result.OK();
    }

    @AutoLog(value = "微信API-余额兑换")
    @ApiOperation(value = "微信API-余额兑换", notes = "微信API-余额兑换")
    @PostMapping(value = "/signinExchange")
    public Result<?> signinExchange(@RequestBody SigninVo signinVo) throws Exception {
        signinCurrencyExchangeService.signinExchange(signinVo);
        return Result.OK();
    }


    @AutoLog(value = "微信API-签到福利配置")
    @ApiOperation(value = "微信API-签到福利配置", notes = "微信API-签到福利配置")
    @GetMapping(value = "/signInWelfare")
    public Result<?> signInWelfare(String sysOrgCode) {
        return Result.OK(allocatSigninWelfareService.signInWelfare(sysOrgCode));
    }

    @AutoLog(value = "微信API-签到列表")
    @ApiOperation(value = "微信API-签到列表", notes = "微信API-签到列表")
    @GetMapping(value = "/signinManageList")
    public Result<?> signinManageList(SigninVo signinVo) {
        return Result.OK(signinManageService.signinManage(signinVo));
    }

    @AutoLog(value = "微信API-签到")
    @ApiOperation(value = "微信API-签到", notes = "微信API-签到")
    @GetMapping(value = "/addSigninWelfare")
    public Result<?> addSigninWelfare(SigninVo signinVo) throws Exception {
        signinVo.setTaskKey(SignInConstant.SIGN_IN_TASK_KEY_QD);
        signinWelfareService.addSigninWelfare(signinVo);
        return Result.OK();
    }

    @AutoLog(value = "微信API-签到任务列表")
    @ApiOperation(value = "微信API-签到任务列表", notes = "微信API-签到任务列表")
    @GetMapping(value = "/signinTaskList")
    public Result<?> signinTaskList(SigninVo signinVo) {
        Optional.ofNullable(signinVo.getOwningPlatform()).orElseThrow(() -> new JeecgBootException("请传入任务所属平台"));
        Optional.ofNullable(signinVo.getSysOrgCode()).orElseThrow(() -> new JeecgBootException("请传入报名编号"));
        Optional.ofNullable(signinVo.getMemberId()).orElseThrow(() -> new JeecgBootException("请传入会员id"));
        return Result.OK(signinTaskService.signinTask(signinVo));
    }

    @AutoLog(value = "微信API-任务完成领取")
    @ApiOperation(value = "微信API-任务完成领取", notes = "微信API-任务完成领取")
    @GetMapping(value = "/newSignInWelfare")
    public Result<?> newSignInWelfare(SigninVo signinVo) throws Exception {
        signinWelfareService.addSigninWelfare(signinVo);
        return Result.OK();
    }

    @AutoLog(value = "微信API-福利记录列表")
    @ApiOperation(value = "微信API-福利记录列表", notes = "微信API-福利记录列表")
    @GetMapping(value = "/signInWelfareList")
    public Result<?> signInWelfareList(SigninVo signinVo) {
        return Result.OK(signinWelfareService.signInWelfareList(signinVo));
    }

    @AutoLog(value = "微信API-币值兑换记录列表")
    @ApiOperation(value = "微信API-币值兑换记录列表", notes = "微信API-币值兑换记录列表")
    @GetMapping(value = "/signinCurrencyExchangeList")
    public Result<?> signinCurrencyExchangeList(SigninVo signinVo) {
        return Result.OK(signinCurrencyExchangeService.signinCurrencyExchangeList(signinVo));
    }

    @AutoLog(value = "微信API-商品兑换记录列表")
    @ApiOperation(value = "微信API-商品兑换记录列表", notes = "微信API-商品兑换记录列表")
    @GetMapping(value = "/signinGoodsExchangeList")
    public Result<?> signinGoodsExchangeList(SigninVo signinVo) {
        return Result.OK(signinGoodsExchangeService.signinGoodsExchangeList(signinVo));
    }

    @AutoLog(value = "微信API-商品列表")
    @ApiOperation(value = "微信API-商品列表", notes = "微信API-商品列表")
    @GetMapping(value = "/signinGoodsList")
    public Result<?> signinGoodsList(SigninVo signinVo) {
        return Result.OK(signinGoodsService.signinGoodsList(signinVo));
    }

    @AutoLog(value = "微信API-商品兑换")
    @ApiOperation(value = "微信API-商品兑换", notes = "微信API-商品兑换")
    @PostMapping(value = "/signinGoodsExchange")
    public Result<?> signinGoodsExchange(@RequestBody SigninVo signinVo) throws Exception {
        return signinGoodsExchangeService.addSigninGoodsExchange(signinVo);
    }

}
