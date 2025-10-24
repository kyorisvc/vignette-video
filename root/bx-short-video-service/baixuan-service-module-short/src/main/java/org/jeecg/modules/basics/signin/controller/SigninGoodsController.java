package org.jeecg.modules.basics.signin.controller;

import java.util.Arrays;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.jeecg.common.api.vo.Result;
import org.jeecg.common.constant.CommonConstant;
import org.jeecg.common.system.query.QueryGenerator;
import org.jeecg.common.aspect.annotation.AutoLog;
import org.jeecg.modules.basics.allocat.util.ObtainUserUtils;
import org.jeecg.modules.basics.signin.entity.SigninGoods;
import org.jeecg.modules.basics.signin.service.ISigninGoodsService;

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
 * @Description: 商品设置
 * @Author: jeecg-boot
 * @Date: 2024-08-16
 * @Version: V1.0
 */
@Slf4j
@Api(tags = "商品设置")
@RestController
@RequestMapping("/signin/signinGoods")
public class SigninGoodsController extends JeecgController<SigninGoods, ISigninGoodsService> {
    @Autowired
    private ISigninGoodsService signinGoodsService;

    /**
     * 分页列表查询
     *
     * @param signinGoods
     * @param pageNo
     * @param pageSize
     * @param req
     * @return
     */
    @AutoLog(value = "商品设置-分页列表查询")
    @ApiOperation(value = "商品设置-分页列表查询", notes = "商品设置-分页列表查询")
    @GetMapping(value = "/list")
    public Result<?> queryPageList(SigninGoods signinGoods,
                                   @RequestParam(name = "pageNo", defaultValue = "1") Integer pageNo,
                                   @RequestParam(name = "pageSize", defaultValue = "10") Integer pageSize,
                                   HttpServletRequest req) {
        QueryWrapper<SigninGoods> queryWrapper = QueryGenerator.initQueryWrapper(signinGoods, req.getParameterMap());
        queryWrapper.likeRight("sys_org_code", ObtainUserUtils.getUser().getOrgCode());
        queryWrapper.eq("del_flag", CommonConstant.DEL_FLAG_0);
        Page<SigninGoods> page = new Page<SigninGoods>(pageNo, pageSize);
        IPage<SigninGoods> pageList = signinGoodsService.page(page, queryWrapper);
        return Result.OK(pageList);
    }

    /**
     * 添加
     *
     * @param signinGoods
     * @return
     */
    @AutoLog(value = "商品设置-添加")
    @ApiOperation(value = "商品设置-添加", notes = "商品设置-添加")
    @PostMapping(value = "/add")
    public Result<?> add(@RequestBody SigninGoods signinGoods) {
        signinGoodsService.save(signinGoods);
        return Result.OK("添加成功！");
    }

    /**
     * 编辑
     *
     * @param signinGoods
     * @return
     */
    @AutoLog(value = "商品设置-编辑")
    @ApiOperation(value = "商品设置-编辑", notes = "商品设置-编辑")
    @RequestMapping(value = "/edit", method = {RequestMethod.PUT, RequestMethod.POST})
    public Result<?> edit(@RequestBody SigninGoods signinGoods) {
        signinGoodsService.updateById(signinGoods);
        return Result.OK("编辑成功!");
    }

    /**
     * 通过id删除
     *
     * @param id
     * @return
     */
    @AutoLog(value = "商品设置-通过id删除")
    @ApiOperation(value = "商品设置-通过id删除", notes = "商品设置-通过id删除")
    @DeleteMapping(value = "/delete")
    public Result<?> delete(@RequestParam(name = "id", required = true) String id) {
        signinGoodsService.removeById(id);
        return Result.OK("删除成功!");
    }

    /**
     * 批量删除
     *
     * @param ids
     * @return
     */
    @AutoLog(value = "商品设置-批量删除")
    @ApiOperation(value = "商品设置-批量删除", notes = "商品设置-批量删除")
    @DeleteMapping(value = "/deleteBatch")
    public Result<?> deleteBatch(@RequestParam(name = "ids", required = true) String ids) {
        this.signinGoodsService.removeByIds(Arrays.asList(ids.split(",")));
        return Result.OK("批量删除成功！");
    }

    /**
     * 通过id查询
     *
     * @param id
     * @return
     */
    @AutoLog(value = "商品设置-通过id查询")
    @ApiOperation(value = "商品设置-通过id查询", notes = "商品设置-通过id查询")
    @GetMapping(value = "/queryById")
    public Result<?> queryById(@RequestParam(name = "id", required = true) String id) {
        SigninGoods signinGoods = signinGoodsService.getById(id);
        return Result.OK(signinGoods);
    }

    /**
     * 导出excel
     *
     * @param request
     * @param signinGoods
     */
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, SigninGoods signinGoods) {
        return super.exportXls(request, signinGoods, SigninGoods.class, "商品设置");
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
        return super.importExcel(request, response, SigninGoods.class);
    }

}
