package org.jeecg.modules.basics.publicize.controller;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.aspect.annotation.AutoLog;
import org.jeecg.common.system.base.controller.JeecgController;
import org.jeecg.modules.basics.allocat.util.ObtainUserUtils;
import org.jeecg.modules.basics.publicize.entity.PublicizeDivide;
import org.jeecg.modules.basics.publicize.service.IPublicizeDivideService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Arrays;
import java.util.List;

/**
 * @Description: 分成记录
 * @Author: jeecg-boot
 * @Date: 2024-07-15
 * @Version: V1.0
 */
@Slf4j
@Api(tags = "分成记录")
@RestController
@RequestMapping("/publicize/publicizeDivide")
public class PublicizeDivideController extends JeecgController<PublicizeDivide, IPublicizeDivideService> {
    @Autowired
    private IPublicizeDivideService publicizeDivideService;

    /**
     * 分页列表查询
     *
     * @param publicizeDivide
     * @param pageNo
     * @param pageSize
     * @param req
     * @return
     */
    @AutoLog(value = "分成记录-分页列表查询")
    @ApiOperation(value = "分成记录-分页列表查询", notes = "分成记录-分页列表查询")
    @GetMapping(value = "/list")
    public Result<?> queryPageList(PublicizeDivide publicizeDivide,
                                   @RequestParam(name = "pageNo", defaultValue = "1") Integer pageNo,
                                   @RequestParam(name = "pageSize", defaultValue = "10") Integer pageSize,
                                   HttpServletRequest req) {
        QueryWrapper<PublicizeDivide> queryWrapper = new QueryWrapper<>();
        queryWrapper.likeRight(StrUtil.isNotBlank(publicizeDivide.getSearchValue()), "member_id", publicizeDivide.getSearchValue())
                .or().likeRight(StrUtil.isNotBlank(publicizeDivide.getSearchValue()), "member_name", publicizeDivide.getSearchValue())
                .or().likeRight(StrUtil.isNotBlank(publicizeDivide.getSearchValue()), "drama_name", publicizeDivide.getSearchValue());
        queryWrapper.eq(ObjectUtil.isNotNull(publicizeDivide.getSettleAccountsState()), "settle_accounts_state", publicizeDivide.getSettleAccountsState());
        queryWrapper.likeRight("sys_org_code", ObtainUserUtils.getUser().getOrgCode());
        Page<PublicizeDivide> page = new Page<PublicizeDivide>(pageNo, pageSize);
        IPage<PublicizeDivide> pageList = publicizeDivideService.page(page, queryWrapper);
        return Result.OK(pageList);
    }

    /**
     * 添加
     *
     * @param publicizeDivide
     * @return
     */
    @AutoLog(value = "分成记录-添加")
    @ApiOperation(value = "分成记录-添加", notes = "分成记录-添加")
    @PostMapping(value = "/add")
    public Result<?> add(@RequestBody PublicizeDivide publicizeDivide) {
        publicizeDivideService.save(publicizeDivide);
        return Result.OK("添加成功！");
    }

    /**
     * 编辑
     *
     * @param publicizeDivide
     * @return
     */
    @AutoLog(value = "分成记录-编辑")
    @ApiOperation(value = "分成记录-编辑", notes = "分成记录-编辑")
    @RequestMapping(value = "/edit", method = {RequestMethod.PUT, RequestMethod.POST})
    public Result<?> edit(@RequestBody PublicizeDivide publicizeDivide) {
        publicizeDivideService.updateById(publicizeDivide);
        return Result.OK("编辑成功!");
    }

    @ApiOperation(value = "分成记录-结算", notes = "分成记录-结算")
    @PostMapping(value = "/settlement")
    public Result<?> settlement(@RequestBody List<String> ids) {
        publicizeDivideService.settlementBatchByIds(ids);
        return Result.ok();
    }

    @ApiOperation(value = "分成记录-结算所有", notes = "分成记录-结算所有")
    @PostMapping(value = "/settlementAll")
    public Result<?> settlementAll() {
        publicizeDivideService.settlementAll();
        return Result.ok();
    }

    /**
     * 通过id删除
     *
     * @param id
     * @return
     */
    @AutoLog(value = "分成记录-通过id删除")
    @ApiOperation(value = "分成记录-通过id删除", notes = "分成记录-通过id删除")
    @DeleteMapping(value = "/delete")
    public Result<?> delete(@RequestParam(name = "id", required = true) String id) {
        publicizeDivideService.removeById(id);
        return Result.OK("删除成功!");
    }

    /**
     * 批量删除
     *
     * @param ids
     * @return
     */
    @AutoLog(value = "分成记录-批量删除")
    @ApiOperation(value = "分成记录-批量删除", notes = "分成记录-批量删除")
    @DeleteMapping(value = "/deleteBatch")
    public Result<?> deleteBatch(@RequestParam(name = "ids", required = true) String ids) {
        this.publicizeDivideService.removeByIds(Arrays.asList(ids.split(",")));
        return Result.OK("批量删除成功！");
    }

    /**
     * 通过id查询
     *
     * @param id
     * @return
     */
    @AutoLog(value = "分成记录-通过id查询")
    @ApiOperation(value = "分成记录-通过id查询", notes = "分成记录-通过id查询")
    @GetMapping(value = "/queryById")
    public Result<?> queryById(@RequestParam(name = "id", required = true) String id) {
        PublicizeDivide publicizeDivide = publicizeDivideService.getById(id);
        return Result.OK(publicizeDivide);
    }

    /**
     * 导出excel
     *
     * @param request
     * @param publicizeDivide
     */
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, PublicizeDivide publicizeDivide) {
        return super.exportXls(request, publicizeDivide, PublicizeDivide.class, "分成记录");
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
        return super.importExcel(request, response, PublicizeDivide.class);
    }

}
