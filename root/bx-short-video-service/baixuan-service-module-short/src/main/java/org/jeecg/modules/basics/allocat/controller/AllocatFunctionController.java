package org.jeecg.modules.basics.allocat.controller;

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
import org.jeecg.modules.basics.allocat.entity.AllocatFunction;
import org.jeecg.modules.basics.allocat.service.IAllocatFunctionService;
import org.jeecg.modules.basics.allocat.util.ObtainUserUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Arrays;
import java.util.Date;

 /**
 * @Description: 功能管理
 * @Author: jeecg-boot
 * @Date:   2024-04-27
 * @Version: V1.0
 */
@Slf4j
@Api(tags="功能管理")
@RestController
@RequestMapping("/allocat/allocatFunction")
public class AllocatFunctionController extends JeecgController<AllocatFunction, IAllocatFunctionService> {
	@Autowired
	private IAllocatFunctionService allocatFunctionService;
	
	/**
	 * 分页列表查询
	 *
	 * @param allocatFunction
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	@AutoLog(value = "功能管理-分页列表查询")
	@ApiOperation(value="功能管理-分页列表查询", notes="功能管理-分页列表查询")
	@GetMapping(value = "/list")
	@PermissionData(pageComponent =  "service/test/index")
	public Result<?> queryPageList(AllocatFunction allocatFunction,
								   @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
								   @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
								   HttpServletRequest req) {
		QueryWrapper<AllocatFunction> queryWrapper = QueryGenerator.initQueryWrapper(allocatFunction, req.getParameterMap());
		Page<AllocatFunction> page = new Page<AllocatFunction>(pageNo, pageSize);
		queryWrapper.likeRight("sys_org_code", ObtainUserUtils.getUser().getOrgCode());
		IPage<AllocatFunction> pageList = allocatFunctionService.page(page, queryWrapper);
		return Result.OK(pageList);
	}
	
	/**
	 * 添加
	 *
	 * @param allocatFunction
	 * @return
	 */
	@AutoLog(value = "功能管理-添加")
	@ApiOperation(value="功能管理-添加", notes="功能管理-添加")
	@PostMapping(value = "/add")
	public Result<?> add(@RequestBody AllocatFunction allocatFunction) {
		allocatFunction.setCreateTime(new Date());
		allocatFunction.setCreateBy(ObtainUserUtils.getUserName());
		allocatFunction.setDelFlag(CommonConstant.DEL_FLAG_0);
		allocatFunctionService.save(allocatFunction);
		return Result.OK("添加成功！");
	}
	
	/**
	 * 编辑
	 *
	 * @param allocatFunction
	 * @return
	 */
	@AutoLog(value = "功能管理-编辑")
	@ApiOperation(value="功能管理-编辑", notes="功能管理-编辑")
	@RequestMapping(value = "/edit", method = {RequestMethod.PUT,RequestMethod.POST})
	public Result<?> edit(@RequestBody AllocatFunction allocatFunction) {
		allocatFunction.setUpdateTime(new Date());
		allocatFunction.setUpdateBy(ObtainUserUtils.getUserName());
		allocatFunctionService.updateById(allocatFunction);
		return Result.OK("编辑成功!");
	}
	
	/**
	 * 通过id删除
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "功能管理-通过id删除")
	@ApiOperation(value="功能管理-通过id删除", notes="功能管理-通过id删除")
	@DeleteMapping(value = "/delete")
	public Result<?> delete(@RequestParam(name="id",required=true) String id) {
		allocatFunctionService.deleteAllocatFunctionById(id);
		return Result.OK("删除成功!");
	}
	
	/**
	 * 批量删除
	 *
	 * @param ids
	 * @return
	 */
	@AutoLog(value = "功能管理-批量删除")
	@ApiOperation(value="功能管理-批量删除", notes="功能管理-批量删除")
	@DeleteMapping(value = "/deleteBatch")
	public Result<?> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		this.allocatFunctionService.deleteAllocatFunctionByIds(Arrays.asList(ids.split(",")));
		return Result.OK("批量删除成功！");
	}
	
	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "功能管理-通过id查询")
	@ApiOperation(value="功能管理-通过id查询", notes="功能管理-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<?> queryById(@RequestParam(name="id",required=true) String id) {
		AllocatFunction allocatFunction = allocatFunctionService.getById(id);
		return Result.OK(allocatFunction);
	}

  /**
   * 导出excel
   *
   * @param request
   * @param allocatFunction
   */
  @RequestMapping(value = "/exportXls")
  public ModelAndView exportXls(HttpServletRequest request, AllocatFunction allocatFunction) {
      return super.exportXls(request, allocatFunction, AllocatFunction.class, "功能管理");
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
      return super.importExcel(request, response, AllocatFunction.class);
  }

}
