package org.jeecg.modules.basics.signin.controller;

import java.util.Arrays;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.jeecg.common.api.vo.Result;
import org.jeecg.common.constant.CommonConstant;
import org.jeecg.common.system.query.QueryGenerator;
import org.jeecg.common.aspect.annotation.AutoLog;
import org.jeecg.modules.basics.allocat.util.ObtainUserUtils;
import org.jeecg.modules.basics.signin.entity.SigninTask;
import org.jeecg.modules.basics.signin.service.ISigninTaskService;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.jeecg.common.system.base.controller.JeecgController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * @Description: 任务设置
 * @Author: jeecg-boot
 * @Date: 2024-08-16
 * @Version: V1.0
 */
@Slf4j
@Api(tags = "任务设置")
@RestController
@RequestMapping("/signin/signinTask")
public class SigninTaskController extends JeecgController<SigninTask, ISigninTaskService> {
    @Autowired
    private ISigninTaskService signinTaskService;

    /**
     * 分页列表查询
     *
     * @param signinTask
     * @param pageNo
     * @param pageSize
     * @param req
     * @return
     */
    @AutoLog(value = "任务设置-分页列表查询")
    @ApiOperation(value = "任务设置-分页列表查询", notes = "任务设置-分页列表查询")
    @GetMapping(value = "/list")
    public Result<?> queryPageList(SigninTask signinTask,
                                   @RequestParam(name = "pageNo", defaultValue = "1") Integer pageNo,
                                   @RequestParam(name = "pageSize", defaultValue = "10") Integer pageSize,
                                   HttpServletRequest req) {
        QueryWrapper<SigninTask> queryWrapper = QueryGenerator.initQueryWrapper(signinTask, req.getParameterMap());
        queryWrapper.likeRight("sys_org_code", ObtainUserUtils.getUser().getOrgCode());
        queryWrapper.eq("del_flag", CommonConstant.DEL_FLAG_0);
        Page<SigninTask> page = new Page<SigninTask>(pageNo, pageSize);
        IPage<SigninTask> pageList = signinTaskService.page(page, queryWrapper);
        return Result.OK(pageList);
    }

    /**
     * 添加
     *
     * @param signinTask
     * @return
     */
    @AutoLog(value = "任务设置-添加")
    @ApiOperation(value = "任务设置-添加", notes = "任务设置-添加")
    @PostMapping(value = "/add")
    public Result<?> add(@RequestBody SigninTask signinTask) {
        signinTaskService.save(signinTask);
        return Result.OK("添加成功！");
    }

    /**
     * 编辑
     *
     * @param signinTask
     * @return
     */
    @AutoLog(value = "任务设置-编辑")
    @ApiOperation(value = "任务设置-编辑", notes = "任务设置-编辑")
    @RequestMapping(value = "/edit", method = {RequestMethod.PUT, RequestMethod.POST})
    public Result<?> edit(@RequestBody SigninTask signinTask) {
        signinTaskService.updateById(signinTask);
        return Result.OK("编辑成功!");
    }

    /**
     * 通过id删除
     *
     * @param id
     * @return
     */
    @AutoLog(value = "任务设置-通过id删除")
    @ApiOperation(value = "任务设置-通过id删除", notes = "任务设置-通过id删除")
    @DeleteMapping(value = "/delete")
    public Result<?> delete(@RequestParam(name = "id", required = true) String id) {
        signinTaskService.removeById(id);
        return Result.OK("删除成功!");
    }

    /**
     * 批量删除
     *
     * @param ids
     * @return
     */
    @AutoLog(value = "任务设置-批量删除")
    @ApiOperation(value = "任务设置-批量删除", notes = "任务设置-批量删除")
    @DeleteMapping(value = "/deleteBatch")
    public Result<?> deleteBatch(@RequestParam(name = "ids", required = true) String ids) {
        this.signinTaskService.removeByIds(Arrays.asList(ids.split(",")));
        return Result.OK("批量删除成功！");
    }

    /**
     * 通过id查询
     *
     * @param id
     * @return
     */
    @AutoLog(value = "任务设置-通过id查询")
    @ApiOperation(value = "任务设置-通过id查询", notes = "任务设置-通过id查询")
    @GetMapping(value = "/queryById")
    public Result<?> queryById(@RequestParam(name = "id", required = true) String id) {
        SigninTask signinTask = signinTaskService.getById(id);
        return Result.OK(signinTask);
    }

    /**
     * 导出excel
     *
     * @param request
     * @param signinTask
     */
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, SigninTask signinTask) {
        return super.exportXls(request, signinTask, SigninTask.class, "任务设置");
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
        return super.importExcel(request, response, SigninTask.class);
    }

}
