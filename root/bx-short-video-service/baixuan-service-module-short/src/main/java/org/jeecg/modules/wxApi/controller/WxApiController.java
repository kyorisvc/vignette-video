package org.jeecg.modules.wxApi.controller;

import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.aspect.annotation.AutoLog;
import org.jeecg.common.config.TenantContext;
import org.jeecg.common.constant.CommonConstant;
import org.jeecg.common.exception.JeecgBootException;
import org.jeecg.common.util.oConvertUtils;
import org.jeecg.modules.basics.allocat.entity.AllocatRechargePackage;
import org.jeecg.modules.basics.allocat.entity.AllocatVipPackage;
import org.jeecg.modules.basics.allocat.service.IAllocatRechargePackageService;
import org.jeecg.modules.basics.allocat.service.IAllocatVipPackageService;
import org.jeecg.modules.basics.allocat.util.propUtil.PropApi;
import org.jeecg.modules.basics.allocat.util.propUtil.PropPaySinUtils;
import org.jeecg.modules.basics.allocat.vo.PaopBodyVo;
import org.jeecg.modules.basics.common.constant.Constant;
import org.jeecg.modules.basics.common.constant.DramaStatusConstant;
import org.jeecg.modules.basics.common.util.AESUtil;
import org.jeecg.modules.basics.common.util.WeChatClient;
import org.jeecg.modules.basics.common.vo.MeiziPlayLinkVo;
import org.jeecg.modules.basics.member.entity.FilmDramaMember;
import org.jeecg.modules.basics.member.service.IFilmDramaMemberService;
import org.jeecg.modules.basics.member.vo.FilmDramaMemberVo;
import org.jeecg.modules.basics.order.constant.OrderConstant;
import org.jeecg.modules.basics.order.entity.OrderAccountRecharge;
import org.jeecg.modules.basics.order.entity.OrderPayRecharge;
import org.jeecg.modules.basics.order.entity.OrderVipRecharge;
import org.jeecg.modules.basics.order.service.IOrderAccountRechargeService;
import org.jeecg.modules.basics.order.service.IOrderPayRechargeService;
import org.jeecg.modules.basics.order.service.IOrderVipRechargeService;
import org.jeecg.modules.basics.vo.WxDramaSeriesSecondVo;
import org.jeecg.modules.wxApi.allocat.entity.AllocatOfficialAccount;
import org.jeecg.modules.wxApi.allocat.entity.AllocatProgram;
import org.jeecg.modules.basics.allocat.entity.AllocatVirtualPayment;
import org.jeecg.modules.wxApi.allocat.entity.AllocatWxPayment;
import org.jeecg.modules.wxApi.allocat.service.IAllocatOfficialAccountService;
import org.jeecg.modules.wxApi.allocat.service.IAllocatProgramService;
import org.jeecg.modules.basics.allocat.service.IAllocatVirtualPaymentService;
import org.jeecg.modules.wxApi.allocat.service.IAllocatWxPaymentService;
import org.jeecg.modules.wxApi.controller.service.IWxApiService;
import org.jeecg.modules.wxApi.film.entity.FilmDrama;
import org.jeecg.modules.wxApi.film.entity.FilmDramaSeries;
import org.jeecg.modules.wxApi.film.service.*;
import org.jeecg.modules.wxApi.film.vo.DramaSeriesVo;
import org.jeecg.modules.wxApi.film.vo.FilmDramaVo;
import org.jeecg.modules.wxApi.film.vo.WxDramaSeriesVo;
import org.jeecg.modules.wxApi.util.AppletPayUtil;
import org.jeecg.modules.wxApi.util.PayUtils;
import org.jeecg.modules.wxApi.util.weixin.sdk.HttpKit;
import org.jeecg.modules.wxApi.util.weixin.sdk.PaymentKit;
import org.jeecg.modules.wxApi.util.weixin.sdk.WXPayUtil;
import org.jeecg.modules.wxApi.vo.*;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;

/**
 * @Description: 微信小程序接口
 * @Author: jeecg-boot
 * @Date: 2024-05-02
 * @Version: V1.0
 */
@Slf4j
@Api(tags = "微信API")
@RestController
@RequestMapping("/wxApi")
public class WxApiController {

    @Resource
    private IWxApiService wxApiService;
    @Resource
    private IFilmDramaService filmDramaService;
    @Resource
    private IFilmDramaSeriesService filmDramaSeriesService;
    @Resource
    private IFilmDramaSeriesSecondService filmDramaSeriesSecondService;
    @Resource
    private IFilmDramaMemberService filmDramaMemberService;
    @Resource
    private IFilmViewHistoryService filmViewHistoryService;
    @Resource
    private IFilmLikeCollectService filmLikeCollectService;
    @Resource
    private IOrderVipRechargeService orderVipRechargeService;
    @Resource
    private IOrderAccountRechargeService orderAccountRechargeService;
    @Resource
    private IOrderPayRechargeService orderPayRechargeService;
    @Resource
    private IAllocatProgramService allocatProgramService;
    @Resource
    private IAllocatWxPaymentService allocatWxPaymentService;
    @Resource
    private IAllocatVipPackageService vipPackageService;
    @Resource
    private IAllocatRechargePackageService rechargePackageService;
    @Resource
    private IAllocatVirtualPaymentService allocatVirtualPaymentService;
    @Resource
    private IAllocatOfficialAccountService allocatOfficialAccountService;



    /*============================================获取会员信息小程序接口==================================================*/
    //微信后台授权登录
    @Transactional
    @AutoLog(value = "微信API-会员信息新增")
    @ApiOperation(value = "微信API-会员信息新增", notes = "微信API-会员信息新增")
    @GetMapping(value = "/filmDramaMemberAdd")
    public Result<?> filmDramaMemberAdd(DramaMemberVo dramaMemberVo) throws Exception {
        FilmDramaMember filmDramaMember = wxApiService.filmDramaMemberAdd(dramaMemberVo);
        return Result.OK(filmDramaMember);
    }

    //账号登录
    @Transactional
    @AutoLog(value = "微信API-会员信息新增-账号")
    @ApiOperation(value = "微信API-会员信息新增-账号", notes = "微信API-会员信息新增-账号")
    @GetMapping(value = "/memberAccountNumberAdd")
    public Result<?> memberAccountNumberAdd(DramaMemberVo dramaMemberVo) {
        String sysOrgCode = dramaMemberVo.getSysOrgCode();
        String accountNumber = dramaMemberVo.getAccountNumber();
        return Result.OK(filmDramaMemberService.memberAccountNumberAdd(sysOrgCode, accountNumber));
    }

