package org.jeecg.modules.wxApi.film.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.apache.shiro.SecurityUtils;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.aspect.annotation.AutoLog;
import org.jeecg.common.exception.JeecgBootException;
import org.jeecg.common.system.query.QueryGenerator;
import org.jeecg.common.system.vo.LoginUser;
import org.jeecg.modules.basics.allocat.util.ObtainUserUtils;
import org.jeecg.modules.wxApi.film.util.AppIdAndSecretUtil;
import org.jeecg.modules.basics.common.util.WeChatClient;
import org.jeecg.modules.basics.common.vo.MeiziArraignDramaInfoVo;
import org.jeecg.modules.wxApi.film.entity.FilmDrama;
import org.jeecg.modules.wxApi.film.entity.FilmDramaEmpower;
import org.jeecg.modules.wxApi.film.entity.FilmDramaSeries;
import org.jeecg.modules.wxApi.film.service.IFilmDramaEmpowerService;
import org.jeecg.modules.wxApi.film.service.IFilmDramaSeriesService;
import org.jeecg.modules.wxApi.film.service.IFilmDramaService;
import org.jeecg.modules.wxApi.film.vo.*;
import org.jeecgframework.poi.excel.ExcelImportUtil;
import org.jeecgframework.poi.excel.def.NormalExcelConstants;
import org.jeecgframework.poi.excel.entity.ExportParams;
import org.jeecgframework.poi.excel.entity.ImportParams;
import org.jeecgframework.poi.excel.view.JeecgEntityExcelView;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;
import org.springframework.web.servlet.ModelAndView;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.*;

/**
 * @Description: 微信剧目信息
 * @Author: jeecg-boot
 * @Date: 2024-04-30
 * @Version: V1.0
 */
@Api(tags = "微信剧目信息")
@RestController
@RequestMapping("/film/filmDrama")
@Slf4j
public class FilmDramaController {

    @Autowired
    private IFilmDramaService filmDramaService;
    @Autowired
    private IFilmDramaSeriesService filmDramaSeriesService;
    @Resource
    private IFilmDramaEmpowerService filmDramaEmpowerService;

    /**
     * 分页列表查询
     *
     * @param filmDrama
     * @param pageNo
     * @param pageSize
     * @param req
     * @return
     */
    @ApiOperation(value = "剧目信息-分页列表查询", notes = "剧目信息-分页列表查询")
    @GetMapping(value = "/list")
    public Result<?> queryPageList(FilmDramaVo filmDrama,
                                   @RequestParam(name = "pageNo", defaultValue = "1") Integer pageNo,
                                   @RequestParam(name = "pageSize", defaultValue = "10") Integer pageSize,
                                   HttpServletRequest req) {
        Page<FilmDramaVo> page = new Page<>(pageNo, pageSize);
        IPage<FilmDramaVo> pageList = page.setRecords(filmDramaService.listFilmDrama(filmDrama));
        return Result.OK(pageList);
    }


    @ApiOperation(value = "剧目信息-可同步剧目", notes = "剧目信息-可同步剧目")
    @GetMapping(value = "/syncDrama")
    public Result<?> canSyncDrama() {
        return Result.OK(filmDramaService.getAllCanSyncDrama());
    }

    /**
     * 添加
     *
     * @param filmDrama
     * @return
     */
    @AutoLog(value = "剧目信息-添加")
    @ApiOperation(value = "剧目信息-添加", notes = "剧目信息-添加")
    @PostMapping(value = "/add")
    public Result<?> add(@RequestBody FilmDramSubmitVo filmDrama) {
        System.out.println("filmDrama=" + filmDrama);
//        filmDramaService.saveMain(filmDrama);
        return Result.OK("已保存");
    }

    /**
     * 绑定剧目
     *
     * @param filmDrama
     * @return
     */
    @AutoLog(value = "剧目信息-绑定本地剧目")
    @ApiOperation(value = "剧目信息-绑定本地剧目", notes = "剧目信息-绑定本地剧目")
    @PostMapping(value = "/bind")
    public Result<?> bind(@RequestBody FilmDrama filmDrama) {
        Optional.ofNullable(filmDrama.getBaseFilmId()).orElseThrow(() -> new JeecgBootException("请指定绑定剧目"));
        filmDramaService.bind(filmDrama.getBaseFilmId());
        return Result.OK("已保存");
    }

    /**
     * 编辑
     *
     * @param filmDrama
     * @return
     */
    @AutoLog(value = "剧目信息-编辑")
    @ApiOperation(value = "剧目信息-编辑", notes = "剧目信息-编辑")
    @RequestMapping(value = "/edit", method = {RequestMethod.PUT, RequestMethod.POST})
    public Result<?> edit(@RequestBody FilmDramSubmitVo filmDrama) {
        filmDramaService.updateMainNew(filmDrama);
        return Result.OK("已保存");
    }

