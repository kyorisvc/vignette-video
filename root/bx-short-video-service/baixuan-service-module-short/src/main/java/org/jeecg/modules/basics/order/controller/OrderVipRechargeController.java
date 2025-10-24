package org.jeecg.modules.basics.order.controller;

import java.util.Arrays;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.constant.CommonConstant;
import org.jeecg.common.aspect.annotation.AutoLog;
import org.jeecg.modules.basics.allocat.util.ObtainUserUtils;
import org.jeecg.modules.basics.order.entity.OrderVipRecharge;
import org.jeecg.modules.basics.order.service.IOrderVipRechargeService;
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
 * @Description: VIP充值
 * @Author: jeecg-boot
 * @Date:   2024-05-09
 * @Version: V1.0
 */
@Slf4j
@Api(tags="VIP充值")
@RestController
@RequestMapping("/order/orderVipRecharge")
public class OrderVipRechargeController extends JeecgController<OrderVipRecharge, IOrderVipRechargeService> {
	@Autowired
	private IOrderVipRechargeService orderVipRechargeService;
	
	/**
	 * 分页列表查询
	 *
	 * @param orderVipRecharge
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	@AutoLog(value = "VIP充值-分页列表查询")
	@ApiOperation(value="VIP充值-分页列表查询", notes="VIP充值-分页列表查询")
	@GetMapping(value = "/list")
	public Result<?> queryPageList(OrderVipRecharge orderVipRecharge,
								   @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
								   @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
								   HttpServletRequest req) {
//		QueryWrapper<OrderVipRecharge> queryWrapper = QueryGenerator.initQueryWrapper(orderVipRecharge, req.getParameterMap());
		Page<OrderVipRecharge> page = new Page<OrderVipRecharge>(pageNo, pageSize);
		IPage<OrderVipRecharge> pageList = page.setRecords(orderVipRechargeService.queryList(orderVipRecharge));
		return Result.OK(pageList);
	}
	
	/**
	 * 添加
	 *
	 * @param orderVipRecharge
	 * @return
	 */
	@AutoLog(value = "VIP充值-添加")
	@ApiOperation(value="VIP充值-添加", notes="VIP充值-添加")
	@PostMapping(value = "/add")
	public Result<?> add(@RequestBody OrderVipRecharge orderVipRecharge) {
		orderVipRecharge.setCreateTime(new Date());
		orderVipRecharge.setCreateBy(ObtainUserUtils.getUserName());
		orderVipRecharge.setDelFlag(CommonConstant.DEL_FLAG_0);
		orderVipRechargeService.save(orderVipRecharge);
		return Result.OK("添加成功！");
	}
	
	/**
	 * 编辑
	 *
	 * @param orderVipRecharge
	 * @return
	 */
	@AutoLog(value = "VIP充值-编辑")
	@ApiOperation(value="VIP充值-编辑", notes="VIP充值-编辑")
	@RequestMapping(value = "/edit", method = {RequestMethod.PUT,RequestMethod.POST})
	public Result<?> edit(@RequestBody OrderVipRecharge orderVipRecharge) {
		orderVipRecharge.setUpdateTime(new Date());
		orderVipRecharge.setUpdateBy(ObtainUserUtils.getUserName());
		orderVipRechargeService.updateById(orderVipRecharge);
		return Result.OK("编辑成功!");
	}
	
	/**
	 * 通过id删除
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "VIP充值-通过id删除")
	@ApiOperation(value="VIP充值-通过id删除", notes="VIP充值-通过id删除")
	@DeleteMapping(value = "/delete")
	public Result<?> delete(@RequestParam(name="id",required=true) String id) {
		orderVipRechargeService.removeById(id);
		return Result.OK("删除成功!");
	}
	
	/**
	 * 批量删除
	 *
	 * @param ids
	 * @return
	 */
	@AutoLog(value = "VIP充值-批量删除")
	@ApiOperation(value="VIP充值-批量删除", notes="VIP充值-批量删除")
	@DeleteMapping(value = "/deleteBatch")
	public Result<?> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		this.orderVipRechargeService.removeByIds(Arrays.asList(ids.split(",")));
		return Result.OK("批量删除成功！");
	}
	
	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "VIP充值-通过id查询")
	@ApiOperation(value="VIP充值-通过id查询", notes="VIP充值-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<?> queryById(@RequestParam(name="id",required=true) String id) {
		OrderVipRecharge orderVipRecharge = orderVipRechargeService.getById(id);
		return Result.OK(orderVipRecharge);
	}

  /**
   * 导出excel
   *
   * @param request
   * @param orderVipRecharge
   */
  @RequestMapping(value = "/exportXls")
  public ModelAndView exportXls(HttpServletRequest request, OrderVipRecharge orderVipRecharge) {
      return super.exportXls(request, orderVipRecharge, OrderVipRecharge.class, "VIP充值");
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
      return super.importExcel(request, response, OrderVipRecharge.class);
  }

}