    /*============================================影片剧目小程序接口==================================================*/
    @ApiOperation(value = "微信API-剧目列表查询", notes = "微信API-剧目列表查询")
    @GetMapping(value = "/filmDramaList")
    public Result<?> filmDramaList(FilmDramaVo filmDrama) {
        filmDrama.setDramaStatus(CommonConstant.STATUS_1);
//        filmDrama.setAuditingStatus(DramaStatusConstant.AUDITING_STATUS_2);
        filmDrama.setDramaAuthTimeEnd(String.valueOf(LocalDate.now()));
        List<FilmDramaVo> list = filmDramaService.wxFilmDramaList(filmDrama);
        return Result.OK(list);
    }

    @ApiOperation(value = "微信API-根据剧目ID查询剧目", notes = "微信API-根据剧目ID查询剧目")
    @GetMapping(value = "/filmDramaById")
    public Result<?> filmDramaById(@RequestParam(name = "dramaId") String dramaId) {
        QueryWrapper<FilmDrama> dramaWrapper = new QueryWrapper<FilmDrama>();
        dramaWrapper.eq("drama_id", dramaId);
        return Result.OK(filmDramaService.getOne(dramaWrapper));
    }

    @ApiOperation(value = "微信API-精选剧集列表", notes = "微信API-精选剧集列表")
    @GetMapping(value = "/handpickList")
    public Result<?> handpickList(@RequestParam("pageNo") Integer pageNo,
                                  @RequestParam("pageSize") Integer pageSize,
                                  @RequestParam("sysOrgCode") String sysOrgCode) {
        return Result.OK(filmDramaService.handpickList(pageNo, pageSize, sysOrgCode));
    }

    @ApiOperation(value = "微信API-精选剧集列表_APP", notes = "微信API-精选剧集列表_APP")
    @GetMapping(value = "/handpickListApp")
    public Result<?> handpickListApp(@RequestParam("pageNo") Integer pageNo,
                                     @RequestParam("pageSize") Integer pageSize,
                                     @RequestParam("sysOrgCode") String sysOrgCode) {
        return Result.OK(filmDramaService.handpickListApp(pageNo, pageSize, sysOrgCode));
    }

    /*============================================影片剧集小程序接口==================================================*/
    //查询剧集列表接口
    @Transactional
    @AutoLog(value = "微信API-剧集列表")
    @ApiOperation(value = "微信API-剧集列表", notes = "微信API-剧集列表")
    @GetMapping(value = "/filmDramaSeriesList")
    public Result<?> filmDramaSeriesList(RechargeVo rechargeVo) {
        List<FilmDramaSeries> list = filmDramaSeriesService.selectByDramaId(rechargeVo.getDramaId());

        QueryWrapper<FilmDrama> dramaWrapper = new QueryWrapper<FilmDrama>();
        dramaWrapper.eq("drama_id", rechargeVo.getDramaId());
        FilmDrama filmDrama = filmDramaService.getOne(dramaWrapper);

        if (list.size() > 0) {
            for (FilmDramaSeries filmDramaSeries : list) {

                String memberId = rechargeVo.getMemberId();
                String seriesId = filmDramaSeries.getId();
                Integer dramaSeries = Integer.valueOf(filmDramaSeries.getDramaSeries());
                filmDramaSeries.setUnlockStatus(getUnlockState(filmDrama, memberId, seriesId, dramaSeries));
            }
        }
        return Result.OK(list);
    }

    //根据剧集id查询剧集免费状态（1.免费，2.广告解锁，3收费解锁）
    @Transactional
    @AutoLog(value = "微信API-根据剧集id查询剧集免费状态")
    @ApiOperation(value = "微信API-根据剧集id查询剧集免费状态", notes = "微信API-根据剧集id查询剧集免费状态")
    @GetMapping(value = "/selectByIdAndMemberId")
    public Result<?> selectByIdAndMemberId(RechargeVo rechargeVo) {
        WxDramaSeriesVo wxDramaSeriesVo = filmDramaSeriesService.selectByIdAndMemberId(rechargeVo);

        if (ObjectUtil.isNotEmpty(wxDramaSeriesVo)) {
            String memberId = rechargeVo.getMemberId();
            String seriesId = wxDramaSeriesVo.getId();
            Integer dramaSeries = Integer.valueOf(wxDramaSeriesVo.getDramaSeries());

            QueryWrapper<FilmDrama> dramaWrapper = new QueryWrapper<FilmDrama>();
            dramaWrapper.eq("drama_id", wxDramaSeriesVo.getFilmDramaId());
            FilmDrama filmDrama = filmDramaService.getOne(dramaWrapper);

            wxDramaSeriesVo.setUnlockStatus(getUnlockState(filmDrama, memberId, seriesId, dramaSeries));

            Integer collectCount = wxDramaSeriesVo.getCollectUnreal() + wxDramaSeriesVo.getCollectSecond();
            Integer likeCount = wxDramaSeriesVo.getLikeUnreal() + wxDramaSeriesVo.getLikeSecond();
            Integer playCount = wxDramaSeriesVo.getPlayUnreal() + wxDramaSeriesVo.getPlaySecond();

            wxDramaSeriesVo.setCollectTotal(Double.valueOf(collectCount) > 10000 ?
                    NumberUtil.decimalFormat("0.00", Double.valueOf(collectCount) / 10000) + "万" : String.valueOf(collectCount));
            wxDramaSeriesVo.setLikeTotal(Double.valueOf(likeCount) > 10000 ?
                    NumberUtil.decimalFormat("0.00", Double.valueOf(likeCount) / 10000) + "万" : String.valueOf(likeCount));
            wxDramaSeriesVo.setPlayTotal(Double.valueOf(playCount) > 10000 ?
                    NumberUtil.decimalFormat("0.00", Double.valueOf(playCount) / 10000) + "万" : String.valueOf(playCount));
        }
        return Result.OK(wxDramaSeriesVo);
    }