    /**
     * 通过剧目信息id进行提交视频审批
     *
     * @param id
     * @return
     */
    @AutoLog(value = "剧目信息-通过id提交")
    @ApiOperation(value = "剧目信息-通过id提交", notes = "剧目信息-通过id提交")
    @PostMapping(value = "/submitApproval")
    public Result<?> submitApproval(@RequestParam(name = "id", required = true) String id) {
        FilmDrama filmDrama = filmDramaService.getById(id);
        filmDramaService.submitApproval(filmDrama);
        return Result.OK("提交成功!");
    }

    /**
     * 通过id删除
     *
     * @param id
     * @return
     */
    @AutoLog(value = "剧目信息-通过id删除")
    @ApiOperation(value = "剧目信息-通过id删除", notes = "剧目信息-通过id删除")
    @DeleteMapping(value = "/delete")
    public Result<?> delete(@RequestParam(name = "id") String id) {
        filmDramaService.delMain(id);
        return Result.OK("删除成功!");
    }

    /**
     * 批量删除
     *
     * @param ids
     * @return
     */
    @AutoLog(value = "剧目信息-批量删除")
    @ApiOperation(value = "剧目信息-批量删除", notes = "剧目信息-批量删除")
    @DeleteMapping(value = "/deleteBatch")
    public Result<?> deleteBatch(@RequestParam(name = "ids", required = true) String ids) {
        this.filmDramaService.delBatchMain(Arrays.asList(ids.split(",")));
        return Result.OK("批量删除成功！");
    }

    /**
     * 通过id查询
     *
     * @param id
     * @return
     */
    @AutoLog(value = "剧目信息-通过id查询")
    @ApiOperation(value = "剧目信息-通过id查询", notes = "剧目信息-通过id查询")
    @GetMapping(value = "/queryById")
    public Result<?> queryById(@RequestParam(name = "id") String id) {
        FilmDramSubmitVo filmDrama = filmDramaService.detail(id);
        return Result.OK(filmDrama);
    }

    /**
     * 通过剧目信息id查询剧集管理
     *
     * @param id
     * @return
     */
    @AutoLog(value = "剧集管理-通过剧目媒资ID查询")
    @ApiOperation(value = "剧集管理-通过剧目媒资ID查询", notes = "剧目信息-通过剧目媒资ID查询")
    @GetMapping(value = "/queryFilmDramaSeriesByMainId")
    public Result<?> queryFilmDramaSeriesListByMainId(@RequestParam(name = "id") String id) {
        List<FilmDramaSeries> filmDramaSeriesList = filmDramaSeriesService.selectByMainId(id);
        return Result.OK(filmDramaSeriesList);
    }

    /**
     * 通过剧目本地Id查询剧集列表
     *
     * @param id
     * @return
     */
    @ApiOperation(value = "剧集管理-通过剧目本地ID查询", notes = "剧目信息-通过剧目本地ID查询")
    @GetMapping(value = "/queryFilmDramaSeriesByForeignKey")
    public Result<?> queryFilmDramaSeriesByForeignKey(FilmDramaSeriesVo vo,
                                                      @RequestParam(name = "pageNo") Integer pageNo,
                                                      @RequestParam(name = "pageSize") Integer pageSize) {
        Page<FilmDramaSeries> filmDramaSeriesList = filmDramaSeriesService.selectByForeignKey(vo, pageNo, pageSize);
        return Result.OK(filmDramaSeriesList);
    }

