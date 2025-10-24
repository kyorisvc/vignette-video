package org.jeecg.modules.basics.controller;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.aspect.annotation.AutoLog;
import org.jeecg.modules.basics.allocat.entity.AllocatFunction;
import org.jeecg.modules.basics.allocat.entity.AllocatProtocol;
import org.jeecg.modules.basics.allocat.entity.AllocatRecharge;
import org.jeecg.modules.basics.allocat.entity.AllocatVipEequity;
import org.jeecg.modules.basics.allocat.service.IAllocatFunctionService;
import org.jeecg.modules.basics.allocat.service.IAllocatProtocolService;
import org.jeecg.modules.basics.allocat.service.IAllocatRechargeService;
import org.jeecg.modules.basics.allocat.service.IAllocatVipEequityService;
import org.jeecg.modules.basics.common.constant.DramaStatusConstant;
import org.jeecg.modules.basics.film.entity.FilmDlassify;
import org.jeecg.modules.basics.film.service.IFilmDlassifyService;
import org.jeecg.modules.basics.member.entity.FilmDramaMember;
import org.jeecg.modules.basics.member.service.IFilmDramaMemberService;
import org.jeecg.modules.basics.member.vo.FilmDramaMemberVo;
import org.jeecg.modules.basics.order.entity.OrderAccountRecharge;
import org.jeecg.modules.basics.order.entity.OrderPayRecharge;
import org.jeecg.modules.basics.order.entity.OrderVipRecharge;
import org.jeecg.modules.basics.order.service.IOrderAccountRechargeService;
import org.jeecg.modules.basics.order.service.IOrderPayRechargeService;
import org.jeecg.modules.basics.order.service.IOrderVipRechargeService;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.List;

@Slf4j
@Api(tags = "基础API")
@RestController
@RequestMapping("/wxApi")
public class BasicsApiController {

    @Resource
    private IFilmDramaMemberService filmDramaMemberService;
    @Resource
    private IFilmDlassifyService filmDlassifyService;
    @Resource
    private IOrderVipRechargeService orderVipRechargeService;
    @Resource
    private IOrderAccountRechargeService orderAccountRechargeService;
    @Resource
    private IOrderPayRechargeService orderPayRechargeService;
    @Resource
    private IAllocatFunctionService allocatFunctionService;
    @Resource
    private IAllocatProtocolService allocatProtocolService;
    @Resource
    private IAllocatRechargeService allocatRechargeService;
    @Resource
    private IAllocatVipEequityService vipEequityService;


    /*============================================获取会员信息小程序接口==================================================*/
    @AutoLog(value = "基础API-会员信息查询")
    @ApiOperation(value = "基础API-会员信息查询", notes = "基础API-会员信息查询")
    @GetMapping(value = "/filmDramaMember")
    public Result<?> filmDramaMember(String memberId) {
        FilmDramaMemberVo filmDramaMember = filmDramaMemberService.filmDramaMember(memberId);
        return Result.OK(filmDramaMember);
    }

    //修改扣费设置
    @AutoLog(value = "基础API-修改扣费设置")
    @ApiOperation(value = "基础API-修改扣费设置", notes = "基础API-修改扣费设置")
    @RequestMapping(value = "/filmDramaMemberEdit", method = {RequestMethod.PUT, RequestMethod.POST})
    public Result<?> filmDramaMemberEdit(@RequestBody FilmDramaMember filmDramaMember, HttpServletRequest req) {
        return Result.OK(filmDramaMemberService.updateById(filmDramaMember));
    }

    //修改扣费设置
    @AutoLog(value = "基础API-查看会员是否到期")
    @ApiOperation(value = "基础API-查看会员是否到期", notes = "基础API-查看会员是否到期")
    @GetMapping(value = "/memberOverdueState")
    public Result<?> memberOverdueState(String memberId) {
        return Result.OK(!filmDramaMemberService.memberOverdueState(memberId));
    }

    /*============================================影片分类小程序接口==================================================*/
    @AutoLog(value = "基础API-分类列表查询")
    @ApiOperation(value = "基础API-分类列表查询", notes = "基础API-分类列表查询")
    @GetMapping(value = "/filmDlassifyList")
    public Result<?> filmDlassifyList(FilmDlassify filmDlassify) {
        // 这儿的查询都是查询正常显示的分类
        filmDlassify.setClassifyStatus(DramaStatusConstant.STATUS_NORMAL);
        List<FilmDlassify> list = filmDlassifyService.listFilmDlassify(filmDlassify);
        return Result.OK(list);
    }