    private Integer getUnlockState(FilmDrama filmDrama, String memberId,
                                   String seriesId, Integer dramaSeries) {

        int unlockState = 1;

        QueryWrapper<OrderPayRecharge> wrapper = new QueryWrapper<OrderPayRecharge>();
        wrapper.eq("member_id", memberId)
                .eq("drama_series_id", seriesId)
                .eq("pay_status", OrderConstant.PAY_STATUS_ALREADY)
                .eq("del_flag", CommonConstant.DEL_FLAG_0);

        OrderPayRecharge recharge = orderPayRechargeService.getOne(wrapper);

        Integer dramaFreeEnd = filmDrama.getDramaFreeEnd();
        Integer unlockFreeStart = ObjectUtil.isNull(filmDrama.getUnlockFreeStart()) ? 0 : filmDrama.getUnlockFreeStart();
        Integer unlockFreeEnd = ObjectUtil.isNull(filmDrama.getUnlockFreeEnd()) ? 0 : filmDrama.getUnlockFreeEnd();
        if (!filmDramaMemberService.memberOverdueState(memberId)) {
            //返回为正数表示a1>a2, 返回为负数表示a1<a2, 返回为0表示a1==a2
            if (ObjectUtil.isNull(recharge)) {
                Integer count = orderPayRechargeService.getUnlockUpperLimit(filmDrama.getSysOrgCode(), memberId);
                if (filmDrama.getUnlockMode().equals(DramaStatusConstant.UNLOCK_MODE_GG)
                        && allocatProgramService.getUnlockUpperLimit(count, filmDrama.getSysOrgCode())) {
                    if (dramaSeries.compareTo(unlockFreeStart) >= 0 && dramaSeries.compareTo(unlockFreeEnd) <= 0) {
                        unlockState = 2;
                    } else if (dramaSeries.compareTo(unlockFreeEnd) > 0) {
                        unlockState = 3;
                    }
                } else if (dramaSeries.compareTo(dramaFreeEnd) > 0) {
                    unlockState = 3;
                }
            }
        }
        return unlockState;
    }

    //根据剧目id和剧集集数获取剧集信息
    @AutoLog(value = "微信API-获取剧集信息")
    @ApiOperation(value = "微信API-获取剧集信息", notes = "微信API-获取剧集信息")
    @GetMapping(value = "/selectFilmDramaSeries")
    public Result<?> selectFilmDramaSeries(FilmDramaSeries filmDramaSeries) {
        return Result.OK(filmDramaSeriesService.selectFilmDramaSeries(filmDramaSeries));
    }

    //获取解锁的初始区域和会员免费结束剧集（会员免费结束剧集只有未过期的会员存在）
    @Transactional
    @AutoLog(value = "微信API-剧集解锁区域")
    @ApiOperation(value = "微信API-剧集解锁区域", notes = "微信API-剧集解锁区域")
    @GetMapping(value = "/selectUnlockRegion")
    public Result<?> selectUnlockRegion(RechargeVo rechargeVo) {//剧目id 会员id 部门编码 租户ID

        QueryWrapper<AllocatProgram> pogramWrapper = new QueryWrapper<AllocatProgram>();
        pogramWrapper.likeRight("sys_org_code", rechargeVo.getSysOrgCode());
        AllocatProgram allocatProgram = allocatProgramService.getOne(pogramWrapper);//查询小程序信息

        String dramaId = rechargeVo.getDramaId();
        String srcAppId = allocatProgram.getAppId();
        String secret = allocatProgram.getAppSecret();
        String code = rechargeVo.getCode();

        ImmutableMap<String, String> wechatInfoMap = WeChatClient.getOpenidAndSessionKeyByCode(code, srcAppId, secret);
        String openId = wechatInfoMap.get("openid");
        String sessionKey = wechatInfoMap.get("sessionKey");

        QueryWrapper<FilmDrama> dramaWrapper = new QueryWrapper<FilmDrama>();
        dramaWrapper.likeRight("sys_org_code", rechargeVo.getSysOrgCode())
                .eq("del_flag", CommonConstant.DEL_FLAG_0)
                .eq("drama_id", dramaId);
        FilmDrama filmDrama = filmDramaService.getOne(dramaWrapper);
        String totalEpisodes = filmDrama.getTotalEpisodes().toString();//总剧集
        String dramaFreeStart = filmDrama.getDramaFreeStart().toString();//免费开始剧集

        String dramaFreeEnd;
        if (filmDrama.getDramaMode().equals("1")) {
            // 剧集为免费状态
            dramaFreeEnd = totalEpisodes;//免费结束剧集
        } else {
            dramaFreeEnd = filmDrama.getDramaFreeEnd().toString();//免费结束剧集
        }

        //查询消费订单 获取当前会员购买剧目的最新一条记录
        QueryWrapper<OrderPayRecharge> wrapper = new QueryWrapper<OrderPayRecharge>();
        wrapper.eq("tenant_id", rechargeVo.getTenantId())
                .likeRight("sys_org_code", rechargeVo.getSysOrgCode())
                .eq("member_id", rechargeVo.getMemberId())
                .eq("film_drama_id", rechargeVo.getDramaId())
                .eq("pay_status", OrderConstant.PAY_STATUS_ALREADY)
                .eq("del_flag", CommonConstant.DEL_FLAG_0)
                .orderByDesc("pay_time")
                .last("LIMIT 1");
        OrderPayRecharge recharge = orderPayRechargeService.getOne(wrapper);
        if (ObjectUtil.isNotNull(recharge)) {
            FilmDramaSeries filmDramaSeries = filmDramaSeriesService.getById(recharge.getDramaSeriesId());
            dramaFreeEnd = filmDramaSeries.getDramaSeries();
        }

        //不是会员或会员过期 会员免费结束剧集=免费结束剧集
        //否则会员免费剧集为总剧集
        String vipEndSerialNo = dramaFreeEnd;//会员免费结束剧集
        String unlockFreeStart = "0";//广告解锁开始剧集
        String unlockFreeEnd = "0";//广告解锁结束剧集
        boolean unlockGG = false;

        Integer count = orderPayRechargeService.getUnlockUpperLimit(rechargeVo.getSysOrgCode(), rechargeVo.getMemberId());

        if (filmDramaMemberService.memberOverdueState(rechargeVo.getMemberId())) {
            vipEndSerialNo = totalEpisodes;
        } else if (filmDrama.getUnlockMode().equals(DramaStatusConstant.UNLOCK_MODE_GG)
                && allocatProgramService.getUnlockUpperLimit(count, rechargeVo.getSysOrgCode())) {
            //当用户不是会员 且 当前剧目是广告解锁 且 广告解锁上限还没达到
            Integer a = Integer.parseInt(dramaFreeEnd);
            Integer s = filmDrama.getUnlockFreeStart();
            Integer d = filmDrama.getUnlockFreeEnd();

            //返回为正数表示a1>a2, 返回为负数表示a1<a2, 返回为0表示a1==a2
            //当免费结束剧集处于广告解锁开始剧集和广告解锁结束剧集之间时 广告解锁开始剧集=免费结束剧集；当免费结束剧集大于广告解锁结束剧集时 广告解锁开始剧集和广告解锁结束剧集=“0”；
            if (a.compareTo(s) < 0) {
                unlockFreeStart = s.toString();
                unlockFreeEnd = d.toString();
                unlockGG = true;
            } else if (a.compareTo(s) >= 0 && a.compareTo(d) <= 0) {
                unlockFreeStart = dramaFreeEnd;
                unlockFreeEnd = d.toString();
                unlockGG = true;
            }
        }

        ImmutableList<ImmutableMap<String, String>> freeList = ImmutableList.of(ImmutableMap.of(
                "start_serial_no", dramaFreeStart,
                "end_serial_no", dramaFreeEnd,
                "vip_end_serial_no", vipEndSerialNo));

        ImmutableList<ImmutableMap<String, String>> unlockList = ImmutableList.of(ImmutableMap.of(
                "start_serial_no", unlockFreeStart,
                "end_serial_no", unlockFreeEnd));

        String lockDataReq = this.lockDataReqHandler(openId, srcAppId, dramaId, dramaFreeStart, vipEndSerialNo, totalEpisodes);
        String result = AESUtil.encrypt(lockDataReq, sessionKey.substring(0, 16));

        return Result.OK(ImmutableMap.of("encryptData", result, "freeList", freeList, "unlockList", unlockList, "unlockGG", unlockGG));
    }


