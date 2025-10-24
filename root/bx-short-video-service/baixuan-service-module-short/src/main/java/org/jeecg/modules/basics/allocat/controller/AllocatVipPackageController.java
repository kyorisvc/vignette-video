package org.jeecg.modules.basics.allocat.controller;

import java.util.Arrays;
import java.util.Date;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.jeecg.common.api.vo.Result;
import org.jeecg.common.aspect.annotation.AutoLog;
import org.jeecg.common.constant.CommonConstant;
import org.jeecg.modules.basics.allocat.entity.AllocatVipPackage;
import org.jeecg.modules.basics.allocat.service.IAllocatVipPackageService;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.jeecg.common.system.base.controller.JeecgController;

import org.jeecg.modules.basics.allocat.util.ObtainUserUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * @Description: 套餐管理
 * @Author: jeecg-boot
 * @Date: 2024-04-24
 * @Version: V1.0
 */
@Slf4j
@Api(tags = "VIP套餐-套餐管理")
@RestController
@RequestMapping("/vip/pipPackage")
public class AllocatVipPackageController extends JeecgController<AllocatVipPackage, IAllocatVipPackageService> {
    @Autowired
    private IAllocatVipPackageService vipPackageService;

    /**
     * 分页列表查询
     *
     * @param vipPackage
     * @param pageNo
     * @param pageSize
     * @param req
     * @return
     */
    @AutoLog(value = "VIP套餐-套餐管理-分页列表查询")
    @ApiOperation(value = "VIP套餐-套餐管理-分页列表查询", notes = "VIP套餐-套餐管理-分页列表查询")
    @GetMapping(value = "/list")
    public Result<?> queryPageList(AllocatVipPackage vipPackage,
                                   @RequestParam(name = "pageNo", defaultValue = "1") Integer pageNo,
                                   @RequestParam(name = "pageSize", defaultValue = "10") Integer pageSize,
                                   HttpServletRequest req) {
        Result<IPage<AllocatVipPackage>> result = new Result<IPage<AllocatVipPackage>>();
        Page<AllocatVipPackage> page = new Page<AllocatVipPackage>(pageNo, pageSize);
        IPage<AllocatVipPackage> pageList = page.setRecords(vipPackageService.listAllVipPackage(vipPackage));
        return Result.OK(pageList);
    }

    /**
     * 添加
     *
     * @param vipPackage
     * @return
     */
    @AutoLog(value = "VIP套餐-套餐管理-添加")
    @ApiOperation(value = "VIP套餐-套餐管理-添加", notes = "VIP套餐-套餐管理-添加")
    @PostMapping(value = "/add")
    public Result<?> add(@RequestBody AllocatVipPackage vipPackage) {
        vipPackage.setDelFlag(CommonConstant.DEL_FLAG_0);
        vipPackage.setCreateBy(ObtainUserUtils.getUserName());
        vipPackage.setCreateTime(new Date());
        vipPackageService.save(vipPackage);
        return Result.OK("添加成功！");
    }

    /**
     * 编辑
     *
     * @param vipPackage
     * @return
     */
    @AutoLog(value = "VIP套餐-套餐管理-编辑")
    @ApiOperation(value = "VIP套餐-套餐管理-编辑", notes = "VIP套餐-套餐管理-编辑")
    @RequestMapping(value = "/edit", method = {RequestMethod.PUT, RequestMethod.POST})
    public Result<?> edit(@RequestBody AllocatVipPackage vipPackage) {
        vipPackage.setUpdateTime(new Date());
        vipPackage.setCreateBy(ObtainUserUtils.getUserName());
        vipPackageService.updateById(vipPackage);
        return Result.OK("编辑成功!");
    }

    /**
     * 通过id删除
     *
     * @param id
     * @return
     */
    @AutoLog(value = "VIP套餐-套餐管理-通过id删除")
    @ApiOperation(value = "VIP套餐-套餐管理-通过id删除", notes = "VIP套餐-套餐管理-通过id删除")
    @DeleteMapping(value = "/delete")
    public Result<?> delete(@RequestParam(name = "id", required = true) String id) {
        vipPackageService.deleteVipEequityById(id);
        return Result.OK("删除成功!");
    }

