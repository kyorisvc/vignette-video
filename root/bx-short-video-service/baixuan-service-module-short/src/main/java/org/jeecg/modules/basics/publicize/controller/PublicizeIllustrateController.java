package org.jeecg.modules.basics.publicize.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.aspect.annotation.AutoLog;
import org.jeecg.common.system.base.controller.JeecgController;
import org.jeecg.common.system.query.QueryGenerator;
import org.jeecg.modules.basics.allocat.util.ObtainUserUtils;
import org.jeecg.modules.basics.publicize.entity.PublicizeIllustrate;
import org.jeecg.modules.basics.publicize.service.IPublicizeIllustrateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Arrays;

/**
 * @Description: 推广说明
 * @Author: jeecg-boot
 * @Date: 2024-07-25
 * @Version: V1.0
 */
@Slf4j
@Api(tags = "推广说明")
@RestController
@RequestMapping("/publicize/publicizeIllustrate")
public class PublicizeIllustrateController extends JeecgController<PublicizeIllustrate, IPublicizeIllustrateService> {
    @Autowired
    private IPublicizeIllustrateService publicizeIllustrateService;

    /**
     * 分页列表查询
     *
     * @param publicizeIllustrate
     * @param pageNo
     * @param pageSize
     * @param req
     * @return
     */
    @AutoLog(value = "推广说明-分页列表查询")
    @ApiOperation(value = "推广说明-分页列表查询", notes = "推广说明-分页列表查询")
    @GetMapping(value = "/list")
    public Result<?> queryPageList(PublicizeIllustrate publicizeIllustrate,
                                   @RequestParam(name = "pageNo", defaultValue = "1") Integer pageNo,
                                   @RequestParam(name = "pageSize", defaultValue = "10") Integer pageSize,
                                   HttpServletRequest req) {
        QueryWrapper<PublicizeIllustrate> queryWrapper = QueryGenerator.initQueryWrapper(publicizeIllustrate, req.getParameterMap());
        Page<PublicizeIllustrate> page = new Page<PublicizeIllustrate>(pageNo, pageSize);
        queryWrapper.likeRight("sys_org_code", ObtainUserUtils.getUser().getOrgCode());
        IPage<PublicizeIllustrate> pageList = publicizeIllustrateService.page(page, queryWrapper);
        return Result.OK(pageList);
    }

    /**
     * 添加
     *
     * @param publicizeIllustrate
     * @return
     */
    @AutoLog(value = "推广说明-添加")
    @ApiOperation(value = "推广说明-添加", notes = "推广说明-添加")
    @PostMapping(value = "/add")
    public Result<?> add(@RequestBody PublicizeIllustrate publicizeIllustrate) {
        publicizeIllustrateService.save(publicizeIllustrate);
        return Result.OK("添加成功！");
    }

    /**
     * 编辑
     *
     * @param publicizeIllustrate
     * @return
     */
    @AutoLog(value = "推广说明-编辑")
    @ApiOperation(value = "推广说明-编辑", notes = "推广说明-编辑")
    @RequestMapping(value = "/edit", method = {RequestMethod.PUT, RequestMethod.POST})
    public Result<?> edit(@RequestBody PublicizeIllustrate publicizeIllustrate) {
        publicizeIllustrateService.updateById(publicizeIllustrate);
        return Result.OK("编辑成功!");
    }

    /**
     * 通过id删除
     *
     * @param id
     * @return
     */
    @AutoLog(value = "推广说明-通过id删除")
    @ApiOperation(value = "推广说明-通过id删除", notes = "推广说明-通过id删除")
    @DeleteMapping(value = "/delete")
    public Result<?> delete(@RequestParam(name = "id", required = true) String id) {
        publicizeIllustrateService.removeById(id);
        return Result.OK("删除成功!");
    }

    /**
     * 批量删除
     *
     * @param ids
     * @return
     */
    @AutoLog(value = "推广说明-批量删除")
    @ApiOperation(value = "推广说明-批量删除", notes = "推广说明-批量删除")
    @DeleteMapping(value = "/deleteBatch")
    public Result<?> deleteBatch(@RequestParam(name = "ids", required = true) String ids) {
        this.publicizeIllustrateService.removeByIds(Arrays.asList(ids.split(",")));
        return Result.OK("批量删除成功！");
    }

    /**
     * 通过id查询
     *
     * @param id
     * @return
     */
    @AutoLog(value = "推广说明-通过id查询")
    @ApiOperation(value = "推广说明-通过id查询", notes = "推广说明-通过id查询")
    @GetMapping(value = "/queryById")
    public Result<?> queryById(@RequestParam(name = "id", required = true) String id) {
        PublicizeIllustrate publicizeIllustrate = publicizeIllustrateService.getById(id);
        return Result.OK(publicizeIllustrate);
    }

    /**
     * 导出excel
     *
     * @param request
     * @param publicizeIllustrate
     */
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, PublicizeIllustrate publicizeIllustrate) {
        return super.exportXls(request, publicizeIllustrate, PublicizeIllustrate.class, "推广说明");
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
        return super.importExcel(request, response, PublicizeIllustrate.class);
    }

}
