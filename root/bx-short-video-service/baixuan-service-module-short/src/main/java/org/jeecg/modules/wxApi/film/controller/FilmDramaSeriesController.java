package org.jeecg.modules.wxApi.film.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Param;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.aspect.annotation.AutoLog;
import org.jeecg.common.aspect.annotation.PermissionData;
import org.jeecg.common.constant.CommonConstant;
import org.jeecg.common.exception.JeecgBootException;
import org.jeecg.common.system.base.controller.JeecgController;
import org.jeecg.common.system.query.QueryGenerator;
import org.jeecg.common.util.RedisUtil;
import org.jeecg.common.util.oConvertUtils;
import org.jeecg.modules.basics.allocat.entity.AllocatStorage;
import org.jeecg.modules.basics.allocat.service.IAllocatStorageService;
import org.jeecg.modules.basics.allocat.util.ObtainUserUtils;
import org.jeecg.modules.wxApi.film.constant.DramaSeriesStatusSyncEnum;
import org.jeecg.modules.basics.common.constant.DramaStatusConstant;
import org.jeecg.modules.wxApi.film.entity.FilmDrama;
import org.jeecg.modules.wxApi.film.entity.FilmDramaSeries;
import org.jeecg.modules.wxApi.film.mapper.FilmDramaSeriesMapper;
import org.jeecg.modules.wxApi.film.service.IFilmDramaSeriesService;
import org.jeecg.modules.wxApi.film.service.IFilmDramaService;
import org.jeecg.modules.wxApi.film.vo.FilmDramaSeriesReplaceVo;
import org.jeecg.modules.wxApi.film.vo.FilmReplaceAudtiingVo;
import org.jeecg.modules.basics.film.vo.FilmVideoVo;
import org.jeecg.modules.wxApi.film.vo.FilmWechatMeiziSyncVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @Description: 剧集管理表
 * @Author: jeecg-boot
 * @Date: 2024-04-30
 * @Version: V1.0
 */
@Slf4j
@Api(tags = "剧集管理表")
@RestController
@RequestMapping("/film/filmDramaSeries")
public class FilmDramaSeriesController extends JeecgController<FilmDramaSeries, IFilmDramaSeriesService> {
    @Autowired
    private IFilmDramaSeriesService filmDramaSeriesService;
    @Autowired
    private IFilmDramaService filmDramaService;
    @Resource
    private FilmDramaSeriesMapper filmDramaSeriesMapper;
    @Resource
    private RedisUtil redisUtil;
    @Resource
    private IAllocatStorageService allocatStorageService;

    /**
     * 分页列表查询
     *
     * @param filmDramaSeries
     * @param pageNo
     * @param pageSize
     * @param req
     * @return
     */
    @ApiOperation(value = "剧集管理表-分页列表查询", notes = "剧集管理表-分页列表查询")
    @GetMapping(value = "/list")
    @PermissionData(pageComponent = "service/video/shortfilm/film/index")
    public Result<?> queryPageList(FilmDramaSeries filmDramaSeries,
                                   @RequestParam(name = "pageNo", defaultValue = "1") Integer pageNo,
                                   @RequestParam(name = "pageSize", defaultValue = "10") Integer pageSize,
                                   HttpServletRequest req) {
        QueryWrapper<FilmDramaSeries> queryWrapper = QueryGenerator.initQueryWrapper(filmDramaSeries, req.getParameterMap());
        Page<FilmDramaSeries> page = new Page<FilmDramaSeries>(pageNo, pageSize);
        queryWrapper.likeRight("sys_org_code", ObtainUserUtils.getUser().getOrgCode());
        IPage<FilmDramaSeries> pageList = filmDramaSeriesService.page(page, queryWrapper);
        return Result.OK(pageList);
    }

    @ApiOperation(value = "剧集管理表-可替换剧集", notes = "剧集管理表-可替换剧集")
    @GetMapping(value = "/availableReplace")
    @PermissionData(pageComponent = "service/test/index")
    public Result<?> availableReplace(FilmDramaSeries filmDramaSeries,
                                      @RequestParam(name = "pageNo", defaultValue = "1") Integer pageNo,
                                      @RequestParam(name = "pageSize", defaultValue = "10") Integer pageSize) {
        QueryWrapper<FilmDramaSeries> queryWrapper = new QueryWrapper<>();
        Page<FilmDramaSeries> page = new Page<>(pageNo, pageSize);
        queryWrapper.eq("auditing_status", DramaStatusConstant.AUDITING_STATUS_2);
        queryWrapper.eq("name", filmDramaSeries.getName());
        queryWrapper.ne("id", filmDramaSeries.getId());
        queryWrapper.likeRight("sys_org_code", ObtainUserUtils.getUser().getOrgCode());
        IPage<FilmDramaSeries> pageList = filmDramaSeriesService.page(page, queryWrapper);
        return Result.OK(pageList);
    }

