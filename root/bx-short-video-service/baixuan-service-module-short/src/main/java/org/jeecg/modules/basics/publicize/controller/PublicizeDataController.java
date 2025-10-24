package org.jeecg.modules.basics.publicize.controller;

import java.util.Arrays;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.aspect.annotation.AutoLog;
import org.jeecg.modules.basics.allocat.util.ObtainUserUtils;
import org.jeecg.modules.basics.publicize.entity.PublicizeData;
import org.jeecg.modules.basics.publicize.service.IPublicizeDataService;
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
 * @Description: 推广数据
 * @Author: jeecg-boot
 * @Date:   2024-07-15
 * @Version: V1.0
 */
@Slf4j
@Api(tags="推广数据")
@RestController
@RequestMapping("/publicizeData/publicizeData")
public class PublicizeDataController extends JeecgController<PublicizeData, IPublicizeDataService> {
	@Autowired
	private IPublicizeDataService publicizeDataService;
	
	/**
	 * 分页列表查询
	 *
	 * @param publicizeData
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	@AutoLog(value = "推广数据-分页列表查询")
	@ApiOperation(value="推广数据-分页列表查询", notes="推广数据-分页列表查询")
	@GetMapping(value = "/list")
	public Result<?> queryPageList(PublicizeData publicizeData,
								   @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
								   @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
								   HttpServletRequest req) {
		//QueryWrapper<PublicizeData> queryWrapper = QueryGenerator.initQueryWrapper(publicizeData, req.getParameterMap());
		Page<PublicizeData> page = new Page<PublicizeData>(pageNo, pageSize);
		publicizeData.setSysOrgCode(ObtainUserUtils.getUser().getOrgCode());
		IPage<PublicizeData> pageList = page.setRecords(publicizeDataService.publicizeDataList(publicizeData));
		return Result.OK(pageList);
	}
	
	/**
	 * 添加
	 *
	 * @param publicizeData
	 * @return
	 */
	@AutoLog(value = "推广数据-添加")
	@ApiOperation(value="推广数据-添加", notes="推广数据-添加")
	@PostMapping(value = "/add")
	public Result<?> add(@RequestBody PublicizeData publicizeData) {
		publicizeDataService.save(publicizeData);
		return Result.OK("添加成功！");
	}
	
	/**
	 * 编辑
	 *
	 * @param publicizeData
	 * @return
	 */
	@AutoLog(value = "推广数据-编辑")
	@ApiOperation(value="推广数据-编辑", notes="推广数据-编辑")
	@RequestMapping(value = "/edit", method = {RequestMethod.PUT,RequestMethod.POST})
	public Result<?> edit(@RequestBody PublicizeData publicizeData) {
		publicizeDataService.updateById(publicizeData);
		return Result.OK("编辑成功!");
	}
	
	/**
	 * 通过id删除
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "推广数据-通过id删除")
	@ApiOperation(value="推广数据-通过id删除", notes="推广数据-通过id删除")
	@DeleteMapping(value = "/delete")
	public Result<?> delete(@RequestParam(name="id",required=true) String id) {
		publicizeDataService.removeById(id);
		return Result.OK("删除成功!");
	}
	
	/**
	 * 批量删除
	 *
	 * @param ids
	 * @return
	 */
	@AutoLog(value = "推广数据-批量删除")
	@ApiOperation(value="推广数据-批量删除", notes="推广数据-批量删除")
	@DeleteMapping(value = "/deleteBatch")
	public Result<?> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		this.publicizeDataService.removeByIds(Arrays.asList(ids.split(",")));
		return Result.OK("批量删除成功！");
	}
	
	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "推广数据-通过id查询")
	@ApiOperation(value="推广数据-通过id查询", notes="推广数据-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<?> queryById(@RequestParam(name="id",required=true) String id) {
		PublicizeData publicizeData = publicizeDataService.getById(id);
		return Result.OK(publicizeData);
	}

  /**
   * 导出excel
   *
   * @param request
   * @param publicizeData
   */
  @RequestMapping(value = "/exportXls")
  public ModelAndView exportXls(HttpServletRequest request, PublicizeData publicizeData) {
      return super.exportXls(request, publicizeData, PublicizeData.class, "推广数据");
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
      return super.importExcel(request, response, PublicizeData.class);
  }

}