    /**
     * 导出excel
     *
     * @param request
     * @param filmDrama
     */
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, FilmDrama filmDrama) {
        // Step.1 组装查询条件
        QueryWrapper<FilmDrama> queryWrapper = QueryGenerator.initQueryWrapper(filmDrama, request.getParameterMap());
        LoginUser sysUser = (LoginUser) SecurityUtils.getSubject().getPrincipal();

        //Step.2 获取导出数据
        List<FilmDramaPage> pageList = new ArrayList<FilmDramaPage>();
        List<FilmDrama> filmDramaList = filmDramaService.list(queryWrapper);

        // 导出剧目信息时 同时导出剧集管理
        for (FilmDrama temp : filmDramaList) {
            FilmDramaPage vo = new FilmDramaPage();
            BeanUtils.copyProperties(temp, vo);
            List<FilmDramaSeries> filmDramaSeriesList = filmDramaSeriesService.selectByMainId(temp.getId());
            vo.setFilmDramaSeriesList(filmDramaSeriesList);
            pageList.add(vo);
        }
        //Step.3 调用AutoPoi导出Excel
        ModelAndView mv = new ModelAndView(new JeecgEntityExcelView());
        mv.addObject(NormalExcelConstants.FILE_NAME, "剧目信息");
        mv.addObject(NormalExcelConstants.CLASS, FilmDramaPage.class);
        mv.addObject(NormalExcelConstants.PARAMS, new ExportParams("剧目信息数据", "导出人:" + sysUser.getRealname(), "剧目信息"));
        mv.addObject(NormalExcelConstants.DATA_LIST, pageList);
        return mv;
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
        MultipartHttpServletRequest multipartRequest = (MultipartHttpServletRequest) request;
        Map<String, MultipartFile> fileMap = multipartRequest.getFileMap();
        for (Map.Entry<String, MultipartFile> entity : fileMap.entrySet()) {
            MultipartFile file = entity.getValue();// 获取上传文件对象
            ImportParams params = new ImportParams();
            params.setTitleRows(2);
            params.setHeadRows(1);
            params.setNeedSave(true);
            try {
                List<FilmDramaPage> list = ExcelImportUtil.importExcel(file.getInputStream(), FilmDramaPage.class, params);
                for (FilmDramaPage page : list) {
                    FilmDrama po = new FilmDrama();
                    BeanUtils.copyProperties(page, po);
                    filmDramaService.saveMain(po);
                }
                return Result.OK("文件导入成功！数据行数:" + list.size());
            } catch (Exception e) {
                log.error(e.getMessage(), e);
                return Result.error("文件导入失败:" + e.getMessage());
            } finally {
                try {
                    file.getInputStream().close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
        return Result.OK("文件导入失败！");
    }

    @AutoLog(value = "剧目管理-同步媒资")
    @ApiOperation(value = "剧目管理-同步媒资", notes = "剧目管理-同步媒资")
    @PostMapping(value = "/synchronous")
    public Result<?> synchronousFromMeizi() {
        filmDramaService.synchronousFromMeizi();
        return Result.ok();
    }

    @AutoLog(value = "剧目管理-提审")
    @ApiOperation(value = "剧目管理-提审", notes = "剧目管理-提审")
    @PostMapping(value = "/mediaDramaArraign")
    public Result<?> mediaDramaArraign(@RequestBody FilmDrama drama) throws Exception {
        filmDramaService.mediaDramaArraign(drama.getId());
        return Result.ok();
    }

    @AutoLog(value = "剧目管理-更新审核")
    @ApiOperation(value = "剧目管理-更新审核", notes = "剧目管理-更新审核")
    @PostMapping(value = "/mediaDramaArraignAgain")
    public Result<?> mediaDramaArraignAgain(@RequestBody FilmDrama drama) throws Exception {
        filmDramaService.mediaDramaArraignAgain(drama.getId());
        return Result.ok();
    }

    @ApiOperation(value = "剧目管理-获取审核信息(接口调用)", notes = "剧目管理-获取审核信息")
    @GetMapping(value = "/dramaArraignInfo")
    public Result<?> verifyDetail(Integer dramaId) {
        return Result.OK(filmDramaService.wexinAuditEventDramaTest(dramaId));
    }

    @ApiOperation(value = "剧目授权-新增授权", notes = "剧目授权-新增授权")
    @PostMapping(value = "/empower/save")
    public Result<?> empowerAdd(@RequestBody FilmDramaEmpowerVo vo) {
        filmDramaEmpowerService.saveOne(vo);
        return Result.ok();
    }

    @ApiOperation(value = "剧目授权-编辑授权", notes = "剧目授权-编辑授权")
    @PostMapping(value = "/empower/edit")
    public Result<?> empowerEdit(@RequestBody FilmDramaEmpower empower) {
        filmDramaEmpowerService.edit(empower);
        return Result.ok();
    }

    @ApiOperation(value = "剧目授权-取消授权", notes = "剧目授权-取消授权")
    @PostMapping(value = "/empower/cancel")
    public Result<?> empowerCancel(String id) {
        filmDramaEmpowerService.cancel(id);
        return Result.ok();
    }

    @ApiOperation(value = "剧目授权-删除授权记录", notes = "剧目授权-删除授权记录")
    @DeleteMapping(value = "/empower/delete/{id}")
    public Result<?> empowerDelete(@PathVariable String id) {
        filmDramaEmpowerService.deleteById(id);
        return Result.ok();
    }

    @ApiOperation(value = "剧目授权-列表查询", notes = "剧目授权-列表查询")
    @GetMapping(value = "/empower/pages")
    public Result<?> empowerPages(@RequestParam("pageNo") Integer pageNo,
                                  @RequestParam("pageSize") Integer pageSize) {
        return Result.ok(filmDramaEmpowerService.pages(pageNo, pageSize, null));
    }

    @ApiOperation(value = "剧目授权-可选剧目", notes = "剧目授权-可选剧目")
    @GetMapping(value = "/empower/options")
    public Result<?> empowerOptions() {
        return Result.ok(filmDramaEmpowerService.dramaOptions());
    }

    @Resource
    private AppIdAndSecretUtil appIdAndSecretUtil;

    @ApiOperation(value = "剧目授权-可选剧目", notes = "剧目授权-可选剧目")
    @GetMapping(value = "/empower/test")
    public Result<?> test() {
        Integer dramaId = 100723;
        List<String> idAndSec = appIdAndSecretUtil.getAppIdAndSecret(ObtainUserUtils.getUser().getOrgCode());
        MeiziArraignDramaInfoVo res = WeChatClient.mediaDramaDetail(idAndSec.get(0), idAndSec.get(1), dramaId);
        System.out.println("res=" + res.toString());
        return Result.ok();
    }


}
