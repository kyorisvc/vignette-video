package org.jeecg.modules.basics.allocat.controller;

import java.util.Arrays;
import java.util.Date;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import cn.hutool.core.util.StrUtil;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.aspect.annotation.PermissionData;
import org.jeecg.common.constant.CommonConstant;
import org.jeecg.common.system.query.QueryGenerator;
import org.jeecg.common.aspect.annotation.AutoLog;
import org.jeecg.modules.basics.allocat.entity.AllocatSystem;
import org.jeecg.modules.basics.allocat.service.IAllocatSystemService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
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
 * @Description: 基础配置
 * @Author: jeecg-boot
 * @Date: 2024-04-26
 * @Version: V1.0
 */
@Slf4j
@Api(tags = "配置中心-基础配置")
@RestController
@RequestMapping("/allocat/allocatSystem")
public class AllocatSystemController extends JeecgController<AllocatSystem, IAllocatSystemService> {
    @Autowired
    private IAllocatSystemService allocatSystemService;

    /**
     * 分页列表查询
     *
     * @param allocatSystem
     * @param pageNo
     * @param pageSize
     * @param req
     * @return
     */
    @AutoLog(value = "配置中心-基础配置-分页列表查询")
    @ApiOperation(value = "配置中心-基础配置-分页列表查询", notes = "配置中心-基础配置-分页列表查询")
    @GetMapping(value = "/list")
    @PermissionData(pageComponent = "service/test/index")
    public Result<?> queryPageList(AllocatSystem allocatSystem,
                                   @RequestParam(name = "pageNo", defaultValue = "1") Integer pageNo,
                                   @RequestParam(name = "pageSize", defaultValue = "10") Integer pageSize,
                                   HttpServletRequest req) {
        QueryWrapper<AllocatSystem> queryWrapper = QueryGenerator.initQueryWrapper(allocatSystem, req.getParameterMap());
        String sysOrgCode = allocatSystem.getSysOrgCode();
        if (StrUtil.isBlank(sysOrgCode)) {
            sysOrgCode = ObtainUserUtils.getUser().getOrgCode();
            queryWrapper.likeRight("sys_org_code", sysOrgCode);
        }
        Page<AllocatSystem> page = new Page<AllocatSystem>(pageNo, pageSize);
        IPage<AllocatSystem> pageList = allocatSystemService.page(page, queryWrapper);
        return Result.OK(pageList);
    }

    /**
     * 添加
     *
     * @param allocatSystem
     * @return
     */
    @AutoLog(value = "配置中心-基础配置-添加")
    @ApiOperation(value = "配置中心-基础配置-添加", notes = "配置中心-基础配置-添加")
    @PostMapping(value = "/add")
    public Result<?> add(@RequestBody AllocatSystem allocatSystem) {
        allocatSystem.setDelFlag(CommonConstant.DEL_FLAG_0);
        allocatSystem.setCreateTime(new Date());
        allocatSystem.setCreateBy(ObtainUserUtils.getUserName());
        allocatSystemService.saveOne(allocatSystem);
        return Result.OK("添加成功！");
    }

    /**
     * 编辑
     *
     * @param allocatSystem
     * @return
     */
    @AutoLog(value = "配置中心-基础配置-编辑")
    @ApiOperation(value = "配置中心-基础配置-编辑", notes = "配置中心-基础配置-编辑")
    @RequestMapping(value = "/edit", method = {RequestMethod.PUT, RequestMethod.POST})
    public Result<?> edit(@RequestBody AllocatSystem allocatSystem) {
        allocatSystem.setUpdateTime(new Date());
        allocatSystem.setCreateBy(ObtainUserUtils.getUserName());
        allocatSystemService.updateById(allocatSystem);
        return Result.OK("编辑成功!");
    }

    @ApiOperation(value = "配置中心-基础配置-根据部门ID查询配置", notes = "配置中心-基础配置-根据部门ID查询配置")
    @GetMapping(value = "/info/{departId}")
    public Result<?> queryInfoByDepartId(@PathVariable("departId") String departId) {
        return Result.OK(allocatSystemService.infoByDepartId(departId));
    }

    @ApiOperation(value = "配置中心-基础配置-获取当前用户登录部门ID", notes = "配置中心-基础配置-获取当前用户登录部门ID")
    @GetMapping(value = "/departId")
    public Result<?> getCurrentLoginUserDepartId() {
        return Result.OK(allocatSystemService.getDepartId());
    }

    /**
     * 通过id删除
     *
     * @param id
     * @return
     */
    @AutoLog(value = "配置中心-基础配置-通过id删除")
    @ApiOperation(value = "配置中心-基础配置-通过id删除", notes = "配置中心-基础配置-通过id删除")
    @DeleteMapping(value = "/delete")
    public Result<?> delete(@RequestParam(name = "id", required = true) String id) {
        allocatSystemService.removeById(id);
        return Result.OK("删除成功!");
    }

    /**
     * 批量删除
     *
     * @param ids
     * @return
     */
    @AutoLog(value = "配置中心-基础配置-批量删除")
    @ApiOperation(value = "配置中心-基础配置-批量删除", notes = "配置中心-基础配置-批量删除")
    @DeleteMapping(value = "/deleteBatch")
    public Result<?> deleteBatch(@RequestParam(name = "ids", required = true) String ids) {
        this.allocatSystemService.removeByIds(Arrays.asList(ids.split(",")));
        return Result.OK("批量删除成功！");
    }

    /**
     * 通过id查询
     *
     * @param id
     * @return
     */
    @AutoLog(value = "配置中心-基础配置-通过id查询")
    @ApiOperation(value = "配置中心-基础配置-通过id查询", notes = "配置中心-基础配置-通过id查询")
    @GetMapping(value = "/queryById")
    public Result<?> queryById(@RequestParam(name = "id", required = true) String id) {
        AllocatSystem allocatSystem = allocatSystemService.getById(id);
        return Result.OK(allocatSystem);
    }

    /**
     * 导出excel
     *
     * @param request
     * @param allocatSystem
     */
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, AllocatSystem allocatSystem) {
        return super.exportXls(request, allocatSystem, AllocatSystem.class, "配置中心-基础配置");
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
        return super.importExcel(request, response, AllocatSystem.class);
    }

    @GetMapping("/appInfo")
    public Result<?> getCurrentUserAppInfo(){
        String departId = allocatSystemService.getDepartId();
        if(StrUtil.isBlank(departId)){
            return Result.ok();
        }
        AllocatSystem result = allocatSystemService.infoByDepartId(departId);
        return Result.ok(result);
    }

}