    @ApiOperation(value = "剧集管理表-待审核剧集", notes = "剧集管理表-待审核剧集")
    @GetMapping(value = "/waitAuditing")
    public Result<?> waitAuditingSeries(@RequestParam("id") String id,
                                        @RequestParam(name = "pageNo", defaultValue = "1") Integer pageNo,
                                        @RequestParam(name = "pageSize", defaultValue = "10") Integer pageSize) {
        QueryWrapper<FilmDramaSeries> queryWrapper = new QueryWrapper<>();
        Page<FilmDramaSeries> page = new Page<>(pageNo, pageSize);
        queryWrapper.eq("foreign_key", id);
        queryWrapper.eq("auditing_status", DramaStatusConstant.AUDITING_STATUS_0);
        queryWrapper.eq("upload_status", DramaSeriesStatusSyncEnum.SUCCESS.getValue());
        queryWrapper.eq("del_flag", CommonConstant.DEL_FLAG_0);
        queryWrapper.eq("drama_status", DramaStatusConstant.DRAMA_STATUS_2);
        IPage<FilmDramaSeries> pageList = filmDramaSeriesService.page(page, queryWrapper);
        return Result.OK(pageList);
    }

    @AutoLog(value = "剧集管理表-提交替换审核")
    @ApiOperation(value = "剧集管理表-提交替换审核", notes = "剧集管理表-提交替换审核,指定一个未审核的剧集和一个审核的剧集，表示将要用未审核剧集替换已审核剧集，但是该操作完成之后并未实际替换，需要调用替换接口")
    @PostMapping(value = "/replaceAuditing")
    public Result<?> replaceAuditing(@RequestBody FilmReplaceAudtiingVo vo) {
        filmDramaSeriesService.replaceAuditing(vo);
        return Result.ok();
    }

    @AutoLog(value = "剧集管理表-替换已审核剧集")
    @ApiOperation(value = "剧集管理表-替换已审核剧集", notes = "剧集管理表-替换已审核剧集")
    @PostMapping(value = "/replace")
    public Result<?> replaceSeries(@RequestBody FilmDramaSeriesReplaceVo vo) {
        filmDramaSeriesService.replace(vo);
        return Result.ok();
    }

    @AutoLog(value = "剧集管理表-替换本地剧集")
    @ApiOperation(value = "剧集管理表-替换本地剧集", notes = "剧集管理表-替换本地剧集")
    @PostMapping(value = "/replace/series")
    public Result<?> replaceLocalSeries(@RequestBody FilmDramaSeriesReplaceVo vo) {
        filmDramaSeriesService.replaceLocalSeries(vo);
        return Result.ok();
    }


    /**
     * 不分页列表查询
     *
     * @param filmDramaSeries
     */
    @AutoLog(value = "剧集管理表-列表查询")
    @ApiOperation(value = "剧集管理表-列表查询", notes = "剧集管理表-列表查询")
    @GetMapping(value = "/queryList")
    public Result<?> queryList(FilmDramaSeries filmDramaSeries) {
        List<FilmDramaSeries> pageList = filmDramaSeriesService.queryList(filmDramaSeries);
        return Result.OK(pageList);
    }

    /**
     * 添加
     *
     * @param filmDramaSeries
     * @return
     */
    @AutoLog(value = "剧集管理表-添加")
    @ApiOperation(value = "剧集管理表-添加", notes = "剧集管理表-添加")
    @PostMapping(value = "/add")
    public Result<?> add(@RequestBody FilmDramaSeries filmDramaSeries) {
        if (oConvertUtils.isEmpty(filmDramaSeries.getFilmDramaId())) {
            return Result.error("剧目id为空，请检查是否把剧目信息id传入！");
        }
        //添加剧集时 引入剧目的租户ID
        if (oConvertUtils.isEmpty(filmDramaSeries.getTenantId())) {
            FilmDrama filmDrama = filmDramaService.getById(filmDramaSeries.getFilmDramaId());
            filmDramaSeries.setTenantId(filmDrama.getTenantId());
        }
        filmDramaSeries.setCreateTime(new Date());
        filmDramaSeries.setCreateBy(ObtainUserUtils.getUserName());
        filmDramaSeries.setDelFlag(CommonConstant.DEL_FLAG_0);
        filmDramaSeries.setDramaStatus(DramaStatusConstant.DRAMA_STATUS_0);
        filmDramaSeriesService.save(filmDramaSeries);
        return Result.OK("添加成功！");
    }


