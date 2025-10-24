package org.jeecg.modules.basics.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.google.common.collect.ImmutableMap;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.aspect.annotation.AutoLog;
import org.jeecg.common.constant.CommonConstant;
import org.jeecg.common.exception.JeecgBootException;
import org.jeecg.common.system.api.ISysBaseAPI;
import org.jeecg.common.util.oConvertUtils;
import org.jeecg.modules.basics.allocat.entity.AllocatStorage;
import org.jeecg.modules.basics.allocat.service.IAllocatStorageService;
import org.jeecg.modules.basics.member.entity.FilmDramaMember;
import org.jeecg.modules.basics.member.service.IFilmDramaMemberService;
import org.jeecg.modules.basics.publicize.constant.PublicizeConstant;
import org.jeecg.modules.basics.publicize.entity.PublicizeData;
import org.jeecg.modules.basics.publicize.entity.PublicizeDataRecord;
import org.jeecg.modules.basics.publicize.entity.PublicizeTask;
import org.jeecg.modules.basics.publicize.service.*;
import org.jeecg.modules.basics.publicize.vo.PublicizeWithdrawVo;
import org.jeecg.modules.basics.vo.PublicizeDataRecordVo;
import org.jeecg.modules.basics.vo.PublicizeDataVo;
import org.jeecg.modules.basics.vo.PublicizeRecordVo;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.List;
import java.util.Optional;

@Slf4j
@Api(tags = "推广API")
@RestController
@RequestMapping("/wxPublicizeApi")
public class WxPublicizeApiController {


    @Resource
    private IFilmDramaMemberService filmDramaMemberService;
    @Resource
    private IPublicizeTaskService publicizeTaskService;
    @Resource
    private IPublicizeRecordService publicizeRecordService;
    @Resource
    private IPublicizeDataService publicizeDataService;
    @Resource
    private IPublicizeDataRecordService publicizeDataRecordService;
    @Resource
    private IPublicizeDivideService publicizeDivideService;
    @Resource
    private IPublicizeWithdrawService publicizeWithdrawService;
    @Resource
    private IAllocatStorageService allocatStorageService;
    @Resource
    private ISysBaseAPI sysBaseAPI;



    /*============================================推广接口==================================================*/

    @AutoLog(value = "微信API-推广任务列表")
    @ApiOperation(value = "微信API-推广任务列表", notes = "微信API-推广任务列表")
    @GetMapping(value = "/publicizeTaskList")
    public Result<?> publicizeTaskList(PublicizeTask publicizeTask) {
        Optional.ofNullable(publicizeTask.getOwningPlatform()).orElseThrow(() -> new JeecgBootException("请传入查询的任务所属平台"));
        publicizeTask.setState(PublicizeConstant.PUBLICIZE_PUBLIC_STATE_1);
        List<PublicizeTask> list = publicizeTaskService.publicizeTaskList(publicizeTask);
        return Result.OK(list);
    }

    @AutoLog(value = "微信API-推广任务详情")
    @ApiOperation(value = "微信API-推广任务详情", notes = "微信API-推广任务详情")
    @GetMapping(value = "/publicizeTaskById")
    public Result<?> publicizeTaskById(@RequestParam(name = "id", required = true) String id) {
        return Result.OK(publicizeTaskService.publicizeTaskById(id));
    }

    @AutoLog(value = "微信API-推广任务立即分享")
    @ApiOperation(value = "微信API-推广任务立即分享", notes = "微信API-推广任务立即分享")
    @GetMapping(value = "/publicizeTaskShare")
    public Result<?> publicizeTaskShare(PublicizeDataVo publicizeDataVo) {

        FilmDramaMember filmDramaMember = filmDramaMemberService.getById(publicizeDataVo.getMemberId());
        publicizeDataVo.setMemberName(filmDramaMember.getMemberName());
        publicizeDataVo.setTenantId(filmDramaMember.getTenantId());
        PublicizeData publicizeData = publicizeDataService.addPublicizeData(publicizeDataVo);

        return Result.OK(publicizeData);
    }

    @AutoLog(value = "微信API-推广记录绑定")
    @ApiOperation(value = "微信API-推广记录绑定", notes = "微信API-推广记录绑定")
    @GetMapping(value = "/publicizeRecordBind")
    public Result<?> publicizeRecordBind(PublicizeRecordVo publicizeRecordVo) {
        return Result.OK(publicizeRecordService.publicizeRecordBind(publicizeRecordVo));
    }

    @AutoLog(value = "微信API-参与任务列表")
    @ApiOperation(value = "微信API-参与任务列表", notes = "微信API-参与任务列表")
    @GetMapping(value = "/publicizeDataRecordList")
    public Result<?> publicizeDataRecordList(PublicizeDataRecordVo publicizeDataRecordVo) {
        List<PublicizeDataRecord> list = publicizeDataRecordService.publicizeDataRecordList(publicizeDataRecordVo);
        return Result.OK(list);
    }