    public String lockDataReqHandler(String openId, String srcAppId, String dramaId,
                                     String dramaFreeStart, String vipEndSerialNo, String totalEpisodes) {
        JSONObject serialObj = new JSONObject();
        serialObj.putOpt("start_serial_no", Integer.parseInt(dramaFreeStart));
        serialObj.putOpt("end_serial_no", Integer.parseInt(vipEndSerialNo));
        serialObj.putOpt("status", 1);
        int w = Integer.parseInt(totalEpisodes);
        int e = Integer.parseInt(vipEndSerialNo);
        int q = e;
        if (e < w) {
            q = q + 1;
        }
        JSONObject serialObj2 = new JSONObject();
        serialObj2.putOpt("start_serial_no", q);
        serialObj2.putOpt("end_serial_no", Integer.parseInt(totalEpisodes));
        serialObj2.putOpt("status", 2);

        JSONArray arr = new JSONArray();
        arr.add(serialObj);
        arr.add(serialObj2);

        JSONObject json = new JSONObject();
        json.putOpt("openid", openId);
        json.putOpt("src_appid", srcAppId);
        json.putOpt("drama_id", dramaId);
        json.putOpt("serial_list", arr);
        json.putOpt("data_expire_at", (System.currentTimeMillis() + 2 * 60 * 60 * 1000) / 1000);
        return json.toString();
    }


    //播放、点赞、收藏、转发量加1或减1接口
    //@BxLimitSubmit
    @AutoLog(value = "微信API-播放、点赞、收藏、转发")
    @ApiOperation(value = "微信API-播放、点赞、收藏、转发", notes = "微信API-播放、点赞、收藏、转发")
    @RequestMapping(value = "/filmDramaSeriesSecond", method = {RequestMethod.PUT, RequestMethod.POST})
    public Result<?> filmDramaSeriesSecond(@RequestBody WxDramaSeriesSecondVo wxDramaSeriesSecondVo) {
        //根据剧目id和剧集集数查询剧集信息
        QueryWrapper<FilmDramaSeries> wrapper = new QueryWrapper<FilmDramaSeries>();
        wrapper.likeRight("sys_org_code", wxDramaSeriesSecondVo.getSysOrgCode())
                .eq("film_drama_id", wxDramaSeriesSecondVo.getDramaId())
                .eq("drama_series", wxDramaSeriesSecondVo.getDramaSeries())
                .eq("del_flag", CommonConstant.DEL_FLAG_0);
        FilmDramaSeries filmDramaSeries = filmDramaSeriesService.getOne(wrapper);

        return Result.OK(filmDramaSeriesSecondService.filmDramaSeriesSecond(filmDramaSeries, wxDramaSeriesSecondVo));
    }

    /*============================================收藏与历史小程序接口==================================================*/
    //查询收藏列表接口
    @Transactional
    @AutoLog(value = "微信API-收藏列表")
    @ApiOperation(value = "微信API-收藏列表", notes = "微信API-收藏列表")
    @GetMapping(value = "/filmLikeCollectList")
    public Result<?> filmLikeCollectList(String memberId) {
        List<ViewHistoryVo> list = filmLikeCollectService.filmLikeCollectList(memberId);
        if (list.size() > 0) {
            for (ViewHistoryVo viewHistoryVo : list) {
                viewHistoryVo.setTotalPlay(filmDramaService.getPlayTotal(viewHistoryVo.getDramaId()));
            }
        }
        return Result.OK(list);
    }

    //查询观看历史列表接口
    @Transactional
    @AutoLog(value = "微信API-观看历史列表")
    @ApiOperation(value = "微信API-观看历史列表", notes = "微信API-观看历史列表")
    @GetMapping(value = "/filmViewHistoryList")
    public Result<?> filmViewHistoryList(String memberId) {
        List<ViewHistoryVo> list = filmViewHistoryService.filmViewHistoryList(memberId);
        if (list.size() > 0) {
            for (ViewHistoryVo viewHistoryVo : list) {
                viewHistoryVo.setTotalPlay(filmDramaService.getPlayTotal(viewHistoryVo.getDramaId()));
            }
        }
        return Result.OK(list);
    }

    //收藏和取消收藏接口
    @Transactional
    @AutoLog(value = "微信API-收藏和取消收藏")
    @ApiOperation(value = "微信API-收藏和取消收藏", notes = "微信API-收藏和取消收藏")
    @RequestMapping(value = "/addOrEditLikeCollect", method = {RequestMethod.PUT, RequestMethod.POST})
    public Result<?> addOrEditLikeCollect(@RequestBody WxDramaSeriesSecondVo wxDramaSeriesSecondVo) {
        wxDramaSeriesSecondVo.setSecondType(3);
        filmLikeCollectService.addOrEditLikeCollect(wxDramaSeriesSecondVo);//添加收藏记录
        return Result.OK("操作成功!");
    }

    //删除收藏
    @Transactional
    @AutoLog(value = "微信API-删除收藏")
    @ApiOperation(value = "微信API-删除收藏", notes = "微信API-删除收藏")
    @DeleteMapping(value = "/deleteLikeCollect")
    public Result<?> deleteLikeCollect(@RequestParam(name = "ids", required = true) String ids) {
        filmLikeCollectService.deleteLikeCollect(ids);
        return Result.OK("删除成功！");
    }

    //删除历史
    @Transactional
    @AutoLog(value = "微信API-删除历史")
    @ApiOperation(value = "微信API-删除历史", notes = "微信API-删除历史")
    @DeleteMapping(value = "/deleteViewHistory")
    public Result<?> deleteViewHistory(@RequestParam(name = "ids", required = true) String ids) {
        filmViewHistoryService.deleteViewHistory(ids);
        return Result.OK("删除成功！");
    }

