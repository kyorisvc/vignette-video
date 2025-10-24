package org.jeecg.modules.basics.film.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.aspect.annotation.AutoLog;
import org.jeecg.common.constant.CommonConstant;
import org.jeecg.common.system.base.controller.JeecgController;
import org.jeecg.common.system.query.QueryGenerator;
import org.jeecg.modules.basics.allocat.util.ObtainUserUtils;
import org.jeecg.modules.basics.common.constant.DramaStatusConstant;
import org.jeecg.modules.basics.film.entity.FilmDlassify;
import org.jeecg.modules.basics.film.service.IFilmDlassifyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

/**
 * @Description: 影片分类
 * @Author: jeecg-boot
 * @Date: 2024-05-02
 * @Version: V1.0
 */
@Slf4j
@Api(tags = "影片分类")
@RestController
@RequestMapping("/film/filmDlassify")
public class FilmDlassifyController extends JeecgController<FilmDlassify, IFilmDlassifyService> {
    @Autowired
    private IFilmDlassifyService filmDlassifyService;

    /**
     * 分页列表查询
     *
     * @param filmDlassify
     * @param pageNo
     * @param pageSize
     * @param req
     * @return
     */
    @AutoLog(value = "影片分类-分页列表查询")
    @ApiOperation(value = "影片分类-分页列表查询", notes = "影片分类-分页列表查询")
    @GetMapping(value = "/list")
    public Result<?> queryPageList(FilmDlassify filmDlassify,
                                   @RequestParam(name = "pageNo", defaultValue = "1") Integer pageNo,
                                   @RequestParam(name = "pageSize", defaultValue = "10") Integer pageSize,
                                   HttpServletRequest req) {
        QueryWrapper<FilmDlassify> queryWrapper = QueryGenerator.initQueryWrapper(filmDlassify, req.getParameterMap());
        Page<FilmDlassify> page = new Page<FilmDlassify>(pageNo, pageSize);
        Page<FilmDlassify> pageList = page.setRecords(filmDlassifyService.listFilmDlassify(filmDlassify));
        return Result.OK(pageList);
    }

    /**
     * 不分页列表查询 下拉选择时使用
     *
     * @param filmDlassify
     * @param req
     * @return
     */
    @AutoLog(value = "影片分类-查询")
    @ApiOperation(value = "影片分类-查询", notes = "影片分类-查询")
    @GetMapping(value = "/queryList")
    public Result<?> queryList(FilmDlassify filmDlassify,
                               HttpServletRequest req) {
        QueryWrapper<FilmDlassify> queryWrapper = QueryGenerator.initQueryWrapper(filmDlassify, req.getParameterMap());
        // 这儿的查询都是查询正常显示的分类
        filmDlassify.setClassifyStatus(DramaStatusConstant.STATUS_NORMAL);
        filmDlassify.setSysOrgCode(ObtainUserUtils.getUser().getOrgCode());
        List<FilmDlassify> filmDlassifies = filmDlassifyService.listFilmDlassify(filmDlassify);
        return Result.OK(filmDlassifies);
    }

    /**
     * 添加
     *
     * @param filmDlassify
     * @return
     */
    @AutoLog(value = "影片分类-添加")
    @ApiOperation(value = "影片分类-添加", notes = "影片分类-添加")
    @PostMapping(value = "/add")
    public Result<?> add(@RequestBody FilmDlassify filmDlassify) {
        filmDlassify.setCreateTime(new Date());
        filmDlassify.setCreateBy(ObtainUserUtils.getUserName());
        filmDlassify.setDelFlag(CommonConstant.DEL_FLAG_0);
        filmDlassifyService.save(filmDlassify);
        return Result.OK("添加成功！");
    }

    /**
     * 编辑
     *
     * @param filmDlassify
     * @return
     */
    @AutoLog(value = "影片分类-编辑")
    @ApiOperation(value = "影片分类-编辑", notes = "影片分类-编辑")
    @RequestMapping(value = "/edit", method = {RequestMethod.PUT, RequestMethod.POST})
    public Result<?> edit(@RequestBody FilmDlassify filmDlassify) {
        filmDlassify.setUpdateTime(new Date());
        filmDlassify.setUpdateBy(ObtainUserUtils.getUserName());
        filmDlassifyService.updateById(filmDlassify);
        return Result.OK("编辑成功!");
    }

    /**
     * 通过id删除
     *
     * @param id
     * @return
     */
    @AutoLog(value = "影片分类-通过id删除")
    @ApiOperation(value = "影片分类-通过id删除", notes = "影片分类-通过id删除")
    @DeleteMapping(value = "/delete")
    public Result<?> delete(@RequestParam(name = "id", required = true) String id) {
        filmDlassifyService.deleteById(id);
        return Result.OK("删除成功!");
    }

    /**
     * 批量删除
     *
     * @param ids
     * @return
     */
    @AutoLog(value = "影片分类-批量删除")
    @ApiOperation(value = "影片分类-批量删除", notes = "影片分类-批量删除")
    @DeleteMapping(value = "/deleteBatch")
    public Result<?> deleteBatch(@RequestParam(name = "ids", required = true) String ids) {
        this.filmDlassifyService.deleteByIds(Arrays.asList(ids.split(",")));
        return Result.OK("批量删除成功！");
    }

    /**
     * 通过id查询
     *
     * @param id
     * @return
     */
    @AutoLog(value = "影片分类-通过id查询")
    @ApiOperation(value = "影片分类-通过id查询", notes = "影片分类-通过id查询")
    @GetMapping(value = "/queryById")
    public Result<?> queryById(@RequestParam(name = "id", required = true) String id) {
        FilmDlassify filmDlassify = filmDlassifyService.getById(id);
        return Result.OK(filmDlassify);
    }

    /**
     * 导出excel
     *
     * @param request
     * @param filmDlassify
     */
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, FilmDlassify filmDlassify) {
        return super.exportXls(request, filmDlassify, FilmDlassify.class, "影片分类");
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
        return super.importExcel(request, response, FilmDlassify.class);
    }

}
