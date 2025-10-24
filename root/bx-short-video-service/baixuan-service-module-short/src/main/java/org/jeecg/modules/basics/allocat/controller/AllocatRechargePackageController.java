package org.jeecg.modules.basics.allocat.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.aspect.annotation.AutoLog;
import org.jeecg.common.aspect.annotation.PermissionData;
import org.jeecg.common.constant.CommonConstant;
import org.jeecg.common.system.base.controller.JeecgController;
import org.jeecg.common.system.query.QueryGenerator;
import org.jeecg.modules.basics.allocat.entity.AllocatRechargePackage;
import org.jeecg.modules.basics.allocat.service.IAllocatRechargePackageService;
import org.jeecg.modules.basics.allocat.util.ObtainUserUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

/**
 * @Description: 充值套餐
 * @Author: jeecg-boot
 * @Date: 2024-04-27
 * @Version: V1.0
 */
@Slf4j
@Api(tags = "充值套餐")
@RestController
@RequestMapping("/allocat/allocatRechargePackage")
public class AllocatRechargePackageController extends JeecgController<AllocatRechargePackage, IAllocatRechargePackageService> {
    @Autowired
    private IAllocatRechargePackageService allocatRechargePackageService;

    /**
     * 分页列表查询
     *
     * @param allocatRechargePackage
     * @param pageNo
     * @param pageSize
     * @param req
     * @return
     */
    @ApiOperation(value = "充值套餐-分页列表查询", notes = "充值套餐-分页列表查询")
    @GetMapping(value = "/list")
    @PermissionData(pageComponent = "service/configs/recharge/index")
    public Result<?> queryPageList(AllocatRechargePackage allocatRechargePackage,
                                   @RequestParam(name = "pageNo", defaultValue = "1") Integer pageNo,
                                   @RequestParam(name = "pageSize", defaultValue = "10") Integer pageSize,
                                   HttpServletRequest req) {
//		Page<AllocatRechargePackage> page = new Page<AllocatRechargePackage>(pageNo, pageSize);
//		IPage<AllocatRechargePackage> pageList = page.setRecords(allocatRechargePackageService.listAllocatRechargePackage(allocatRechargePackage));
        QueryWrapper<AllocatRechargePackage> queryWrapper = QueryGenerator.initQueryWrapper(allocatRechargePackage, req.getParameterMap());
        queryWrapper.likeRight("sys_org_code", ObtainUserUtils.getUser().getOrgCode());
        Page<AllocatRechargePackage> pageList = allocatRechargePackageService.page(Page.of(pageNo, pageSize), queryWrapper);
        return Result.OK(pageList);
    }

    /**
     * 列表查询
     */
    @ApiOperation(value = "充值套餐-列表查询", notes = "充值套餐-列表查询")
    @GetMapping(value = "/queryList")
    public Result<?> queryList(AllocatRechargePackage allocatRechargePackage) {
        List<AllocatRechargePackage> list = allocatRechargePackageService.listAllocatRechargePackage(allocatRechargePackage);
        return Result.OK(list);
    }

    /**
     * 添加
     *
     * @param allocatRechargePackage
     * @return
     */
    @AutoLog(value = "充值套餐-添加")
    @ApiOperation(value = "充值套餐-添加", notes = "充值套餐-添加")
    @PostMapping(value = "/add")
    public Result<?> add(@RequestBody AllocatRechargePackage allocatRechargePackage) {
        allocatRechargePackage.setDelFlag(CommonConstant.DEL_FLAG_0);
        allocatRechargePackage.setCreateTime(new Date());
        allocatRechargePackage.setCreateBy(ObtainUserUtils.getUserName());

        // 实际到账金额
        BigDecimal actualReceipt = allocatRechargePackageService
                .rechargeScaling(allocatRechargePackage.getPackageMoney(), allocatRechargePackage.getGiftCoins());
        allocatRechargePackage.setActualReceipt(actualReceipt);
        allocatRechargePackageService.save(allocatRechargePackage);
        return Result.OK("添加成功！");
    }


    /**
     * 编辑
     *
     * @param allocatRechargePackage
     * @return
     */
    @AutoLog(value = "充值套餐-编辑")
    @ApiOperation(value = "充值套餐-编辑", notes = "充值套餐-编辑")
    @RequestMapping(value = "/edit", method = {RequestMethod.PUT, RequestMethod.POST})
    public Result<?> edit(@RequestBody AllocatRechargePackage allocatRechargePackage) {
        allocatRechargePackage.setUpdateTime(new Date());
        allocatRechargePackage.setCreateBy(ObtainUserUtils.getUserName());
        // 计算实际到账金额
        // 实际到账金额
        BigDecimal actualReceipt = allocatRechargePackageService
                .rechargeScaling(allocatRechargePackage.getPackageMoney(), allocatRechargePackage.getGiftCoins());
        allocatRechargePackage.setActualReceipt(actualReceipt);
        allocatRechargePackageService.updateById(allocatRechargePackage);
        return Result.OK("编辑成功!");
    }

    /**
     * 通过id删除
     *
     * @param id
     * @return
     */
    @AutoLog(value = "充值套餐-通过id删除")
    @ApiOperation(value = "充值套餐-通过id删除", notes = "充值套餐-通过id删除")
    @DeleteMapping(value = "/delete")
    public Result<?> delete(@RequestParam(name = "id") String id) {
        allocatRechargePackageService.deleteAllocatRechargePackageById(id);
        return Result.OK("删除成功!");
    }

    /**
     * 批量删除
     *
     * @param ids
     * @return
     */
    @AutoLog(value = "充值套餐-批量删除")
    @ApiOperation(value = "充值套餐-批量删除", notes = "充值套餐-批量删除")
    @DeleteMapping(value = "/deleteBatch")
    public Result<?> deleteBatch(@RequestParam(name = "ids", required = true) String ids) {
        this.allocatRechargePackageService.deleteAllocatRechargePackageByIds(Arrays.asList(ids.split(",")));
        return Result.OK("批量删除成功！");
    }

    /**
     * 通过id查询
     *
     * @param id
     * @return
     */
    @AutoLog(value = "充值套餐-通过id查询")
    @ApiOperation(value = "充值套餐-通过id查询", notes = "充值套餐-通过id查询")
    @GetMapping(value = "/queryById")
    public Result<?> queryById(@RequestParam(name = "id", required = true) String id) {
        AllocatRechargePackage allocatRechargePackage = allocatRechargePackageService.getById(id);
        return Result.OK(allocatRechargePackage);
    }

    /**
     * 导出excel
     *
     * @param request
     * @param allocatRechargePackage
     */
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, AllocatRechargePackage allocatRechargePackage) {
        return super.exportXls(request, allocatRechargePackage, AllocatRechargePackage.class, "充值套餐");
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
        return super.importExcel(request, response, AllocatRechargePackage.class);
    }

    /*======================================================================================================================*/


    /**
     * 充值
     */
    @AutoLog(value = "充值套餐-充值")
    @ApiOperation(value = "充值套餐-充值", notes = "充值套餐-充值")
    @PostMapping(value = "/rechargeAdd")
    public Result<?> rechargeAdd(@RequestBody AllocatRechargePackage allocatRechargePackage) {
//        String s = allocatRechargePackageService.rechargeAdd(allocatRechargePackage);
        return Result.OK();
    }


}
