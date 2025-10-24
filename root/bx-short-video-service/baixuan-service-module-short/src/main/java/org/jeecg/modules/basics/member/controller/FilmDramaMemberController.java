package org.jeecg.modules.basics.member.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.aspect.annotation.AutoLog;
import org.jeecg.common.constant.CommonConstant;
import org.jeecg.common.system.base.controller.JeecgController;
import org.jeecg.modules.basics.allocat.util.ObtainUserUtils;
import org.jeecg.modules.basics.member.entity.FilmDramaMember;
import org.jeecg.modules.basics.member.service.IFilmDramaMemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Arrays;
import java.util.Date;

/**
 * @Description: 会员管理表
 * @Author: jeecg-boot
 * @Date: 2024-04-30
 * @Version: V1.0
 */
@Api(tags = "会员管理表")
@RestController
@RequestMapping("/member/filmDramaMember")
@Slf4j
public class FilmDramaMemberController extends JeecgController<FilmDramaMember, IFilmDramaMemberService> {
    @Autowired
    private IFilmDramaMemberService filmDramaMemberService;

    /**
     * 分页列表查询
     *
     * @param filmDramaMember
     * @param pageNo
     * @param pageSize
     * @param req
     * @return
     */
    //@AutoLog(value = "会员管理表-分页列表查询")
    @ApiOperation(value = "会员管理表-分页列表查询", notes = "会员管理表-分页列表查询")
    @GetMapping(value = "/list")
    public Result<?> queryPageList(FilmDramaMember filmDramaMember,
                                                        @RequestParam(name = "pageNo", defaultValue = "1") Integer pageNo,
                                                        @RequestParam(name = "pageSize", defaultValue = "10") Integer pageSize,
                                                        HttpServletRequest req) {
        Page<FilmDramaMember> page = new Page<>(pageNo, pageSize);
        IPage<FilmDramaMember> pageList =  page.setRecords(filmDramaMemberService.listFilmDramaMember(filmDramaMember));

        return Result.OK(pageList);
    }

    /**
     * 添加
     *
     * @param filmDramaMember
     * @return
     */
    @AutoLog(value = "会员管理表-添加")
    @ApiOperation(value = "会员管理表-添加", notes = "会员管理表-添加")
    @RequiresPermissions("member:film_drama_member:add")
    @PostMapping(value = "/add")
    public Result<String> add(@RequestBody FilmDramaMember filmDramaMember) {
        filmDramaMember.setCreateTime(new Date());
        filmDramaMember.setCreateBy(ObtainUserUtils.getUserName());
        filmDramaMember.setDelFlag(CommonConstant.DEL_FLAG_0);
        filmDramaMemberService.save(filmDramaMember);
        return Result.OK("添加成功！");
    }

    /**
     * 编辑
     *
     * @param filmDramaMember
     * @return
     */
    @AutoLog(value = "会员管理表-编辑")
    @ApiOperation(value = "会员管理表-编辑", notes = "会员管理表-编辑")
    @RequiresPermissions("member:film_drama_member:edit")
    @RequestMapping(value = "/edit", method = {RequestMethod.PUT, RequestMethod.POST})
    public Result<String> edit(@RequestBody FilmDramaMember filmDramaMember) {
        filmDramaMember.setUpdateTime(new Date());
        filmDramaMember.setUpdateBy(ObtainUserUtils.getUserName());
        filmDramaMemberService.updateById(filmDramaMember);
        return Result.OK("编辑成功!");
    }

    /**
     * 通过id删除
     *
     * @param id
     * @return
     */
    @AutoLog(value = "会员管理表-通过id删除")
    @ApiOperation(value = "会员管理表-通过id删除", notes = "会员管理表-通过id删除")
    @RequiresPermissions("member:film_drama_member:delete")
    @DeleteMapping(value = "/delete")
    public Result<String> delete(@RequestParam(name = "id", required = true) String id) {
        filmDramaMemberService.delFilmDramaMemberById(id);
        return Result.OK("删除成功!");
    }

    /**
     * 批量删除
     *
     * @param ids
     * @return
     */
    @AutoLog(value = "会员管理表-批量删除")
    @ApiOperation(value = "会员管理表-批量删除", notes = "会员管理表-批量删除")
    @RequiresPermissions("member:film_drama_member:deleteBatch")
    @DeleteMapping(value = "/deleteBatch")
    public Result<String> deleteBatch(@RequestParam(name = "ids", required = true) String ids) {
        this.filmDramaMemberService.delFilmDramaMemberByIds(Arrays.asList(ids.split(",")));
        return Result.OK("批量删除成功!");
    }

    /**
     * 通过id查询
     *
     * @param id
     * @return
     */
    //@AutoLog(value = "会员管理表-通过id查询")
    @ApiOperation(value = "会员管理表-通过id查询", notes = "会员管理表-通过id查询")
    @GetMapping(value = "/queryById")
    public Result<FilmDramaMember> queryById(@RequestParam(name = "id", required = true) String id) {
        FilmDramaMember filmDramaMember = filmDramaMemberService.getById(id);
        if (filmDramaMember == null) {
            return Result.error("未找到对应数据");
        }
        return Result.OK(filmDramaMember);
    }

    @ApiOperation(value = "会员管理表-调整会员状态", notes = "会员管理表-调整会员状态")
    @PostMapping(value = "/changeStatus/{id}")
    public Result<FilmDramaMember> changeStatus(@PathVariable String id) {
        filmDramaMemberService.changeMemberStatus(id);
        return Result.ok();
    }


    /**
     * 导出excel
     *
     * @param request
     * @param filmDramaMember
     */
    @RequiresPermissions("member:film_drama_member:exportXls")
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, FilmDramaMember filmDramaMember) {
        return super.exportXls(request, filmDramaMember, FilmDramaMember.class, "会员管理表");
    }

    /**
     * 通过excel导入数据
     *
     * @param request
     * @param response
     * @return
     */
    @RequiresPermissions("member:film_drama_member:importExcel")
    @RequestMapping(value = "/importExcel", method = RequestMethod.POST)
    public Result<?> importExcel(HttpServletRequest request, HttpServletResponse response) {
        return super.importExcel(request, response, FilmDramaMember.class);
    }

}