    /*============================================获取充值相关小程序接口==================================================*/
    //查询会员套餐列表接口
    @Transactional
    @AutoLog(value = "微信API-会员套餐列表")
    @ApiOperation(value = "微信API-会员套餐列表", notes = "微信API-会员套餐列表")
    @GetMapping(value = "/vipPackageList")
    public Result<?> vipPackageList(AllocatVipPackage allocatVipPackage) {
        allocatVipPackage.setPublishStatus(2);
        List<AllocatVipPackage> list = vipPackageService.listAllVipPackage(allocatVipPackage);
        return Result.OK(list);
    }

    @Transactional
    @AutoLog(value = "微信API-充值套餐列表")
    @ApiOperation(value = "微信API-充值套餐列表", notes = "微信API-充值套餐列表")
    @GetMapping(value = "/rechargePackageList")
    public Result<?> rechargePackageList(AllocatRechargePackage allocatRechargePackage) {
        Map<Object, Object> map = new HashMap<>();
        BigDecimal totalPrice = new BigDecimal(0);
        BigDecimal price = new BigDecimal(0);
        if (ObjectUtil.isNotNull(allocatRechargePackage.getDramaId())) {
            DramaSeriesVo dramaSeriesVo = filmDramaSeriesService.getPriceByDramaId(allocatRechargePackage.getDramaId(),
                    allocatRechargePackage.getSysOrgCode(),
                    allocatRechargePackage.getDramaSeries());
            if (ObjectUtil.isNotNull(dramaSeriesVo)) {
                totalPrice = dramaSeriesVo.getTotalPrice();
                price = dramaSeriesVo.getPrice();
            }
        }
        List<AllocatRechargePackage> list = rechargePackageService.listAllocatRechargePackage(allocatRechargePackage);
        if (list.size() > 0) {
            for (AllocatRechargePackage rechargePackage : list) {
                rechargePackage.setRechargeCoins(rechargePackage.getActualReceipt().subtract(rechargePackage.getGiftCoins()));
            }
        }
        map.put("list", list);//充值套餐集合
        map.put("totalPrice", totalPrice);//剧目总需要币
        map.put("price", price);//解锁需要币
        return Result.OK(map);
    }

    /*============================================充值会员和虚拟币小程序接口==================================================*/

    private void getWxPaymentVo(WxPaymentVo wxPaymentVo, RechargeVo rechargeVo, HttpServletRequest request) {
        String sysOrgCode = rechargeVo.getSysOrgCode();
        Integer tenantId = rechargeVo.getTenantId();
        String clientIp = AppletPayUtil.getClientIp(request);
        AllocatWxPayment allocatWxPayment = getAllocatWxPayment(sysOrgCode, tenantId);//查询微信支付配置
        FilmDramaMember filmDramaMember = filmDramaMemberService.getById(rechargeVo.getMemberId());//查询会员信息
        rechargeVo.setMemberName(filmDramaMember.getMemberName());
        wxPaymentVo.setPlatformType(rechargeVo.getPlatformType());//支付类型(1-APP支付,2-JSAPI支付,3-Native支付,4-H5支付)
        wxPaymentVo.setMerchantId(allocatWxPayment.getMerchantId());//商户号
        wxPaymentVo.setMerchantCard(allocatWxPayment.getMerchantCard());//商户证书
        wxPaymentVo.setMerchantKeyCard(allocatWxPayment.getMerchantKeyCard());//商户Key证书
        wxPaymentVo.setKey(allocatWxPayment.getApiKey());//支付apiKey
        wxPaymentVo.setNotifyUrl(allocatWxPayment.getNotifyUrl());//回调地址
        wxPaymentVo.setRedirectUrl(allocatWxPayment.getRedirectUrl());//H5跳转链接

        if (rechargeVo.getRunProgramType().equals(Constant.RUN_PROGRAM_TYPE_XCX)) {
            AllocatProgram program = new AllocatProgram();
            program.setSysOrgCode(sysOrgCode);
            program.setTenantId(tenantId);
            AllocatProgram allocatProgram = allocatProgramService.selectAllocatProgram(program);//查询微信小程序配置
            wxPaymentVo.setAppId(allocatProgram.getAppId());//AppID
            wxPaymentVo.setAppSecret(allocatProgram.getAppSecret());//AppSecret
        } else {
            QueryWrapper<AllocatOfficialAccount> pWrapper = new QueryWrapper<>();
            pWrapper.eq("sys_org_code", sysOrgCode);
            AllocatOfficialAccount officialAccount = allocatOfficialAccountService.getOne(pWrapper);
            Optional.ofNullable(officialAccount).orElseThrow(() -> new JeecgBootException("请确定微信公众号是否配置"));
            wxPaymentVo.setAppId(officialAccount.getAppId());//AppID
            wxPaymentVo.setAppSecret(officialAccount.getAppSecret());//AppSecret
        }

        wxPaymentVo.setIp(clientIp);//ip
        if (Objects.equals(wxPaymentVo.getSubOpenId(), "")) {
            wxPaymentVo.setSubOpenId(filmDramaMember.getWeixinOpenid());//用户openId
        } else {
            wxPaymentVo.setSubOpenId(rechargeVo.getOpenId());//用户openId
        }
        wxPaymentVo.setTenantId(tenantId);
        wxPaymentVo.setProductId(rechargeVo.getRechargeId());//商品ID
        wxPaymentVo.setPayMethod(rechargeVo.getPayMethod());//支付方式
    }

    private String getValue(String orderSn, String code) {
        String sysOrgCode = null;
        Integer tenantId = null;
        if (!oConvertUtils.isEmpty(code)) {
            if (Constant.PAY_ORDER_FORM_VIP.equals(code)) {
                QueryWrapper<OrderVipRecharge> pWrapper = new QueryWrapper<>();
                pWrapper.eq("order_sn", orderSn);
                OrderVipRecharge orderVipRecharge = orderVipRechargeService.getOne(pWrapper);
                sysOrgCode = orderVipRecharge.getSysOrgCode();
                tenantId = orderVipRecharge.getTenantId();
            } else if (Constant.PAY_ORDER_FORM_XLB.equals(code)) {
                QueryWrapper<OrderAccountRecharge> pWrapper = new QueryWrapper<>();
                pWrapper.eq("order_sn", orderSn);
                OrderAccountRecharge orderAccountRecharge = orderAccountRechargeService.getOne(pWrapper);
                sysOrgCode = orderAccountRecharge.getSysOrgCode();
                tenantId = orderAccountRecharge.getTenantId();
            }
        }
        TenantContext.setTenant(String.valueOf(tenantId));
        AllocatWxPayment allocatWxPayment = getAllocatWxPayment(sysOrgCode, tenantId);//查询微信支付配置
        return allocatWxPayment.getApiKey();
    }

