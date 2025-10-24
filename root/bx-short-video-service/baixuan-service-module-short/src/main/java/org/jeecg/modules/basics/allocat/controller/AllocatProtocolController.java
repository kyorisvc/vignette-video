package org.jeecg.modules.basics.allocat.controller;

import java.util.Arrays;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.constant.CommonConstant;
import org.jeecg.common.aspect.annotation.AutoLog;
import org.jeecg.modules.basics.allocat.entity.AllocatProtocol;
import org.jeecg.modules.basics.allocat.service.IAllocatProtocolService;
import java.util.Date;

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
 * @Description: 协议管理
 * @Author: jeecg-boot
 * @Date:   2024-04-27
 * @Version: V1.0
 */
@Slf4j
@Api(tags="协议管理")
@RestController
@RequestMapping("/allocat/allocatProtocol")
public class AllocatProtocolController extends JeecgController<AllocatProtocol, IAllocatProtocolService> {
	@Autowired
	private IAllocatProtocolService allocatProtocolService;
	
	/**
	 * 分页列表查询
	 *
	 * @param allocatProtocol
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	@AutoLog(value = "协议管理-分页列表查询")
	@ApiOperation(value="协议管理-分页列表查询", notes="协议管理-分页列表查询")
	@GetMapping(value = "/list")
	public Result<?> queryPageList(AllocatProtocol allocatProtocol,
								   @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
								   @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
								   HttpServletRequest req) {
		Page<AllocatProtocol> page = new Page<AllocatProtocol>(pageNo, pageSize);
		IPage<AllocatProtocol> pageList = page.setRecords(allocatProtocolService.listAllocatProtocol(allocatProtocol));
		return Result.OK(pageList);
	}
	
	/**
	 * 添加
	 *
	 * @param allocatProtocol
	 * @return
	 */
	@AutoLog(value = "协议管理-添加")
	@ApiOperation(value="协议管理-添加", notes="协议管理-添加")
	@PostMapping(value = "/add")
	public Result<?> add(@RequestBody AllocatProtocol allocatProtocol) {
		allocatProtocol.setCreateTime(new Date());
		allocatProtocol.setCreateBy(ObtainUserUtils.getUserName());
		allocatProtocol.setDelFlag(CommonConstant.DEL_FLAG_0);
		allocatProtocolService.save(allocatProtocol);
		return Result.OK("添加成功！");
	}
	
	/**
	 * 编辑
	 *
	 * @param allocatProtocol
	 * @return
	 */
	@AutoLog(value = "协议管理-编辑")
	@ApiOperation(value="协议管理-编辑", notes="协议管理-编辑")
	@RequestMapping(value = "/edit", method = {RequestMethod.PUT,RequestMethod.POST})
	public Result<?> edit(@RequestBody AllocatProtocol allocatProtocol) {
		allocatProtocol.setUpdateTime(new Date());
		allocatProtocol.setCreateBy(ObtainUserUtils.getUserName());
		allocatProtocolService.updateById(allocatProtocol);
		return Result.OK("编辑成功!");
	}
	
	/**
	 * 通过id删除
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "协议管理-通过id删除")
	@ApiOperation(value="协议管理-通过id删除", notes="协议管理-通过id删除")
	@DeleteMapping(value = "/delete")
	public Result<?> delete(@RequestParam(name="id",required=true) String id) {
		allocatProtocolService.deleteAllocatProtocolById(id);
		return Result.OK("删除成功!");
	}
	
	/**
	 * 批量删除
	 *
	 * @param ids
	 * @return
	 */
	@AutoLog(value = "协议管理-批量删除")
	@ApiOperation(value="协议管理-批量删除", notes="协议管理-批量删除")
	@DeleteMapping(value = "/deleteBatch")
	public Result<?> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		this.allocatProtocolService.deleteAllocatProtocolByIds(Arrays.asList(ids.split(",")));
		return Result.OK("批量删除成功！");
	}
	
	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "协议管理-通过id查询")
	@ApiOperation(value="协议管理-通过id查询", notes="协议管理-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<?> queryById(@RequestParam(name="id",required=true) String id) {
		AllocatProtocol allocatProtocol = allocatProtocolService.getById(id);
		return Result.OK(allocatProtocol);
	}

  /**
   * 导出excel
   *
   * @param request
   * @param allocatProtocol
   */
  @RequestMapping(value = "/exportXls")
  public ModelAndView exportXls(HttpServletRequest request, AllocatProtocol allocatProtocol) {
      return super.exportXls(request, allocatProtocol, AllocatProtocol.class, "协议管理");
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
      return super.importExcel(request, response, AllocatProtocol.class);
  }

}