    /*============================================会员订单小程序接口==================================================*/
    //查询充值VIP订单列表接口
    @Transactional
    @AutoLog(value = "基础API-充值VIP订单列表")
    @ApiOperation(value = "基础API-充值VIP订单列表", notes = "基础API-充值VIP订单列表")
    @GetMapping(value = "/orderVipRechargeList")
    public Result<?> orderVipRechargeList(String memberId) {
        List<OrderVipRecharge> list = orderVipRechargeService.orderVipRechargeList(memberId);
        return Result.OK(list);
    }

    //查询充值余额订单列表接口
    @Transactional
    @AutoLog(value = "基础API-充值余额订单列表")
    @ApiOperation(value = "基础API-充值余额订单列表", notes = "基础API-充值余额订单列表")
    @GetMapping(value = "/orderAccountRechargeList")
    public Result<?> orderAccountRechargeList(String memberId) {
        List<OrderAccountRecharge> list = orderAccountRechargeService.orderAccountRechargeList(memberId);
        return Result.OK(list);
    }

    //查询消费订单列表接口
    @AutoLog(value = "基础API-消费订单列表")
    @ApiOperation(value = "基础API-消费订单列表", notes = "基础API-消费订单列表")
    @GetMapping(value = "/orderPayRechargeList")
    public Result<?> orderPayRechargeList(String memberId) {
        List<OrderPayRecharge> list = orderPayRechargeService.orderPayRechargeList(memberId);
        return Result.OK(list);
    }

    /*============================================功能管理小程序接口==================================================*/
    @AutoLog(value = "基础API-功能管理列表")
    @ApiOperation(value = "基础API-功能管理列表", notes = "基础API-功能管理列表")
    @GetMapping(value = "/allocatFunctionList")
    public Result<?> allocatFunctionList(AllocatFunction allocatFunction) {
        List<AllocatFunction> list = allocatFunctionService.listAllocatFunction(allocatFunction);
        return Result.OK(list);
    }

    @AutoLog(value = "基础API-功能管理id查询")
    @ApiOperation(value = "基础API-功能管理id查询", notes = "基础API-功能管理id查询")
    @GetMapping(value = "/allocatFunctionById")
    public Result<?> queryById(@RequestParam(name = "id", required = true) String id) {
        AllocatFunction allocatFunction = allocatFunctionService.getById(id);
        return Result.OK(allocatFunction);
    }

    /*============================================协议管理小程序接口==================================================*/
    @AutoLog(value = "基础API-协议管理列表")
    @ApiOperation(value = "基础API-协议管理列表", notes = "基础API-协议管理列表")
    @GetMapping(value = "/allocatProtocolList")
    public Result<?> allocatProtocolList(AllocatProtocol allocatProtocol) {
        List<AllocatProtocol> list = allocatProtocolService.listAllocatProtocol(allocatProtocol);
        return Result.OK(list);
    }

    @AutoLog(value = "基础API-协议管理id查询")
    @ApiOperation(value = "基础API-协议管理id查询", notes = "基础API-协议管理id查询")
    @GetMapping(value = "/allocatProtocolById")
    public Result<?> allocatProtocolById(@RequestParam(name = "id", required = true) String id) {
        AllocatProtocol allocatProtocol = allocatProtocolService.getById(id);
        return Result.OK(allocatProtocol);
    }

    /*============================================查询充值设置==================================================*/
    @AutoLog(value = "基础API-查询充值设置")
    @ApiOperation(value = "基础API-查询充值设置", notes = "基础API-查询充值设置")
    @GetMapping(value = "/allocatRechargeList")
    public Result<?> allocatRechargeList(AllocatRecharge allocatRecharge) {
        allocatRecharge.setRechargeState("1");
        return Result.OK(allocatRechargeService.listAllocatRecharge(allocatRecharge));
    }

    /*============================================会员权益==================================================*/
    @AutoLog(value = "微信API-会员权益列表")
    @ApiOperation(value = "微信API-会员权益列表", notes = "微信API-会员权益列表")
    @GetMapping(value = "/vipEequityList")
    public Result<?> vipEequityList(AllocatVipEequity allocatVipEequity) {
        List<AllocatVipEequity> list = vipEequityService.listAllVipEequity(allocatVipEequity);
        return Result.OK(list);
    }

}
