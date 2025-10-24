package org.jeecg.modules.wxApi.allocat.controller;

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
import org.jeecg.common.system.query.QueryGenerator;
import org.jeecg.modules.wxApi.allocat.entity.AllocatOfficialAccount;
import org.jeecg.modules.wxApi.allocat.service.IAllocatOfficialAccountService;
import org.jeecg.modules.basics.allocat.util.ObtainUserUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Arrays;

 /**
 * @Description: 微信公众号配置
 * @Author: jeecg-boot
 * @Date:   2024-07-24
 * @Version: V1.0
 */
@Slf4j
@Api(tags="配置中心-微信公众号配置")
@RestController
@RequestMapping("/allocat/allocatOfficialAccount")
public class AllocatOfficialAccountController extends JeecgController<AllocatOfficialAccount, IAllocatOfficialAccountService> {
	@Autowired
	private IAllocatOfficialAccountService allocatOfficialAccountService;
	
	/**
	 * 分页列表查询
	 *
	 * @param allocatOfficialAccount
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	@AutoLog(value = "配置中心-微信公众号配置-分页列表查询")
	@ApiOperation(value="配置中心-微信公众号配置-分页列表查询", notes="配置中心-微信公众号配置-分页列表查询")
	@GetMapping(value = "/list")
	public Result<?> queryPageList(AllocatOfficialAccount allocatOfficialAccount,
								   @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
								   @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
								   HttpServletRequest req) {
		QueryWrapper<AllocatOfficialAccount> queryWrapper = QueryGenerator.initQueryWrapper(allocatOfficialAccount, req.getParameterMap());
		String sysOrgCode = allocatOfficialAccount.getSysOrgCode();
		if (StrUtil.isBlank(sysOrgCode)) {
			sysOrgCode = ObtainUserUtils.getUser().getOrgCode();
			queryWrapper.likeRight("sys_org_code", sysOrgCode);
		}
		Page<AllocatOfficialAccount> page = new Page<AllocatOfficialAccount>(pageNo, pageSize);
		IPage<AllocatOfficialAccount> pageList = allocatOfficialAccountService.page(page, queryWrapper);
		return Result.OK(pageList);
	}
	
	/**
	 * 添加
	 *
	 * @param allocatOfficialAccount
	 * @return
	 */
	@AutoLog(value = "配置中心-微信公众号配置-添加")
	@ApiOperation(value="配置中心-微信公众号配置-添加", notes="配置中心-微信公众号配置-添加")
	@PostMapping(value = "/add")
	public Result<?> add(@RequestBody AllocatOfficialAccount allocatOfficialAccount) {
		allocatOfficialAccountService.save(allocatOfficialAccount);
		return Result.OK("添加成功！");
	}
	
	/**
	 * 编辑
	 *
	 * @param allocatOfficialAccount
	 * @return
	 */
	@AutoLog(value = "配置中心-微信公众号配置-编辑")
	@ApiOperation(value="配置中心-微信公众号配置-编辑", notes="配置中心-微信公众号配置-编辑")
	@RequestMapping(value = "/edit", method = {RequestMethod.PUT,RequestMethod.POST})
	public Result<?> edit(@RequestBody AllocatOfficialAccount allocatOfficialAccount) {
		allocatOfficialAccountService.updateById(allocatOfficialAccount);
		return Result.OK("编辑成功!");
	}

	 @ApiOperation(value = "配置中心-系统配置-微信公众号配置-根据部门ID查询配置", notes = "配置中心-系统配置-微信公众号配置-根据部门ID查询配置")
	 @GetMapping(value = "/info/{departId}")
	 public Result<?> queryInfoByDepartId(@PathVariable("departId") String departId) {
		 return Result.OK(allocatOfficialAccountService.infoByDepartId(departId));
	 }
	
	/**
	 * 通过id删除
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "配置中心-微信公众号配置-通过id删除")
	@ApiOperation(value="配置中心-微信公众号配置-通过id删除", notes="配置中心-微信公众号配置-通过id删除")
	@DeleteMapping(value = "/delete")
	public Result<?> delete(@RequestParam(name="id",required=true) String id) {
		allocatOfficialAccountService.removeById(id);
		return Result.OK("删除成功!");
	}
	
	/**
	 * 批量删除
	 *
	 * @param ids
	 * @return
	 */
	@AutoLog(value = "配置中心-微信公众号配置-批量删除")
	@ApiOperation(value="配置中心-微信公众号配置-批量删除", notes="配置中心-微信公众号配置-批量删除")
	@DeleteMapping(value = "/deleteBatch")
	public Result<?> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		this.allocatOfficialAccountService.removeByIds(Arrays.asList(ids.split(",")));
		return Result.OK("批量删除成功！");
	}
	
	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "配置中心-微信公众号配置-通过id查询")
	@ApiOperation(value="配置中心-微信公众号配置-通过id查询", notes="配置中心-微信公众号配置-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<?> queryById(@RequestParam(name="id",required=true) String id) {
		AllocatOfficialAccount allocatOfficialAccount = allocatOfficialAccountService.getById(id);
		return Result.OK(allocatOfficialAccount);
	}

  /**
   * 导出excel
   *
   * @param request
   * @param allocatOfficialAccount
   */
  @RequestMapping(value = "/exportXls")
  public ModelAndView exportXls(HttpServletRequest request, AllocatOfficialAccount allocatOfficialAccount) {
      return super.exportXls(request, allocatOfficialAccount, AllocatOfficialAccount.class, "微信公众号配置");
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
      return super.importExcel(request, response, AllocatOfficialAccount.class);
  }

}
