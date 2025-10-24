package org.jeecg.modules.basics.signin.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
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
import org.jeecg.modules.basics.signin.entity.SigninManage;
import org.jeecg.modules.basics.signin.service.ISigninManageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Arrays;

/**
 * @Description: 签到设置
 * @Author: jeecg-boot
 * @Date: 2024-08-16
 * @Version: V1.0
 */
@Slf4j
@Api(tags = "签到设置")
@RestController
@RequestMapping("/signin/signinManage")
public class SigninManageController extends JeecgController<SigninManage, ISigninManageService> {
    @Autowired
    private ISigninManageService signinManageService;

    /**
     * 分页列表查询
     *
     * @param signinManage
     * @param pageNo
     * @param pageSize
     * @param req
     * @return
     */
    @AutoLog(value = "签到设置-分页列表查询")
    @ApiOperation(value = "签到设置-分页列表查询", notes = "签到设置-分页列表查询")
    @GetMapping(value = "/list")
    public Result<?> queryPageList(SigninManage signinManage,
                                   @RequestParam(name = "pageNo", defaultValue = "1") Integer pageNo,
                                   @RequestParam(name = "pageSize", defaultValue = "10") Integer pageSize,
                                   HttpServletRequest req) {
        QueryWrapper<SigninManage> queryWrapper = QueryGenerator.initQueryWrapper(signinManage, req.getParameterMap());
        queryWrapper.likeRight("sys_org_code", ObtainUserUtils.getUser().getOrgCode());
        queryWrapper.eq("del_flag", CommonConstant.DEL_FLAG_0);
        Page<SigninManage> page = new Page<SigninManage>(pageNo, pageSize);
        IPage<SigninManage> pageList = signinManageService.page(page, queryWrapper);
        return Result.OK(pageList);
    }

    /**
     * 添加
     *
     * @param signinManage
     * @return
     */
    @AutoLog(value = "签到设置-添加")
    @ApiOperation(value = "签到设置-添加", notes = "签到设置-添加")
    @PostMapping(value = "/add")
    public Result<?> add(@RequestBody SigninManage signinManage) {
        signinManageService.save(signinManage);
        return Result.OK("添加成功！");
    }

    /**
     * 编辑
     *
     * @param signinManage
     * @return
     */
    @AutoLog(value = "签到设置-编辑")
    @ApiOperation(value = "签到设置-编辑", notes = "签到设置-编辑")
    @RequestMapping(value = "/edit", method = {RequestMethod.PUT, RequestMethod.POST})
    public Result<?> edit(@RequestBody SigninManage signinManage) {
        signinManageService.updateById(signinManage);
        return Result.OK("编辑成功!");
    }

    /**
     * 通过id删除
     *
     * @param id
     * @return
     */
    @AutoLog(value = "签到设置-通过id删除")
    @ApiOperation(value = "签到设置-通过id删除", notes = "签到设置-通过id删除")
    @DeleteMapping(value = "/delete")
    public Result<?> delete(@RequestParam(name = "id", required = true) String id) {
        signinManageService.removeById(id);
        return Result.OK("删除成功!");
    }

    /**
     * 批量删除
     *
     * @param ids
     * @return
     */
    @AutoLog(value = "签到设置-批量删除")
    @ApiOperation(value = "签到设置-批量删除", notes = "签到设置-批量删除")
    @DeleteMapping(value = "/deleteBatch")
    public Result<?> deleteBatch(@RequestParam(name = "ids", required = true) String ids) {
        this.signinManageService.removeByIds(Arrays.asList(ids.split(",")));
        return Result.OK("批量删除成功！");
    }

    /**
     * 通过id查询
     *
     * @param id
     * @return
     */
    @AutoLog(value = "签到设置-通过id查询")
    @ApiOperation(value = "签到设置-通过id查询", notes = "签到设置-通过id查询")
    @GetMapping(value = "/queryById")
    public Result<?> queryById(@RequestParam(name = "id", required = true) String id) {
        SigninManage signinManage = signinManageService.getById(id);
        return Result.OK(signinManage);
    }

    /**
     * 导出excel
     *
     * @param request
     * @param signinManage
     */
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, SigninManage signinManage) {
        return super.exportXls(request, signinManage, SigninManage.class, "签到设置");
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
        return super.importExcel(request, response, SigninManage.class);
    }

}
