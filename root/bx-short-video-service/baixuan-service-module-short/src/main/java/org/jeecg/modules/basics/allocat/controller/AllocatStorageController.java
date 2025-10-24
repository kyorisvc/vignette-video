package org.jeecg.modules.basics.allocat.controller;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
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
import org.jeecg.modules.basics.allocat.entity.AllocatStorage;
import org.jeecg.modules.basics.allocat.service.IAllocatStorageService;
import org.jeecg.modules.basics.allocat.util.ObtainUserUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Arrays;
import java.util.Date;

/**
 * @Description: 云存储配置
 * @Author: jeecg-boot
 * @Date: 2024-04-26
 * @Version: V1.0
 */
@Slf4j
@Api(tags = "配置中心-云存储配置")
@RestController
@RequestMapping("/allocat/allocatStorage")
public class AllocatStorageController extends JeecgController<AllocatStorage, IAllocatStorageService> {
    @Autowired
    private IAllocatStorageService allocatStorageService;

    /**
     * 分页列表查询
     *
     * @param allocatStorage
     * @param pageNo
     * @param pageSize
     * @param req
     * @return
     */
//    @AutoLog(value = "配置中心-云存储配置-分页列表查询")
    @ApiOperation(value = "配置中心-云存储配置-分页列表查询", notes = "配置中心-云存储配置-分页列表查询")
    @GetMapping(value = "/list")
    @PermissionData(pageComponent = "service/configs/center/system/index")
    public Result<?> queryPageList(AllocatStorage allocatStorage,
                                   @RequestParam(name = "pageNo", defaultValue = "1") Integer pageNo,
                                   @RequestParam(name = "pageSize", defaultValue = "10") Integer pageSize,
                                   HttpServletRequest req) {
        QueryWrapper<AllocatStorage> queryWrapper = QueryGenerator.initQueryWrapper(allocatStorage, req.getParameterMap());
        String sysOrgCode = allocatStorage.getSysOrgCode();
        if (StrUtil.isBlank(sysOrgCode)) {
            sysOrgCode = ObtainUserUtils.getUser().getOrgCode();
            queryWrapper.likeRight("sys_org_code", sysOrgCode);
        }
        Page<AllocatStorage> page = new Page<>(pageNo, pageSize);
        IPage<AllocatStorage> pageList = allocatStorageService.page(page, queryWrapper);
        return Result.OK(pageList);
    }

    @ApiOperation(value = "配置中心-云存储配置-根据部门ID查询配置", notes = "配置中心-云存储配置-根据部门ID查询配置")
    @GetMapping(value = "/info/{departId}")
    public Result<?> queryInfoByDepartId(@PathVariable("departId") String departId) {
        return Result.OK(allocatStorageService.infoByDepartId(departId));
    }

    /**
     * 添加
     *
     * @param allocatStorage
     * @return
     */
    @AutoLog(value = "配置中心-云存储配置-添加")
    @ApiOperation(value = "配置中心-云存储配置-添加", notes = "配置中心-云存储配置-添加")
    @PostMapping(value = "/add")
    public Result<?> add(@RequestBody AllocatStorage allocatStorage) {
        allocatStorage.setDelFlag(CommonConstant.DEL_FLAG_0);
        allocatStorage.setCreateTime(new Date());
        allocatStorage.setCreateBy(ObtainUserUtils.getUserName());
        allocatStorageService.saveOne(allocatStorage);
        return Result.OK("添加成功！");
    }

    /**
     * 编辑
     *
     * @param allocatStorage
     * @return
     */
    @AutoLog(value = "配置中心-云存储配置-编辑")
    @ApiOperation(value = "配置中心-云存储配置-编辑", notes = "配置中心-云存储配置-编辑")
    @RequestMapping(value = "/edit", method = {RequestMethod.PUT, RequestMethod.POST})
    public Result<?> edit(@RequestBody AllocatStorage allocatStorage) {
        allocatStorageService.edit(allocatStorage);
        return Result.OK("编辑成功!");
    }

    /**
     * 通过id删除
     *
     * @param id
     * @return
     */
    @AutoLog(value = "配置中心-云存储配置-通过id删除")
    @ApiOperation(value = "配置中心-云存储配置-通过id删除", notes = "配置中心-云存储配置-通过id删除")
    @DeleteMapping(value = "/delete")
    public Result<?> delete(@RequestParam(name = "id") String id) {
        allocatStorageService.logicRemove(id);
        return Result.OK("删除成功!");
    }

    /**
     * 批量删除
     *
     * @param ids
     * @return
     */
    @AutoLog(value = "配置中心-云存储配置-批量删除")
    @ApiOperation(value = "配置中心-云存储配置-批量删除", notes = "配置中心-云存储配置-批量删除")
    @DeleteMapping(value = "/deleteBatch")
    public Result<?> deleteBatch(@RequestParam(name = "ids", required = true) String ids) {
        this.allocatStorageService.removeByIds(Arrays.asList(ids.split(",")));
        return Result.OK("批量删除成功！");
    }

    /**
     * 通过id查询
     *
     * @param id
     * @return
     */
    @AutoLog(value = "配置中心-云存储配置-通过id查询")
    @ApiOperation(value = "配置中心-云存储配置-通过id查询", notes = "配置中心-云存储配置-通过id查询")
    @GetMapping(value = "/queryById")
    public Result<?> queryById(@RequestParam(name = "id", required = true) String id) {
        AllocatStorage allocatStorage = allocatStorageService.getById(id);
        return Result.OK(allocatStorage);
    }

    /**
     * 导出excel
     *
     * @param request
     * @param allocatStorage
     */
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, AllocatStorage allocatStorage) {
        return super.exportXls(request, allocatStorage, AllocatStorage.class, "配置中心-云存储配置");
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
        return super.importExcel(request, response, AllocatStorage.class);
    }

}
