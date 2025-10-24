package org.jeecg.modules.basics.publicize.controller;

import java.util.Arrays;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.system.query.QueryGenerator;
import org.jeecg.common.aspect.annotation.AutoLog;
import org.jeecg.modules.basics.allocat.util.ObtainUserUtils;
import org.jeecg.modules.basics.publicize.entity.PublicizeWithdraw;
import org.jeecg.modules.basics.publicize.service.IPublicizeWithdrawService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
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
 * @Description: 提现记录
 * @Author: jeecg-boot
 * @Date:   2024-07-15
 * @Version: V1.0
 */
@Slf4j
@Api(tags="提现记录")
@RestController
@RequestMapping("/publicize/publicizeWithdraw")
public class PublicizeWithdrawController extends JeecgController<PublicizeWithdraw, IPublicizeWithdrawService> {
	@Autowired
	private IPublicizeWithdrawService publicizeWithdrawService;
	
	/**
	 * 分页列表查询
	 *
	 * @param publicizeWithdraw
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	@AutoLog(value = "提现记录-分页列表查询")
	@ApiOperation(value="提现记录-分页列表查询", notes="提现记录-分页列表查询")
	@GetMapping(value = "/list")
	public Result<?> queryPageList(PublicizeWithdraw publicizeWithdraw,
								   @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
								   @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
								   HttpServletRequest req) {
		QueryWrapper<PublicizeWithdraw> queryWrapper = QueryGenerator.initQueryWrapper(publicizeWithdraw, req.getParameterMap());
		queryWrapper.likeRight("sys_org_code", ObtainUserUtils.getUser().getOrgCode());
		Page<PublicizeWithdraw> page = new Page<PublicizeWithdraw>(pageNo, pageSize);
		IPage<PublicizeWithdraw> pageList = publicizeWithdrawService.page(page, queryWrapper);
		return Result.OK(pageList);
	}
	
	/**
	 * 添加
	 *
	 * @param publicizeWithdraw
	 * @return
	 */
	@AutoLog(value = "提现记录-添加")
	@ApiOperation(value="提现记录-添加", notes="提现记录-添加")
	@PostMapping(value = "/add")
	public Result<?> add(@RequestBody PublicizeWithdraw publicizeWithdraw) {
		publicizeWithdrawService.save(publicizeWithdraw);
		return Result.OK("添加成功！");
	}
	
	/**
	 * 编辑
	 *
	 * @param publicizeWithdraw
	 * @return
	 */
	@AutoLog(value = "提现记录-编辑")
	@ApiOperation(value="提现记录-编辑", notes="提现记录-编辑")
	@RequestMapping(value = "/edit", method = {RequestMethod.PUT,RequestMethod.POST})
	public Result<?> edit(@RequestBody PublicizeWithdraw publicizeWithdraw) {
		publicizeWithdrawService.updateById(publicizeWithdraw);
		return Result.OK("编辑成功!");
	}

	 /**
	  * 结算
	  */
	 @AutoLog(value = "提现记录-提现")
	 @ApiOperation(value="提现记录-结算", notes="提现记录-结算")
	 @PostMapping(value = "/settlement")
	 public Result<?> settlement(@RequestBody PublicizeWithdraw publicizeWithdraw) {
		 //publicizeWithdrawService.settlement(id);
		 return Result.OK("结算成功!");
	 }
	
	/**
	 * 通过id删除
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "提现记录-通过id删除")
	@ApiOperation(value="提现记录-通过id删除", notes="提现记录-通过id删除")
	@DeleteMapping(value = "/delete")
	public Result<?> delete(@RequestParam(name="id",required=true) String id) {
		publicizeWithdrawService.removeById(id);
		return Result.OK("删除成功!");
	}
	
	/**
	 * 批量删除
	 *
	 * @param ids
	 * @return
	 */
	@AutoLog(value = "提现记录-批量删除")
	@ApiOperation(value="提现记录-批量删除", notes="提现记录-批量删除")
	@DeleteMapping(value = "/deleteBatch")
	public Result<?> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		this.publicizeWithdrawService.removeByIds(Arrays.asList(ids.split(",")));
		return Result.OK("批量删除成功！");
	}
	
	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "提现记录-通过id查询")
	@ApiOperation(value="提现记录-通过id查询", notes="提现记录-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<?> queryById(@RequestParam(name="id",required=true) String id) {
		PublicizeWithdraw publicizeWithdraw = publicizeWithdrawService.getById(id);
		return Result.OK(publicizeWithdraw);
	}

  /**
   * 导出excel
   *
   * @param request
   * @param publicizeWithdraw
   */
  @RequestMapping(value = "/exportXls")
  public ModelAndView exportXls(HttpServletRequest request, PublicizeWithdraw publicizeWithdraw) {
      return super.exportXls(request, publicizeWithdraw, PublicizeWithdraw.class, "提现记录");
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
      return super.importExcel(request, response, PublicizeWithdraw.class);
  }

}
