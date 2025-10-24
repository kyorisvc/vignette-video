package org.jeecg.modules.basics.allocat.controller;

import java.util.Arrays;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import cn.hutool.core.util.StrUtil;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.system.query.QueryGenerator;
import org.jeecg.common.aspect.annotation.AutoLog;
import org.jeecg.modules.basics.allocat.entity.AllocatSigninWelfare;
import org.jeecg.modules.basics.allocat.service.IAllocatSigninWelfareService;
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
 * @Description: 签到福利配置
 * @Author: jeecg-boot
 * @Date:   2024-08-16
 * @Version: V1.0
 */
@Slf4j
@Api(tags="配置中心-签到福利配置")
@RestController
@RequestMapping("/allocat/allocatSigninWelfare")
public class AllocatSigninWelfareController extends JeecgController<AllocatSigninWelfare, IAllocatSigninWelfareService> {
	@Autowired
	private IAllocatSigninWelfareService allocatSigninWelfareService;
	
	/**
	 * 分页列表查询
	 *
	 * @param allocatSigninWelfare
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	@AutoLog(value = "配置中心-签到福利配置-分页列表查询")
	@ApiOperation(value="配置中心-签到福利配置-分页列表查询", notes="配置中心-签到福利配置-分页列表查询")
	@GetMapping(value = "/list")
	public Result<?> queryPageList(AllocatSigninWelfare allocatSigninWelfare,
								   @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
								   @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
								   HttpServletRequest req) {
		QueryWrapper<AllocatSigninWelfare> queryWrapper = QueryGenerator.initQueryWrapper(allocatSigninWelfare, req.getParameterMap());
		String sysOrgCode = allocatSigninWelfare.getSysOrgCode();
		if (StrUtil.isBlank(sysOrgCode)) {
			sysOrgCode = ObtainUserUtils.getUser().getOrgCode();
			queryWrapper.likeRight("sys_org_code", sysOrgCode);
		}
		Page<AllocatSigninWelfare> page = new Page<AllocatSigninWelfare>(pageNo, pageSize);
		IPage<AllocatSigninWelfare> pageList = allocatSigninWelfareService.page(page, queryWrapper);
		return Result.OK(pageList);
	}
	
	/**
	 * 添加
	 *
	 * @param allocatSigninWelfare
	 * @return
	 */
	@AutoLog(value = "配置中心-签到福利配置-添加")
	@ApiOperation(value="配置中心-签到福利配置-添加", notes="配置中心-签到福利配置-添加")
	@PostMapping(value = "/add")
	public Result<?> add(@RequestBody AllocatSigninWelfare allocatSigninWelfare) {
		allocatSigninWelfareService.save(allocatSigninWelfare);
		return Result.OK("添加成功！");
	}
	
	/**
	 * 编辑
	 *
	 * @param allocatSigninWelfare
	 * @return
	 */
	@AutoLog(value = "配置中心-签到福利配置-编辑")
	@ApiOperation(value="配置中心-签到福利配置-编辑", notes="配置中心-签到福利配置-编辑")
	@RequestMapping(value = "/edit", method = {RequestMethod.PUT,RequestMethod.POST})
	public Result<?> edit(@RequestBody AllocatSigninWelfare allocatSigninWelfare) {
		allocatSigninWelfareService.updateById(allocatSigninWelfare);
		return Result.OK("编辑成功!");
	}

	 @ApiOperation(value = "配置中心-系统配置-签到福利配置-根据部门ID查询配置", notes = "配置中心-系统配置-签到福利配置-根据部门ID查询配置")
	 @GetMapping(value = "/info/{departId}")
	 public Result<?> queryInfoByDepartId(@PathVariable("departId") String departId) {
		 return Result.OK(allocatSigninWelfareService.infoByDepartId(departId));
	 }
	
	/**
	 * 通过id删除
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "配置中心-签到福利配置-通过id删除")
	@ApiOperation(value="配置中心-签到福利配置-通过id删除", notes="配置中心-签到福利配置-通过id删除")
	@DeleteMapping(value = "/delete")
	public Result<?> delete(@RequestParam(name="id",required=true) String id) {
		allocatSigninWelfareService.removeById(id);
		return Result.OK("删除成功!");
	}
	
	/**
	 * 批量删除
	 *
	 * @param ids
	 * @return
	 */
	@AutoLog(value = "配置中心-签到福利配置-批量删除")
	@ApiOperation(value="配置中心-签到福利配置-批量删除", notes="配置中心-签到福利配置-批量删除")
	@DeleteMapping(value = "/deleteBatch")
	public Result<?> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		this.allocatSigninWelfareService.removeByIds(Arrays.asList(ids.split(",")));
		return Result.OK("批量删除成功！");
	}
	
	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "配置中心-签到福利配置-通过id查询")
	@ApiOperation(value="配置中心-签到福利配置-通过id查询", notes="配置中心-签到福利配置-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<?> queryById(@RequestParam(name="id",required=true) String id) {
		AllocatSigninWelfare allocatSigninWelfare = allocatSigninWelfareService.getById(id);
		return Result.OK(allocatSigninWelfare);
	}

  /**
   * 导出excel
   *
   * @param request
   * @param allocatSigninWelfare
   */
  @RequestMapping(value = "/exportXls")
  public ModelAndView exportXls(HttpServletRequest request, AllocatSigninWelfare allocatSigninWelfare) {
      return super.exportXls(request, allocatSigninWelfare, AllocatSigninWelfare.class, "签到福利配置");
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
      return super.importExcel(request, response, AllocatSigninWelfare.class);
  }

}
