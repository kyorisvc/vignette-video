package org.jeecg.modules.basics.publicize.controller;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.aspect.annotation.AutoLog;
import org.jeecg.common.constant.CommonConstant;
import org.jeecg.common.exception.JeecgBootException;
import org.jeecg.common.system.base.controller.JeecgController;
import org.jeecg.modules.basics.allocat.util.ObtainUserUtils;
import org.jeecg.modules.basics.publicize.entity.PublicizeTask;
import org.jeecg.modules.basics.publicize.service.IPublicizeTaskService;
import org.jeecg.modules.wxApi.film.entity.FilmDrama;
import org.jeecg.modules.wxApi.film.mapper.FilmDramaMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Arrays;
import java.util.Optional;

/**
 * @Description: 推广任务
 * @Author: jeecg-boot
 * @Date: 2024-07-15
 * @Version: V1.0
 */
@Slf4j
@Api(tags = "推广任务")
@RestController
@RequestMapping("/publicize/publicizeTask")
public class PublicizeTaskController extends JeecgController<PublicizeTask, IPublicizeTaskService> {
    @Autowired
    private IPublicizeTaskService publicizeTaskService;

    @Resource
    private FilmDramaMapper filmDramaMapper;

    /**
     * 分页列表查询
     *
     * @param publicizeTask
     * @param pageNo
     * @param pageSize
     * @param req
     * @return
     */
    @AutoLog(value = "推广任务-分页列表查询")
    @ApiOperation(value = "推广任务-分页列表查询", notes = "推广任务-分页列表查询")
    @GetMapping(value = "/list")
    public Result<?> queryPageList(PublicizeTask publicizeTask,
                                   @RequestParam(name = "pageNo", defaultValue = "1") Integer pageNo,
                                   @RequestParam(name = "pageSize", defaultValue = "10") Integer pageSize,
                                   HttpServletRequest req) {
        QueryWrapper<PublicizeTask> queryWrapper = new QueryWrapper<>();
        Page<PublicizeTask> page = new Page<PublicizeTask>(pageNo, pageSize);
        queryWrapper.likeRight(StrUtil.isNotBlank(publicizeTask.getDramaName()), "drama_name", publicizeTask.getDramaName());
        queryWrapper.likeRight("sys_org_code", ObtainUserUtils.getUser().getOrgCode());
        IPage<PublicizeTask> pageList = publicizeTaskService.page(page, queryWrapper);
        return Result.OK(pageList);
    }

    /**
     * 添加
     *
     * @param publicizeTask
     * @return
     */
    @AutoLog(value = "推广任务-添加")
    @ApiOperation(value = "推广任务-添加", notes = "推广任务-添加")
    @PostMapping(value = "/add")
    public Result<?> add(@RequestBody PublicizeTask publicizeTask) {

        Optional.ofNullable(publicizeTask.getOwningPlatform()).orElseThrow(() -> new JeecgBootException("请指定任务所属平台"));
        Optional.ofNullable(publicizeTask.getDramaId()).orElseThrow(() -> new JeecgBootException("请指定剧目"));

        String dramaName;
        String dramaPoster;
        String dramaDescribe;

        QueryWrapper<FilmDrama> wrapper = new QueryWrapper<>();
        wrapper.eq("drama_id", publicizeTask.getDramaId());
        FilmDrama drama = Optional.ofNullable(filmDramaMapper.selectOne(wrapper))
                .orElseThrow(() -> new JeecgBootException("未找到指定剧目"));
        dramaName = drama.getDramaName();
        dramaPoster = drama.getDramaPoster();
        dramaDescribe = drama.getDramaDescribe();

        publicizeTask.setDelFlag(CommonConstant.DEL_FLAG_0);
        publicizeTask.setTaskName(dramaName);
        publicizeTask.setTaskType(1);
        publicizeTask.setDramaName(dramaName);
        publicizeTask.setDramaPoster(dramaPoster);
        publicizeTask.setDramaDescribe(dramaDescribe);

        publicizeTaskService.save(publicizeTask);
        return Result.OK("添加成功！");
    }

    /**
     * 编辑
     *
     * @param publicizeTask
     * @return
     */
    @AutoLog(value = "推广任务-编辑")
    @ApiOperation(value = "推广任务-编辑", notes = "推广任务-编辑")
    @RequestMapping(value = "/edit", method = {RequestMethod.PUT, RequestMethod.POST})
    public Result<?> edit(@RequestBody PublicizeTask publicizeTask) {
        publicizeTaskService.updateById(publicizeTask);
        return Result.OK("编辑成功!");
    }

    /**
     * 通过id删除
     *
     * @param id
     * @return
     */
    @AutoLog(value = "推广任务-通过id删除")
    @ApiOperation(value = "推广任务-通过id删除", notes = "推广任务-通过id删除")
    @DeleteMapping(value = "/delete")
    public Result<?> delete(@RequestParam(name = "id", required = true) String id) {
        publicizeTaskService.removeById(id);
        return Result.OK("删除成功!");
    }

    /**
     * 批量删除
     *
     * @param ids
     * @return
     */
    @AutoLog(value = "推广任务-批量删除")
    @ApiOperation(value = "推广任务-批量删除", notes = "推广任务-批量删除")
    @DeleteMapping(value = "/deleteBatch")
    public Result<?> deleteBatch(@RequestParam(name = "ids", required = true) String ids) {
        this.publicizeTaskService.removeByIds(Arrays.asList(ids.split(",")));
        return Result.OK("批量删除成功！");
    }

    /**
     * 通过id查询
     *
     * @param id
     * @return
     */
    @AutoLog(value = "推广任务-通过id查询")
    @ApiOperation(value = "推广任务-通过id查询", notes = "推广任务-通过id查询")
    @GetMapping(value = "/queryById")
    public Result<?> queryById(@RequestParam(name = "id", required = true) String id) {
        PublicizeTask publicizeTask = publicizeTaskService.getById(id);
        return Result.OK(publicizeTask);
    }

    /**
     * 导出excel
     *
     * @param request
     * @param publicizeTask
     */
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, PublicizeTask publicizeTask) {
        return super.exportXls(request, publicizeTask, PublicizeTask.class, "推广任务");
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
        return super.importExcel(request, response, PublicizeTask.class);
    }

}