    /**
     * 批量删除
     *
     * @param ids
     * @return
     */
    @AutoLog(value = "VIP套餐-套餐管理-批量删除")
    @ApiOperation(value = "VIP套餐-套餐管理-批量删除", notes = "VIP套餐-套餐管理-批量删除")
    @DeleteMapping(value = "/deleteBatch")
    public Result<?> deleteBatch(@RequestParam(name = "ids", required = true) String ids) {
        this.vipPackageService.deleteVipEequityByIds(Arrays.asList(ids.split(",")));
        return Result.OK("批量删除成功！");
    }

    /**
     * 通过id查询
     *
     * @param id
     * @return
     */
    @AutoLog(value = "VIP套餐-套餐管理-通过id查询")
    @ApiOperation(value = "VIP套餐-套餐管理-通过id查询", notes = "VIP套餐-套餐管理-通过id查询")
    @GetMapping(value = "/queryById")
    public Result<?> queryById(@RequestParam(name = "id", required = true) String id) {
        AllocatVipPackage vipPackage = vipPackageService.getById(id);
        return Result.OK(vipPackage);
    }

    /**
     * 导出excel
     *
     * @param request
     * @param vipPackage
     */
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, AllocatVipPackage vipPackage) {
        return super.exportXls(request, vipPackage, AllocatVipPackage.class, "VIP套餐-套餐管理");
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
        return super.importExcel(request, response, AllocatVipPackage.class);
    }

    /**
     * 批量上传道具
     *
     * @param ids
     * @return
     */
    @AutoLog(value = "VIP套餐-套餐管理-批量上传道具")
    @ApiOperation(value = "VIP套餐-套餐管理-批量上传道具", notes = "VIP套餐-套餐管理-批量上传道具")
    @PostMapping(value = "/startUploadGoods")
    public Result<?> startUploadGoods(@RequestParam(name = "ids", required = true) String ids) {
        vipPackageService.startUploadGoods(ids);
        return Result.ok();
    }

    /**
     * 查询上传道具
     *
     * @return const x = {
     * upload_item: [
     * {
     * id: "1790668423085223938",
     * name: "1天会员",
     * price: 290,
     * remark: "1天VIP会员，首次开通仅需2.9元",
     * item_url:
     * "https:\/\/baixoss.oss-cn-shenzhen.aliyuncs.com\/bx_video\/panpan\/VIPimg.png",
     * upload_status: 1, // 0-上传中 1-id已经存在 2-上传成功 3-上传失败
     * },
     * ],
     * status: 3, // 0-无任务在运行 1-任务运行中 2-上传失败或部分失败（上传任务已经完成） 3-上传成功
     * errcode: 0,
     * errmsg: "OK",
     * total: 1,
     * end: 1,
     * progress: 1,
     * cost: 1,
     * };
     */
    @AutoLog(value = "VIP套餐-套餐管理-查询上传道具")
    @ApiOperation(value = "VIP套餐-套餐管理-查询上传道具", notes = "VIP套餐-套餐管理-查询上传道具")
    @GetMapping(value = "/getQueryUploadGoods")
    public Result<?> getQueryUploadGoods() {
        return Result.OK(vipPackageService.getQueryUploadGoods());
    }

    /**
     * 批量发布道具
     *
     * @param ids
     * @return
     */
    @AutoLog(value = "VIP套餐-套餐管理-批量发布道具")
    @ApiOperation(value = "VIP套餐-套餐管理-批量发布道具", notes = "VIP套餐-套餐管理-批量发布道具")
    @PostMapping(value = "/getStartPublishGoods")
    public Result<?> getStartPublishGoods(@RequestParam(name = "ids") String ids) {
        vipPackageService.getStartPublishGoods(ids);
        return Result.ok();
    }

    /**
     * 查询发布道具
     *
     * @return
     */
    @AutoLog(value = "VIP套餐-套餐管理-查询发布道具")
    @ApiOperation(value = "VIP套餐-套餐管理-查询发布道具", notes = "VIP套餐-套餐管理-查询发布道具")
    @GetMapping(value = "/getQueryPublishGoods")
    public Result<?> getQueryPublishGoods() {
        return Result.OK(vipPackageService.getQueryPublishGoods());
    }


}