    @ApiOperation(value = "剧集管理表-获取当前用户仓库配置信息", notes = "剧集管理表-获取当前用户仓库配置信息")
    @GetMapping(value = "/user/storage")
    public Result<?> getCurrentAliOssConfig() {
        QueryWrapper<AllocatStorage> wrapper = new QueryWrapper<>();
        wrapper.eq("del_flag", CommonConstant.DEL_FLAG_0);
        wrapper.likeRight("sys_org_code", ObtainUserUtils.getUser().getOrgCode());
        AllocatStorage data = Optional.ofNullable(allocatStorageService.getOne(wrapper))
                .orElseThrow(() -> new JeecgBootException("未配置用户仓库信息"));
        JSONObject result = new JSONObject();
        String region = data.getEndpoint().split("//")[1].split("\\.")[0];
        result.putOpt("region", region);
        result.putOpt("accessKeyId", data.getAccessKeyId());
        result.putOpt("accessKeySecret", data.getAccessKeySecret());
        result.putOpt("bucket", data.getBucketName());
        return Result.ok(result);
    }


    /**
     * 编辑
     *
     * @param filmDramaSeries
     * @return
     */
    @AutoLog(value = "剧集管理表-编辑")
    @ApiOperation(value = "剧集管理表-编辑", notes = "剧集管理表-编辑")
    @RequestMapping(value = "/edit", method = {RequestMethod.PUT, RequestMethod.POST})
    public Result<?> edit(@RequestBody FilmDramaSeries filmDramaSeries) {
        filmDramaSeries.setUpdateTime(new Date());
        filmDramaSeries.setUpdateBy(ObtainUserUtils.getUserName());
        filmDramaSeriesService.updateById(filmDramaSeries);
        return Result.OK("编辑成功!");
    }

    /**
     * 通过id删除【逻辑删除】
     *
     * @param id
     * @return
     */
    @AutoLog(value = "剧集管理表-通过id删除")
    @ApiOperation(value = "剧集管理表-通过id删除", notes = "剧集管理表-通过id删除")
    @DeleteMapping(value = "/delete")
    public Result<?> delete(@RequestParam(name = "id") String id) {
        filmDramaSeriesService.removeById(id);
        return Result.OK("删除成功!");
    }

    /**
     * 通过id删除【物理删除】
     *
     * @param id
     * @return
     */
    @AutoLog(value = "剧集管理表-通过id删除【物理删除】")
    @ApiOperation(value = "剧集管理表-通过id删除【物理删除】", notes = "剧集管理表-通过id删除【物理删除】")
    @DeleteMapping(value = "/delete/{id}")
    public Result<?> deleteForever(@PathVariable String id) {
        filmDramaSeriesService.deleteSeriesById(id);
        return Result.OK("删除成功!");
    }

    /**
     * 批量删除
     *
     * @param ids
     * @return
     */
    @AutoLog(value = "剧集管理表-批量删除")
    @ApiOperation(value = "剧集管理表-批量删除", notes = "剧集管理表-批量删除")
    @DeleteMapping(value = "/deleteBatch")
    public Result<?> deleteBatch(@RequestParam(name = "ids", required = true) String ids) {
        this.filmDramaSeriesService.removeByIds(Arrays.asList(ids.split(",")));
        return Result.OK("批量删除成功！");
    }

    /**
     * 通过id查询
     *
     * @param id
     * @return
     */
    @AutoLog(value = "剧集管理表-通过id查询")
    @ApiOperation(value = "剧集管理表-通过id查询", notes = "剧集管理表-通过id查询")
    @GetMapping(value = "/queryById")
    public Result<?> queryById(@RequestParam(name = "id", required = true) String id) {
        FilmDramaSeries filmDramaSeries = filmDramaSeriesService.getById(id);
        return Result.OK(filmDramaSeries);
    }