    @AutoLog(value = "微信API-修改推广数据")
    @ApiOperation(value = "微信API-修改推广数据", notes = "微信API-修改推广数据")
    @PostMapping(value = "/publicizeDataEdit")
    public Result<?> publicizeDataEdit(@RequestBody PublicizeDataVo publicizeDataVo) {
        publicizeDataService.publicizeDataEdit(publicizeDataVo);
        return Result.OK();
    }

/*    @AutoLog(value = "微信API-测试新增分支数据")
    @ApiOperation(value = "微信API-测试新增分支数据", notes = "微信API-测试新增分支数据")
    @GetMapping(value = "/addPublicizeDivide")
    public SourceListVo<?> addPublicizeDivide(OrderVipRechargeVo orderVipRecharge) {
        publicizeRecordService.editPublicizeData(orderVipRecharge);
        return SourceListVo.OK();
    }*/

    @AutoLog(value = "微信API-结算金额查询")
    @ApiOperation(value = "微信API-结算金额查询", notes = "微信API-结算金额查询")
    @GetMapping(value = "/getWithdrawAmount")
    public Result<?> getWithdrawAmount(String memberId) {
        return Result.OK(publicizeDivideService.getWithdrawAmount(memberId));
    }

    @AutoLog(value = "微信API-创建提现")
    @ApiOperation(value="微信API-提现记录-创建提现", notes="微信API-创建提现")
    @PostMapping(value = "/addPublicizeWithdraw")
    public Result<?> addPublicizeWithdraw(@RequestBody PublicizeWithdrawVo publicizeWithdrawVo) {
        publicizeWithdrawService.addPublicizeWithdraw(publicizeWithdrawVo);
        return Result.OK();
    }

    @AutoLog(value = "微信API-推广计划列表查询")
    @ApiOperation(value = "微信API-推广计划列表查询", notes = "微信API-推广计划列表查询")
    @GetMapping(value = "/publicizeDataList")
    public Result<?> publicizeDataList(String memberId) {
        PublicizeData publicizeData = new PublicizeData();
        publicizeData.setMemberId(memberId);
        return Result.OK(publicizeDataService.publicizeDataList(publicizeData));
    }

    @AutoLog(value = "微信API-一级推广列表查询")
    @ApiOperation(value = "微信API-一级推广列表查询", notes = "微信API-一级推广列表查询")
    @GetMapping(value = "/oneLevelPublicize")
    public Result<?> oneLevelPublicize(String memberId) {
        return Result.OK(publicizeRecordService.oneLevelPublicize(memberId));
    }

    @AutoLog(value = "微信API-二级推广列表查询")
    @ApiOperation(value = "微信API-二级推广列表查询", notes = "微信API-二级推广列表查询")
    @GetMapping(value = "/twoLevelPublicize")
    public Result<?> twoLevelPublicize(String memberId) {
        return Result.OK(publicizeRecordService.twoLevelPublicize(memberId));
    }

    @AutoLog(value = "微信API-分成列表查询")
    @ApiOperation(value = "微信API-分成列表查询", notes = "微信API-分成列表查询")
    @GetMapping(value = "/publicizeDivideList")
    public Result<?> publicizeDivideList(String memberId) {
        return Result.OK(publicizeDivideService.publicizeDivideList(memberId));
    }

    @AutoLog(value = "微信API-提现列表查询")
    @ApiOperation(value = "微信API-提现列表查询", notes = "微信API-提现列表查询")
    @GetMapping(value = "/withdrawList")
    public Result<?> withdrawList(String memberId) {
        return Result.OK(publicizeWithdrawService.withdrawList(memberId));
    }

    @AutoLog(value = "微信API-上传收款码")
    @ApiOperation(value = "微信API-上传收款码", notes = "微信API-上传收款码")
    @PostMapping("/uploadPaymentCode")
    public Result<?> uploadPaymentCode(HttpServletRequest request, HttpServletResponse response) {


        Result<?> result = new Result<>();
        // 获取上传文件对象
        MultipartHttpServletRequest multipartRequest = (MultipartHttpServletRequest) request;
        MultipartFile file = multipartRequest.getFile("file");
        String sysOrgCode = multipartRequest.getParameter("sysOrgCode");

        QueryWrapper<AllocatStorage> wrapper = new QueryWrapper<AllocatStorage>();
        wrapper.eq("sys_org_code", sysOrgCode);
        AllocatStorage allocatStorage = allocatStorageService.getOne(wrapper);
        Optional.ofNullable(allocatStorage).orElseThrow(() -> new JeecgBootException("请确定云存储是否配置?"));
        String uploadType = allocatStorage.getStorageType().equals("1") ? CommonConstant.UPLOAD_TYPE_OSS : "";
        String bizPath;
        if (CommonConstant.UPLOAD_TYPE_OSS.equals(uploadType)) {
            //未指定目录，则用阿里云默认目录 upload
            bizPath = "paymentCode";
        } else {
            bizPath = "";
        }
        String savePath = sysBaseAPI.customUpload(file, bizPath, allocatStorage.getBucketName(),
                allocatStorage.getEndpoint(), allocatStorage.getAccessKeyId(),
                allocatStorage.getAccessKeySecret(), allocatStorage.getCdnUrl());
        if (oConvertUtils.isEmpty(savePath)) {
          Result.error("上传失败！");
        }
        return Result.OK(ImmutableMap.of("savePath", savePath));
    }

}
