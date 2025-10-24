package org.jeecg.modules.basics.order.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.aspect.annotation.AutoLog;
import org.jeecg.common.config.TenantContext;
import org.jeecg.common.constant.CommonConstant;
import org.jeecg.common.system.base.controller.JeecgController;
import org.jeecg.common.util.oConvertUtils;
import org.jeecg.config.mybatis.MybatisPlusSaasConfig;
import org.jeecg.modules.basics.allocat.util.ObtainUserUtils;
import org.jeecg.modules.basics.order.service.IOrderPayRechargeService;
import org.jeecg.modules.basics.order.entity.OrderPayRecharge;
import org.jeecg.modules.basics.order.vo.OrderPayRechargeVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Arrays;
import java.util.Date;

 /**
 * @Description: 消费订单
 * @Author: jeecg-boot
 * @Date:   2024-05-09
 * @Version: V1.0
 */
@Slf4j
@Api(tags="消费订单")
@RestController
@RequestMapping("/order/orderPayRecharge")
public class OrderPayRechargeController extends JeecgController<OrderPayRecharge, IOrderPayRechargeService> {
	@Autowired
	private IOrderPayRechargeService orderPayRechargeService;
	
	/**
	 * 分页列表查询
	 *
	 * @param orderPayRecharge
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	@AutoLog(value = "消费订单-分页列表查询")
	@ApiOperation(value="消费订单-分页列表查询", notes="消费订单-分页列表查询")
	@GetMapping(value = "/list")
	public Result<?> queryPageList(OrderPayRecharge orderPayRecharge,
								   @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
								   @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
								   HttpServletRequest req) {
		//是否开启系统管理模块的多租户数据隔离【SAAS多租户模式】
		if(MybatisPlusSaasConfig.OPEN_SYSTEM_TENANT_CONTROL){
			orderPayRecharge.setTenantId(oConvertUtils.getInt(TenantContext.getTenant(),0));
		}
		Page<OrderPayRecharge> page = new Page<OrderPayRecharge>(pageNo, pageSize);
		IPage<OrderPayRecharge> pageList = page.setRecords(orderPayRechargeService.queryList(orderPayRecharge));
		return Result.OK(pageList);
	}
	
	/**
	 * 添加
	 *
	 * @param orderPayRecharge
	 * @return
	 */
	@AutoLog(value = "消费订单-添加")
	@ApiOperation(value="消费订单-添加", notes="消费订单-添加")
	@PostMapping(value = "/add")
	public Result<?> add(@RequestBody OrderPayRecharge orderPayRecharge) {
		orderPayRecharge.setCreateTime(new Date());
		orderPayRecharge.setCreateBy(ObtainUserUtils.getUserName());
		orderPayRecharge.setDelFlag(CommonConstant.DEL_FLAG_0);
		orderPayRechargeService.save(orderPayRecharge);
		return Result.OK("添加成功！");
	}
	
	/**
	 * 编辑
	 *
	 * @param orderPayRecharge
	 * @return
	 */
	@AutoLog(value = "消费订单-编辑")
	@ApiOperation(value="消费订单-编辑", notes="消费订单-编辑")
	@RequestMapping(value = "/edit", method = {RequestMethod.PUT,RequestMethod.POST})
	public Result<?> edit(@RequestBody OrderPayRecharge orderPayRecharge) {
		orderPayRecharge.setUpdateTime(new Date());
		orderPayRecharge.setUpdateBy(ObtainUserUtils.getUserName());
		orderPayRechargeService.updateById(orderPayRecharge);
		return Result.OK("编辑成功!");
	}
	
	/**
	 * 通过id删除
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "消费订单-通过id删除")
	@ApiOperation(value="消费订单-通过id删除", notes="消费订单-通过id删除")
	@DeleteMapping(value = "/delete")
	public Result<?> delete(@RequestParam(name="id",required=true) String id) {
		orderPayRechargeService.removeById(id);
		return Result.OK("删除成功!");
	}
	
	/**
	 * 批量删除
	 *
	 * @param ids
	 * @return
	 */
	@AutoLog(value = "消费订单-批量删除")
	@ApiOperation(value="消费订单-批量删除", notes="消费订单-批量删除")
	@DeleteMapping(value = "/deleteBatch")
	public Result<?> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		this.orderPayRechargeService.removeByIds(Arrays.asList(ids.split(",")));
		return Result.OK("批量删除成功！");
	}
	
	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "消费订单-通过id查询")
	@ApiOperation(value="消费订单-通过id查询", notes="消费订单-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<?> queryById(@RequestParam(name="id",required=true) String id) {
		OrderPayRecharge orderPayRecharge = orderPayRechargeService.getById(id);
		return Result.OK(orderPayRecharge);
	}

	 @ApiOperation(value = "微信API-消费订单列表", notes = "微信API-消费订单列表")
	 @GetMapping(value = "/orderPayRechargeList")
	 public Result<?> orderPayRechargeList(@RequestParam(value = "pageNo",defaultValue = "1")Integer pageNo,
										   @RequestParam(value = "pageSize",defaultValue = "10")Integer pageSize,
										   OrderPayRechargeVo vo) {
		 return Result.OK(orderPayRechargeService.queryListVo(vo,pageNo,pageSize));
	 }

  /**
   * 导出excel
   *
   * @param request
   * @param orderPayRecharge
   */
  @RequestMapping(value = "/exportXls")
  public ModelAndView exportXls(HttpServletRequest request, OrderPayRecharge orderPayRecharge) {
      return super.exportXls(request, orderPayRecharge, OrderPayRecharge.class, "消费订单");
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
      return super.importExcel(request, response, OrderPayRecharge.class);
  }

}
