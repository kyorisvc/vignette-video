package org.jeecg.modules.basics.allocat.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.aspect.annotation.AutoLog;
import org.jeecg.common.constant.CommonConstant;
import org.jeecg.common.system.base.controller.JeecgController;
import org.jeecg.modules.basics.allocat.entity.AllocatVipEequity;
import org.jeecg.modules.basics.allocat.service.IAllocatVipEequityService;
import org.jeecg.modules.basics.allocat.util.ObtainUserUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Arrays;
import java.util.Date;

/**
 * @Description: 权益设置
 * @Author: jeecg-boot
 * @Date:   2024-04-24
 * @Version: V1.0
 */
@Slf4j
@Api(tags="VIP套餐-权益设置")
@RestController
@RequestMapping("/vip/vipEequity")
public class AllocatVipEequityController extends JeecgController<AllocatVipEequity, IAllocatVipEequityService> {
	@Autowired
	private IAllocatVipEequityService vipEequityService;
	
	/**
	 * 分页列表查询
	 *
	 * @param vipEequity
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	@AutoLog(value = "VIP套餐-权益设置-分页列表查询")
	@ApiOperation(value="VIP套餐-权益设置-分页列表查询", notes="VIP套餐-权益设置-分页列表查询")
	@GetMapping(value = "/list")
	public Result<?> queryPageList(AllocatVipEequity vipEequity,
								   @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
								   @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
								   HttpServletRequest req) {
		Result<IPage<AllocatVipEequity>> result = new Result<IPage<AllocatVipEequity>>();
		Page<AllocatVipEequity> page = new Page<AllocatVipEequity>(pageNo, pageSize);
		IPage<AllocatVipEequity> pageList = page.setRecords(vipEequityService.listAllVipEequity(vipEequity));
		return Result.OK(pageList);
	}
	
	/**
	 * 添加
	 *
	 * @param vipEequity
	 * @return
	 */
	@AutoLog(value = "VIP套餐-权益设置-添加")
	@ApiOperation(value="VIP套餐-权益设置-添加", notes="VIP套餐-权益设置-添加")
	@PostMapping(value = "/add")
	public Result<?> add(@RequestBody AllocatVipEequity vipEequity) {
		vipEequity.setDelFlag(CommonConstant.DEL_FLAG_0);
		vipEequity.setCreateTime(new Date());
		vipEequity.setCreateBy(ObtainUserUtils.getUserName());
		vipEequityService.save(vipEequity);
		return Result.OK("添加成功！");
	}
	
	/**
	 * 编辑
	 *
	 * @param vipEequity
	 * @return
	 */
	@AutoLog(value = "VIP套餐-权益设置-编辑")
	@ApiOperation(value="VIP套餐-权益设置-编辑", notes="VIP套餐-权益设置-编辑")
	@RequestMapping(value = "/edit", method = {RequestMethod.PUT,RequestMethod.POST})
	public Result<?> edit(@RequestBody AllocatVipEequity vipEequity) {
		vipEequity.setUpdateTime(new Date());
		vipEequity.setCreateBy(ObtainUserUtils.getUserName());
		vipEequityService.updateById(vipEequity);
		return Result.OK("编辑成功!");
	}
	
	/**
	 * 通过id删除
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "VIP套餐-权益设置-通过id删除")
	@ApiOperation(value="VIP套餐-权益设置-通过id删除", notes="VIP套餐-权益设置-通过id删除")
	@DeleteMapping(value = "/delete")
	public Result<?> delete(@RequestParam(name="id",required=true) String id) {
		this.vipEequityService.deleteVipEequityById(id);
		return Result.OK("删除成功!");
	}
	
	/**
	 * 批量删除
	 *
	 * @param ids
	 * @return
	 */
	@AutoLog(value = "VIP套餐-权益设置-批量删除")
	@ApiOperation(value="VIP套餐-权益设置-批量删除", notes="VIP套餐-权益设置-批量删除")
	@DeleteMapping(value = "/deleteBatch")
	public Result<?> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		this.vipEequityService.deleteVipEequityByIds(Arrays.asList(ids.split(",")));
		return Result.OK("批量删除成功！");
	}
	
	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "VIP套餐-权益设置-通过id查询")
	@ApiOperation(value="VIP套餐-权益设置-通过id查询", notes="VIP套餐-权益设置-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<?> queryById(@RequestParam(name="id",required=true) String id) {
		AllocatVipEequity vipEequity = vipEequityService.getById(id);
		return Result.OK(vipEequity);
	}

  /**
   * 导出excel
   *
   * @param request
   * @param vipEequity
   */
  @RequestMapping(value = "/exportXls")
  public ModelAndView exportXls(HttpServletRequest request, AllocatVipEequity vipEequity) {
      return super.exportXls(request, vipEequity, AllocatVipEequity.class, "VIP套餐-权益设置");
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
      return super.importExcel(request, response, AllocatVipEequity.class);
  }

}