    /**
     * 导出excel
     *
     * @param request
     * @param filmDramaSeries
     */
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, FilmDramaSeries filmDramaSeries) {
        return super.exportXls(request, filmDramaSeries, FilmDramaSeries.class, "剧集管理表");
    }

    /**
     * 通过excel导入数据
     *
     * @param request
     * @param response
     * @return
     */
    @RequestMapping(value = "/importExcel", method = RequestMethod.POST)
    public Result<?> importExcel(HttpServletRequest request, HttpServletResponse response) {
        return super.importExcel(request, response, FilmDramaSeries.class);
    }

    @PostMapping("/upload")
    @AutoLog(value = "视频管理-上传视频")
    @ApiOperation(value = "视频管理-上传视频", notes = "视频管理-上传视频")
    public Result<?> uploadSeries(@RequestBody FilmVideoVo vo) {
        filmDramaSeriesService.uploadVideo(vo);
        return Result.OK();
    }

    @PostMapping("/append")
    @AutoLog(value = "视频管理-追加视频")
    @ApiOperation(value = "视频管理-追加视频", notes = "视频管理-追加视频")
    public Result<?> appendSeries(@RequestBody FilmVideoVo vo) {
        filmDramaSeriesService.appendVideo(vo);
        return Result.OK();
    }

    @PostMapping("/v3/synchronous")
    @AutoLog(value = "视频管理-同步至媒资V3.0")
    @ApiOperation(value = "视频管理-同步至媒资V3.0", notes = "视频管理-同步至媒资V3.0")
    public Result<?> synchronous2meiziV3(@RequestBody FilmWechatMeiziSyncVo vo) {
        Optional.ofNullable(vo.getBaseVideoId()).orElseThrow(() -> new JeecgBootException("请指定同步剧目"));
        if (CollUtil.isEmpty(vo.getVos())) {
            throw new JeecgBootException("请指定需要同步的资源剧目");
        }
        filmDramaSeriesService.uploadVideoV3_0(vo);
        return Result.OK();
    }

    @PostMapping("/synchronous")
    @AutoLog(value = "视频管理-同步至媒资")
    @ApiOperation(value = "视频管理-同步至媒资", notes = "视频管理-同步至媒资")
    public Result<?> synchronous2meizi(@RequestBody List<String> dramaIds) {
        if (CollUtil.isEmpty(dramaIds)) {
            throw new JeecgBootException("请指定需要同步的资源剧目");
        }
        dramaIds.forEach(dramaId -> {
            QueryWrapper<FilmDramaSeries> wrapper = new QueryWrapper<>();
            wrapper.eq("foreign_key", dramaId);
            wrapper.eq("del_flag", CommonConstant.DEL_FLAG_0);
            List<FilmDramaSeries> series = filmDramaSeriesMapper.selectList(wrapper);
            // 没有上传或者上传失败的文件
            List<FilmDramaSeries> unUploadList = series.stream()
                    .filter(item -> !item.getUploadStatus().equals(DramaSeriesStatusSyncEnum.SUCCESS.getValue()) &&
                            !item.getUploadStatus().equals(DramaSeriesStatusSyncEnum.ON_GOING.getValue()))
                    .collect(Collectors.toList());
            filmDramaSeriesService.synchronous2meizi(dramaId, ObtainUserUtils.getLoginTenantId(), unUploadList);
        });

        return Result.OK();
    }


    @ApiOperation(value = "微信媒资管理-媒资同步列表", notes = "微信媒资管理-媒资同步列表")
    @GetMapping("/v3/synchronousList")
    public Result<?> synchronous2meiziV3(@Param("baseVideoId") String baseVideoId,
                                         @Param("pageNo") Integer pageNo,
                                         @Param("pageSize") Integer pageSize) {
        return Result.ok(filmDramaSeriesService.synchronousList(baseVideoId, pageNo, pageSize));
    }


    @ApiOperation(value = "微信媒资管理-微信媒资同步统计", notes = "微信媒资管理-微信媒资同步统计")
    @GetMapping("/v3/synchronousStatistics")
    public Result<?> synchronous2meiziStatistics(@Param("baseVideoId") String baseVideoId) {
        return Result.ok(filmDramaSeriesService.synchronousStatistics(baseVideoId));
    }


    @GetMapping("/uploadAsyncStatus")
    @ApiOperation(value = "视频管理-异步上传的状态", notes = "视频管理-异步上传的状态")
    public Result<?> uploadAsyncStatusCheck() {
        String userId = ObtainUserUtils.getUser().getId();
        Set<Object> data = redisUtil.sGet(CommonConstant.BX_UPLOAD_ASYNC_KEY + userId);
        return Result.ok(data);
    }

    @PostMapping("/cleanUploadAsyncStatus")
    @ApiOperation(value = "视频管理-异步上传的状态清空", notes = "视频管理-异步上传的状态清空")
    public Result<?> uploadAsyncStatusClean() {
        String userId = ObtainUserUtils.getUser().getId();
        redisUtil.del(CommonConstant.BX_UPLOAD_ASYNC_KEY + userId);
        return Result.ok();
    }

}