    //充值会员
    //rechargeVo{rechargeId,//充值id; 即是套餐id
    // memberId,//会员id; tenantId,//租户ID;
    // sysOrgCode//sysOrgCode;
    // platformType//支付类型(1-APP支付,2-JSAPI支付,3-Native支付,4-H5支付;
    // PayMethod//支付方式（微信 , 支付宝）}；
    @Transactional
    @AutoLog(value = "微信API-统一支付-充值会员")
    @ApiOperation(value = "微信API-充值会员", notes = "微信API-充值会员")
    @PostMapping(value = "/rechargeVip")
    public Result<?> rechargeVip(@RequestBody RechargeVo rechargeVo, HttpServletRequest request) {
        WxPaymentVo wxPaymentVo = new WxPaymentVo();
        getWxPaymentVo(wxPaymentVo, rechargeVo, request);
        wxApiService.rechargeVip(rechargeVo, wxPaymentVo);
        OrderPayVo orderPayVo = new OrderPayVo();
        try {
            if (rechargeVo.getPayMethod().equals(OrderConstant.PAY_METHOD_WX)) {
                orderPayVo = PayUtils.wxPay(wxPaymentVo);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return Result.OK(orderPayVo);
    }

    //充值虚拟币
    //rechargeVo{rechargeId,//充值id; 即是套餐id
    // memberId,//会员id; tenantId,//租户ID;
    // sysOrgCode//sysOrgCode;
    // platformType//支付类型(1-APP支付,2-JSAPI支付,3-Native支付,4-H5支付；
    // PayMethod//支付方式（微信 , 支付宝）}；
    @Transactional
    @AutoLog(value = "微信API-统一支付-充值虚拟币")
    @ApiOperation(value = "微信API-充值虚拟币", notes = "微信API-充值虚拟币")
    @PostMapping(value = "/rechargePackage")
    public Result<?> rechargePackage(@RequestBody RechargeVo rechargeVo, HttpServletRequest request) {
        WxPaymentVo wxPaymentVo = new WxPaymentVo();
        getWxPaymentVo(wxPaymentVo, rechargeVo, request);
        wxApiService.rechargePackage(rechargeVo, wxPaymentVo);
        OrderPayVo orderPayVo = new OrderPayVo();
        try {
            if (rechargeVo.getPayMethod().equals(OrderConstant.PAY_METHOD_WX)) {
                orderPayVo = PayUtils.wxPay(wxPaymentVo);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return Result.OK(orderPayVo);
    }

    //购买剧集
    @Transactional
    //@BxLimitSubmit
    @AutoLog(value = "微信API-购买剧集")
    @ApiOperation(value = "微信API-购买剧集", notes = "微信API-购买剧集")
    @PostMapping(value = "/buyDramaSeries")
    public Result<?> buyDramaSeries(@RequestBody WxDramaSeriesSecondVo rechargeVo) {
        return wxApiService.buyDramaSeries(rechargeVo);
    }

    /**
     * 微信支付回调
     *
     * @param request
     * @param response
     * @throws Exception
     */
    @Transactional
    @AutoLog(value = "微信API-微信支付回调")
    @ApiOperation(value = "微信API-微信支付回调", notes = "微信API-微信支付回调")
    @PostMapping("/notifyUrl")
    public void wxPayNotify(HttpServletRequest request, HttpServletResponse response) throws Exception {
        System.out.print("进入微信支付回调");
        String xmlMsg = HttpKit.readData(request);
        System.out.print("微信通知信息" + xmlMsg);
        Map<String, String> resultMap = PaymentKit.xmlToMap(xmlMsg);
        if (!oConvertUtils.isEmpty(resultMap)) {
            if (resultMap.get(Constant.WX_RETURN_CODE).equals(Constant.WX_PAY_SUCCESS)) {
                String orderSn = resultMap.get("out_trade_no");
                //截取订单编号
                String[] split = orderSn.split("-");
                if (!oConvertUtils.isEmpty(split)) {
                    String tenantId = split[0];
                    String code = split[1];
                    //验证签名
                    if (WXPayUtil.isSignatureValid(resultMap, getValue(orderSn, code))) {
                        System.out.print("回调out_trade_no=" + orderSn);
                        System.out.print("微信支付回调成功");
                        if (!oConvertUtils.isEmpty(code)) {
                            TenantContext.setTenant(String.valueOf(tenantId));
                            System.out.print("处理支付成功后的业务逻辑");
                            if (Constant.PAY_ORDER_FORM_VIP.equals(code)) {
                                System.out.print("处理VIP充值" + Constant.PAY_ORDER_FORM_VIP + "支付成功后的业务逻辑");
                                orderVipRechargeService.editOrderVipRecharge(orderSn);//VIP充值
                            } else if (Constant.PAY_ORDER_FORM_XLB.equals(code)) {
                                System.out.print("处理账户充值" + Constant.PAY_ORDER_FORM_XLB + "支付成功后的业务逻辑");
                                orderAccountRechargeService.editOrderAccountRecharge(orderSn);//账户充值
                            }
                        }
                    }
                }
            }
        } else {
            System.out.print("map为null");
        }
        String result = "<xml><return_code><![CDATA[SUCCESS]]></return_code><return_msg><![CDATA[OK]]></return_msg></xml>";
        response.getWriter().write(result);
    }

    /*============================================关于我们小程序接口==================================================*/
    @Transactional
    @AutoLog(value = "微信API-小程序信息查询")
    @ApiOperation(value = "微信API-小程序信息查询", notes = "微信API-小程序信息查询")
    @GetMapping(value = "/allocatProgram")
    public Result<?> allocatProgram(AllocatProgram allocatProgram) {
        return Result.OK(allocatProgramService.selectAllocatProgram(allocatProgram));
    }

    //查询微信支付配置
    public AllocatWxPayment getAllocatWxPayment(String sysOrgCode, Integer tenantId) {
        AllocatWxPayment wxPayment = new AllocatWxPayment();
        wxPayment.setSysOrgCode(sysOrgCode);
        wxPayment.setTenantId(tenantId);
        return allocatWxPaymentService.selectWxPayment(wxPayment);
    }

    /*============================================媒资相关小程序接口==================================================*/

    /**
     * @Title:
     * @author: c_huan
     * @date: 2024/5/25 0025 1:55
     * @Version: 1.0
     * @apiNote: 传入剧集媒资ID，返回播放链接
     */
    @ApiOperation(value = "微信API-获取播放链接", notes = "微信API-获取播放链接")
    @GetMapping(value = "/playLink")
    public Result<?> getPlayLinkByMediaId(@RequestParam(name = "mediaId") String mediaId,
                                          @RequestParam(name = "miniId") String miniId) {
        if (StrUtil.isBlank(mediaId) || StrUtil.isBlank(miniId)) {
            throw new JeecgBootException("请传入指定参数");
        }
        AllocatProgram config = Optional.ofNullable(allocatProgramService.getById(miniId))
                .orElseThrow(() -> new JeecgBootException("找不到配置信息"));
        MeiziPlayLinkVo result = WeChatClient.getMediaLink(config.getAppId(), config.getAppSecret(), Long.valueOf(mediaId), config.getSysOrgCode(), null);
        return Result.ok(result);
    }


    /*============================================虚拟支付接口==================================================*/


    //购买会员
    @AutoLog(value = "微信API-虚拟支付-充值会员")
    @ApiOperation(value = "微信API-虚拟支付-充值会员", notes = "微信API-虚拟支付-充值会员")
    @PostMapping(value = "/virtualPaymentVip")
    public Result<?> virtualPaymentVip(@RequestBody VirtualPaymentVo virtualPaymentVo, HttpServletRequest request) {
        getVirtualPaymentVo(virtualPaymentVo);
        wxApiService.virtualPaymentVip(virtualPaymentVo);
        JSONObject body = new JSONObject();
        getBody(virtualPaymentVo, body);

        body.putOpt("mode", "short_series_goods");

        return Result.OK(body);
    }

    private void getVirtualPaymentVo(VirtualPaymentVo virtualPaymentVo) {

        if (ObjectUtil.isNull(virtualPaymentVo.getCode()) || virtualPaymentVo.getCode().equals("")) {
            throw new JeecgBootException("参数code无参");
        } else if (ObjectUtil.isNull(virtualPaymentVo.getSysOrgCode()) || virtualPaymentVo.getSysOrgCode().equals("")) {
            throw new JeecgBootException("参数sysOrgCode无参");
        } else if (ObjectUtil.isNull(virtualPaymentVo.getMemberId()) || virtualPaymentVo.getMemberId().equals("")) {
            throw new JeecgBootException("参数memberId无参");
        } else if (ObjectUtil.isNull(virtualPaymentVo.getProductId()) || virtualPaymentVo.getProductId().equals("")) {
            throw new JeecgBootException("参数productIdId无参");
        }

        String code = virtualPaymentVo.getCode();
        String sysOrgCode = virtualPaymentVo.getSysOrgCode();
        Integer tenantId = virtualPaymentVo.getTenantId();
        String memberId = virtualPaymentVo.getMemberId();

        AllocatProgram program = new AllocatProgram();
        program.setSysOrgCode(sysOrgCode);
        program.setTenantId(tenantId);
        AllocatProgram allocatProgram = allocatProgramService.selectAllocatProgram(program);//查询微信小程序配置

        String appId = allocatProgram.getAppId();
        String appSecret = allocatProgram.getAppSecret();

        ImmutableMap<String, String> wechatInfoMap = WeChatClient.getOpenidAndSessionKeyByCode(code, appId, appSecret);

        FilmDramaMemberVo filmDramaMember = filmDramaMemberService.filmDramaMember(memberId);

        virtualPaymentVo.setOpenId(wechatInfoMap.get("openid"));
        virtualPaymentVo.setSessionKey(wechatInfoMap.get("sessionKey"));
        virtualPaymentVo.setMemberName(filmDramaMember.getMemberName());

        QueryWrapper<AllocatVirtualPayment> pWrapper = new QueryWrapper<>();
        pWrapper.eq("sys_org_code", sysOrgCode).eq("virtual_pay_status", 1);
        AllocatVirtualPayment param = Optional.ofNullable(allocatVirtualPaymentService.getOne(pWrapper))
                .orElseThrow(() -> new JeecgBootException("请先配置用户微信虚拟支付信息"));

        String appkey = param.getAppKeySandbox();
        if (param.getEnv().equals(0)) {
            appkey = param.getAppKeyFormal();
        }
        virtualPaymentVo.setAppKey(appkey);
        virtualPaymentVo.setOfferId(param.getOfferId());
        virtualPaymentVo.setEnv(param.getEnv());
    }

    private void getBody(VirtualPaymentVo virtualPaymentVo, JSONObject body) {
        JSONObject signData = new JSONObject();
        BigDecimal goodsPrice = virtualPaymentVo.getGoodsPrice().multiply(new BigDecimal(100));

        signData.putOpt("offerId", virtualPaymentVo.getOfferId()).putOpt("buyQuantity", virtualPaymentVo.getBuyQuantity())
                .putOpt("currencyType", "CNY").putOpt("env", virtualPaymentVo.getEnv())
                .putOpt("productId", virtualPaymentVo.getProductId()).putOpt("goodsPrice", goodsPrice)
                .putOpt("outTradeNo", virtualPaymentVo.getOutTradeNo()).putOpt("attach", virtualPaymentVo.getAttach());

        String paySig = PropPaySinUtils.calcPaySig("requestVirtualPayment", signData.toString(), virtualPaymentVo.getAppKey());
        String signature = PropPaySinUtils.calcSignature(signData.toString(), virtualPaymentVo.getSessionKey());

        body.putOpt("signData", signData).putOpt("paySig", paySig).putOpt("signature", signature);
    }


    //购买币
    @Transactional
    @AutoLog(value = "微信API-虚拟支付-充值虚拟币")
    @ApiOperation(value = "微信API-虚拟支付-充值虚拟币", notes = "微信API-虚拟支付-充值虚拟币")
    @PostMapping(value = "/virtualPaymentPackage")
    public Result<?> virtualPaymentPackage(@RequestBody VirtualPaymentVo virtualPaymentVo, HttpServletRequest request) {

        JSONObject body = new JSONObject();

        getVirtualPaymentVo(virtualPaymentVo);
        wxApiService.virtualPaymentPackage(virtualPaymentVo);
        getBody(virtualPaymentVo, body);

        body.putOpt("mode", "short_series_coin");

        return Result.OK(body);
    }

    @Transactional
    @AutoLog(value = "微信API-虚拟支付-充值回调")
    @ApiOperation(value = "微信API-虚拟支付-充值回调", notes = "微信API-虚拟支付-充值回调")
    @PostMapping(value = "/virtualPaymentNotifyUrl")
    public Result<?> virtualPaymentNotifyUrl(@RequestBody SignDataVo signDataVo, HttpServletRequest request) {
        if (ObjectUtil.isNull(signDataVo)) {
            throw new JeecgBootException("参数无值");
        }
        String outTradeNo = signDataVo.getOutTradeNo();
        String[] split = outTradeNo.split("-");
        if (!oConvertUtils.isEmpty(split)) {
            String code = split[1];
            if (!oConvertUtils.isEmpty(code)) {
                if (Constant.PAY_ORDER_FORM_VIP.equals(code)) {
                    orderVipRechargeService.editOrderVipRecharge(outTradeNo);//VIP充值
                } else if (Constant.PAY_ORDER_FORM_XLB.equals(code)) {
                    orderAccountRechargeService.editOrderAccountRecharge(outTradeNo);//账户充值
                    //xPayBalanceNotify(request, orderAccountRecharge);
                }
            }
        }
        return Result.OK();
    }


    //充值会员或充值余额推送消息
    private void xPayBalanceNotify(HttpServletRequest request, OrderAccountRecharge orderAccountRecharge) throws Exception {

        ObjectMapper mapper = new ObjectMapper();

        String openid = filmDramaMemberService.getById(orderAccountRecharge.getMemberId()).getWeixinOpenid();
        QueryWrapper<AllocatVirtualPayment> pWrapper = new QueryWrapper<>();
        pWrapper.eq("sys_org_code", orderAccountRecharge.getSysOrgCode()).eq("virtual_pay_status", 1);
        AllocatVirtualPayment param = allocatVirtualPaymentService.getOne(pWrapper);
        String balance = getBalance(param, openid, request);

        VirtualOrderPayVo virtualOrderPayVo = mapper.readValue(mapper.writeValueAsString(balance), VirtualOrderPayVo.class);

        String currentTime = System.currentTimeMillis() / 1000 + "";

        JSONObject body = new JSONObject();
        JSONObject WeChatPayInfo = new JSONObject();


        WeChatPayInfo.putOpt("MchOrderNo", virtualOrderPayVo.getOrder_id())
                .putOpt("TransactionId", virtualOrderPayVo.getWxpay_order_id())
                .putOpt("PaidTime", virtualOrderPayVo.getPaid_time());

        body.putOpt("ToUserName", param.getAppProtoId()).putOpt("FromUserName", openid)
                .putOpt("CreateTime", currentTime).putOpt("MsgType", "event").putOpt("OpenId", openid)
                .putOpt("OutTradeNo", virtualOrderPayVo.getOrder_id()).putOpt("Env", param.getEnv())
                .putOpt("WeChatPayInfo", WeChatPayInfo);

        JSONObject CoinInfo = new JSONObject();
        CoinInfo.putOpt("Quantity", 1).putOpt("OrigPrice", virtualOrderPayVo.getOrder_fee())
                .putOpt("ActualPrice", virtualOrderPayVo.getPaid_fee()).putOpt("Attach", "充值余额成功！");
        body.putOpt("Event", "xpay_coin_pay_notify").putOpt("CoinInfo", CoinInfo);
        PropApi.getCoinPayNotify(param, body.toString());

    }

    private String getBalance(AllocatVirtualPayment param, String openid, HttpServletRequest request) {
        String clientIp = AppletPayUtil.getClientIp(request);

        PaopBodyVo paopBodyVo = new PaopBodyVo();
        paopBodyVo.setUser_ip(clientIp);
        paopBodyVo.setEnv(param.getEnv());
        paopBodyVo.setOpenid(openid);
        return PropApi.getQueryUserBalance(param, paopBodyVo);
    }

    private void getOrder(AllocatVirtualPayment param, String openid, String orderNo) {
        PaopBodyVo paopBodyVo = new PaopBodyVo();
        paopBodyVo.setEnv(param.getEnv());
        paopBodyVo.setOpenid(openid);
        paopBodyVo.setOrder_id(orderNo);
        PropApi.getQueryOrder(param, paopBodyVo);
    }

    @AutoLog(value = "微信API-查询用户代币余额")
    @ApiOperation(value = "微信API-查询用户代币余额", notes = "微信API-查询用户代币余额")
    @PostMapping(value = "/getQueryUserBalance")
    public Result<?> getQueryUserBalance(String sysOrgCode, String openid, HttpServletRequest request) {
        QueryWrapper<AllocatVirtualPayment> pWrapper = new QueryWrapper<>();
        pWrapper.eq("sys_org_code", sysOrgCode).eq("virtual_pay_status", 1);
        AllocatVirtualPayment param = allocatVirtualPaymentService.getOne(pWrapper);
        getBalance(param, openid, request);
        return Result.OK();
    }

    @AutoLog(value = "微信API-查询创建的订单")
    @ApiOperation(value = "微信API-查询创建的订单", notes = "微信API-查询创建的订单")
    @PostMapping(value = "/getQueryOrder")
    public Result<?> getQueryOrder(String sysOrgCode, String openid, String orderNo, HttpServletRequest request) {
        QueryWrapper<AllocatVirtualPayment> pWrapper = new QueryWrapper<>();
        pWrapper.eq("sys_org_code", sysOrgCode).eq("virtual_pay_status", 1);
        AllocatVirtualPayment param = allocatVirtualPaymentService.getOne(pWrapper);
        getOrder(param, openid, orderNo);
        return Result.OK();
    }

    @AutoLog(value = "微信API-根据微信code获取openid")
    @ApiOperation(value = "微信API-根据微信code获取openid", notes = "微信API-根据微信code获取openid")
    @GetMapping(value = "/getOpenIdByCode")
    public Result<?> getOpenIdByCode(RechargeVo rechargeVo) {
        String sysOrgCode = rechargeVo.getSysOrgCode();
        String code = rechargeVo.getCode();
        Optional.ofNullable(sysOrgCode).orElseThrow(() -> new JeecgBootException("请传入部门编号"));
        Optional.ofNullable(code).orElseThrow(() -> new JeecgBootException("请传入微信code"));
        QueryWrapper<AllocatOfficialAccount> pWrapper = new QueryWrapper<>();
        pWrapper.eq("sys_org_code", sysOrgCode);
        AllocatOfficialAccount officialAccount = allocatOfficialAccountService.getOne(pWrapper);
        Optional.ofNullable(officialAccount).orElseThrow(() -> new JeecgBootException("请确定微信公众号是否配置"));
        String appId = officialAccount.getAppId();
        String appSecret = officialAccount.getAppSecret();
        JSONObject data = WeChatClient.getAccessTokenAndOpenId(appId, appSecret, code);
        String openid = data.getStr("openid");
        return Result.OK(openid);
    }

}
