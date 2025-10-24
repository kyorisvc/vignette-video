package org.jeecg.modules.wxApi.film.controller;

import java.util.Arrays;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import cn.hutool.core.util.StrUtil;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.system.query.QueryGenerator;
import org.jeecg.common.aspect.annotation.AutoLog;
import org.jeecg.modules.basics.allocat.util.ObtainUserUtils;
import org.jeecg.modules.wxApi.film.entity.FilmLikeCollect;
import org.jeecg.modules.wxApi.film.service.IFilmLikeCollectService;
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
 * @Description: 点赞收藏
 * @Author: jeecg-boot
 * @Date:   2024-05-16
 * @Version: V1.0
 */
@Slf4j
@Api(tags="点赞收藏")
@RestController
@RequestMapping("/film/filmLikeCollect")
public class FilmLikeCollectController extends JeecgController<FilmLikeCollect, IFilmLikeCollectService> {
	@Autowired
	private IFilmLikeCollectService filmLikeCollectService;
	
	/**
	 * 分页列表查询
	 *
	 * @param filmLikeCollect
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	@ApiOperation(value="点赞收藏-分页列表查询", notes="点赞收藏-分页列表查询")
	@GetMapping(value = "/list")
	public Result<?> queryPageList(FilmLikeCollect filmLikeCollect,
								   @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
								   @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
								   HttpServletRequest req) {
		QueryWrapper<FilmLikeCollect> queryWrapper = QueryGenerator.initQueryWrapper(filmLikeCollect, req.getParameterMap());
		String sysOrgCode = filmLikeCollect.getSysOrgCode();
		if (StrUtil.isBlank(sysOrgCode)) {
			sysOrgCode = ObtainUserUtils.getUser().getOrgCode();
			queryWrapper.likeRight("sys_org_code", sysOrgCode);
		}
		Page<FilmLikeCollect> page = new Page<FilmLikeCollect>(pageNo, pageSize);
		IPage<FilmLikeCollect> pageList = filmLikeCollectService.page(page, queryWrapper);
		return Result.OK(pageList);
	}
	
	/**
	 * 添加
	 *
	 * @param filmLikeCollect
	 * @return
	 */
	@AutoLog(value = "点赞收藏-添加")
	@ApiOperation(value="点赞收藏-添加", notes="点赞收藏-添加")
	@PostMapping(value = "/add")
	public Result<?> add(@RequestBody FilmLikeCollect filmLikeCollect) {
		filmLikeCollectService.save(filmLikeCollect);
		return Result.OK("添加成功！");
	}
	
	/**
	 * 编辑
	 *
	 * @param filmLikeCollect
	 * @return
	 */
	@AutoLog(value = "点赞收藏-编辑")
	@ApiOperation(value="点赞收藏-编辑", notes="点赞收藏-编辑")
	@RequestMapping(value = "/edit", method = {RequestMethod.PUT,RequestMethod.POST})
	public Result<?> edit(@RequestBody FilmLikeCollect filmLikeCollect) {
		filmLikeCollectService.updateById(filmLikeCollect);
		return Result.OK("编辑成功!");
	}
	
	/**
	 * 通过id删除
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "点赞收藏-通过id删除")
	@ApiOperation(value="点赞收藏-通过id删除", notes="点赞收藏-通过id删除")
	@DeleteMapping(value = "/delete")
	public Result<?> delete(@RequestParam(name="id",required=true) String id) {
		filmLikeCollectService.removeById(id);
		return Result.OK("删除成功!");
	}
	
	/**
	 * 批量删除
	 *
	 * @param ids
	 * @return
	 */
	@AutoLog(value = "点赞收藏-批量删除")
	@ApiOperation(value="点赞收藏-批量删除", notes="点赞收藏-批量删除")
	@DeleteMapping(value = "/deleteBatch")
	public Result<?> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		this.filmLikeCollectService.removeByIds(Arrays.asList(ids.split(",")));
		return Result.OK("批量删除成功！");
	}
	
	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "点赞收藏-通过id查询")
	@ApiOperation(value="点赞收藏-通过id查询", notes="点赞收藏-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<?> queryById(@RequestParam(name="id",required=true) String id) {
		FilmLikeCollect filmLikeCollect = filmLikeCollectService.getById(id);
		return Result.OK(filmLikeCollect);
	}

  /**
   * 导出excel
   *
   * @param request
   * @param filmLikeCollect
   */
  @RequestMapping(value = "/exportXls")
  public ModelAndView exportXls(HttpServletRequest request, FilmLikeCollect filmLikeCollect) {
      return super.exportXls(request, filmLikeCollect, FilmLikeCollect.class, "点赞收藏");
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
      return super.importExcel(request, response, FilmLikeCollect.class);
  }

}
