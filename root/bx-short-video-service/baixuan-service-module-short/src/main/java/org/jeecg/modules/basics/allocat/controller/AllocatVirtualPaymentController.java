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
import org.jeecg.modules.basics.allocat.entity.AllocatVirtualPayment;
import org.jeecg.modules.basics.allocat.service.IAllocatVirtualPaymentService;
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
 * @Description: 虚拟支付配置
 * @Author: jeecg-boot
 * @Date:   2024-04-26
 * @Version: V1.0
 */
@Slf4j
@Api(tags="配置中心-虚拟支付配置")
@RestController
@RequestMapping("/allocat/allocatVirtualPayment")
public class AllocatVirtualPaymentController extends JeecgController<AllocatVirtualPayment, IAllocatVirtualPaymentService> {
	@Autowired
	private IAllocatVirtualPaymentService allocatVirtualPaymentService;
	
	/**
	 * 分页列表查询
	 *
	 * @param allocatVirtualPayment
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	@AutoLog(value = "配置中心-虚拟支付配置-分页列表查询")
	@ApiOperation(value="配置中心-虚拟支付配置-分页列表查询", notes="配置中心-虚拟支付配置-分页列表查询")
	@GetMapping(value = "/list")
	@PermissionData(pageComponent =  "service/test/index")
	public Result<?> queryPageList(AllocatVirtualPayment allocatVirtualPayment,
								   @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
								   @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
								   HttpServletRequest req) {
		QueryWrapper<AllocatVirtualPayment> queryWrapper = QueryGenerator.initQueryWrapper(allocatVirtualPayment, req.getParameterMap());
		String sysOrgCode = allocatVirtualPayment.getSysOrgCode();
		if (StrUtil.isBlank(sysOrgCode)) {
			sysOrgCode = ObtainUserUtils.getUser().getOrgCode();
			queryWrapper.likeRight("sys_org_code", sysOrgCode);
		}
		Page<AllocatVirtualPayment> page = new Page<AllocatVirtualPayment>(pageNo, pageSize);
		IPage<AllocatVirtualPayment> pageList = allocatVirtualPaymentService.page(page, queryWrapper);
		return Result.OK(pageList);
	}
	
	/**
	 * 添加
	 *
	 * @param allocatVirtualPayment
	 * @return
	 */
	@AutoLog(value = "配置中心-虚拟支付配置-添加")
	@ApiOperation(value="配置中心-虚拟支付配置-添加", notes="配置中心-虚拟支付配置-添加")
	@PostMapping(value = "/add")
	public Result<?> add(@RequestBody AllocatVirtualPayment allocatVirtualPayment) {
		allocatVirtualPayment.setDelFlag(CommonConstant.DEL_FLAG_0);
		allocatVirtualPayment.setCreateTime(new Date());
		allocatVirtualPayment.setCreateBy(ObtainUserUtils.getUserName());
		allocatVirtualPaymentService.saveOne(allocatVirtualPayment);
		return Result.OK("添加成功！");
	}
	
	/**
	 * 编辑
	 *
	 * @param allocatVirtualPayment
	 * @return
	 */
	@AutoLog(value = "配置中心-虚拟支付配置-编辑")
	@ApiOperation(value="配置中心-虚拟支付配置-编辑", notes="配置中心-虚拟支付配置-编辑")
	@RequestMapping(value = "/edit", method = {RequestMethod.PUT,RequestMethod.POST})
	public Result<?> edit(@RequestBody AllocatVirtualPayment allocatVirtualPayment) {
		allocatVirtualPayment.setUpdateTime(new Date());
		allocatVirtualPayment.setCreateBy(ObtainUserUtils.getUserName());
		allocatVirtualPaymentService.updateById(allocatVirtualPayment);
		return Result.OK("编辑成功!");
	}

	 @ApiOperation(value = "配置中心-系统配置-微信小程序配置-根据部门ID查询配置", notes = "配置中心-系统配置-微信小程序配置-根据部门ID查询配置")
	 @GetMapping(value = "/info/{departId}")
	 public Result<?> queryInfoByDepartId(@PathVariable("departId") String departId) {
		 return Result.OK(allocatVirtualPaymentService.infoByDepartId(departId));
	 }
	
	/**
	 * 通过id删除
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "配置中心-虚拟支付配置-通过id删除")
	@ApiOperation(value="配置中心-虚拟支付配置-通过id删除", notes="配置中心-虚拟支付配置-通过id删除")
	@DeleteMapping(value = "/delete")
	public Result<?> delete(@RequestParam(name="id",required=true) String id) {
		allocatVirtualPaymentService.removeById(id);
		return Result.OK("删除成功!");
	}
	
	/**
	 * 批量删除
	 *
	 * @param ids
	 * @return
	 */
	@AutoLog(value = "配置中心-虚拟支付配置-批量删除")
	@ApiOperation(value="配置中心-虚拟支付配置-批量删除", notes="配置中心-虚拟支付配置-批量删除")
	@DeleteMapping(value = "/deleteBatch")
	public Result<?> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		this.allocatVirtualPaymentService.removeByIds(Arrays.asList(ids.split(",")));
		return Result.OK("批量删除成功！");
	}
	
	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "配置中心-虚拟支付配置-通过id查询")
	@ApiOperation(value="配置中心-虚拟支付配置-通过id查询", notes="配置中心-虚拟支付配置-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<?> queryById(@RequestParam(name="id",required=true) String id) {
		AllocatVirtualPayment allocatVirtualPayment = allocatVirtualPaymentService.getById(id);
		return Result.OK(allocatVirtualPayment);
	}

  /**
   * 导出excel
   *
   * @param request
   * @param allocatVirtualPayment
   */
  @RequestMapping(value = "/exportXls")
  public ModelAndView exportXls(HttpServletRequest request, AllocatVirtualPayment allocatVirtualPayment) {
      return super.exportXls(request, allocatVirtualPayment, AllocatVirtualPayment.class, "配置中心-虚拟支付配置");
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
      return super.importExcel(request, response, AllocatVirtualPayment.class);
  }

}
