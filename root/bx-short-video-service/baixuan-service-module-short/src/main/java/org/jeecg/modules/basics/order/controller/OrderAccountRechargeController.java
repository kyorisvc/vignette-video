package org.jeecg.modules.basics.order.controller;

import java.util.Arrays;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.constant.CommonConstant;
import org.jeecg.common.aspect.annotation.AutoLog;
import org.jeecg.modules.basics.allocat.util.ObtainUserUtils;
import org.jeecg.modules.basics.order.entity.OrderAccountRecharge;
import org.jeecg.modules.basics.order.service.IOrderAccountRechargeService;
import java.util.Date;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.jeecg.common.system.base.controller.JeecgController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

 /**
 * @Description: 账户充值
 * @Author: jeecg-boot
 * @Date:   2024-05-09
 * @Version: V1.0
 */
@Slf4j
@Api(tags="账户充值")
@RestController
@RequestMapping("/order/orderAccountRecharge")
public class OrderAccountRechargeController extends JeecgController<OrderAccountRecharge, IOrderAccountRechargeService> {
	@Autowired
	private IOrderAccountRechargeService orderAccountRechargeService;
	
	/**
	 * 分页列表查询
	 *
	 * @param orderAccountRecharge
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	@AutoLog(value = "账户充值-分页列表查询")
	@ApiOperation(value="账户充值-分页列表查询", notes="账户充值-分页列表查询")
	@GetMapping(value = "/list")
	public Result<?> queryPageList(OrderAccountRecharge orderAccountRecharge,
								   @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
								   @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
								   HttpServletRequest req) {
//		QueryWrapper<OrderAccountRecharge> queryWrapper = QueryGenerator.initQueryWrapper(orderAccountRecharge, req.getParameterMap());
		Page<OrderAccountRecharge> page = new Page<OrderAccountRecharge>(pageNo, pageSize);
		IPage<OrderAccountRecharge> pageList = page.setRecords(orderAccountRechargeService.queryList(orderAccountRecharge));
		return Result.OK(pageList);
	}
	
	/**
	 * 添加
	 *
	 * @param orderAccountRecharge
	 * @return
	 */
	@AutoLog(value = "账户充值-添加")
	@ApiOperation(value="账户充值-添加", notes="账户充值-添加")
	@PostMapping(value = "/add")
	public Result<?> add(@RequestBody OrderAccountRecharge orderAccountRecharge) {
		orderAccountRecharge.setCreateTime(new Date());
		orderAccountRecharge.setCreateBy(ObtainUserUtils.getUserName());
		orderAccountRecharge.setDelFlag(CommonConstant.DEL_FLAG_0);
		orderAccountRechargeService.save(orderAccountRecharge);
		return Result.OK("添加成功！");
	}
	
	/**
	 * 编辑
	 *
	 * @param orderAccountRecharge
	 * @return
	 */
	@AutoLog(value = "账户充值-编辑")
	@ApiOperation(value="账户充值-编辑", notes="账户充值-编辑")
	@RequestMapping(value = "/edit", method = {RequestMethod.PUT,RequestMethod.POST})
	public Result<?> edit(@RequestBody OrderAccountRecharge orderAccountRecharge) {
		orderAccountRecharge.setUpdateTime(new Date());
		orderAccountRecharge.setUpdateBy(ObtainUserUtils.getUserName());
		orderAccountRechargeService.updateById(orderAccountRecharge);
		return Result.OK("编辑成功!");
	}
	
	/**
	 * 通过id删除
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "账户充值-通过id删除")
	@ApiOperation(value="账户充值-通过id删除", notes="账户充值-通过id删除")
	@DeleteMapping(value = "/delete")
	public Result<?> delete(@RequestParam(name="id",required=true) String id) {
		orderAccountRechargeService.removeById(id);
		return Result.OK("删除成功!");
	}
	
	/**
	 * 批量删除
	 *
	 * @param ids
	 * @return
	 */
	@AutoLog(value = "账户充值-批量删除")
	@ApiOperation(value="账户充值-批量删除", notes="账户充值-批量删除")
	@DeleteMapping(value = "/deleteBatch")
	public Result<?> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		this.orderAccountRechargeService.removeByIds(Arrays.asList(ids.split(",")));
		return Result.OK("批量删除成功！");
	}
	
	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "账户充值-通过id查询")
	@ApiOperation(value="账户充值-通过id查询", notes="账户充值-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<?> queryById(@RequestParam(name="id",required=true) String id) {
		OrderAccountRecharge orderAccountRecharge = orderAccountRechargeService.getById(id);
		return Result.OK(orderAccountRecharge);
	}

  /**
   * 导出excel
   *
   * @param request
   * @param orderAccountRecharge
   */
  @RequestMapping(value = "/exportXls")
  public ModelAndView exportXls(HttpServletRequest request, OrderAccountRecharge orderAccountRecharge) {
      return super.exportXls(request, orderAccountRecharge, OrderAccountRecharge.class, "账户充值");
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
      return super.importExcel(request, response, OrderAccountRecharge.class);
  }

}
