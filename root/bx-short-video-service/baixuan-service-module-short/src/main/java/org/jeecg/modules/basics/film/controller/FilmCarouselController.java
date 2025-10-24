package org.jeecg.modules.basics.film.controller;


import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.constant.CommonConstant;
import org.jeecg.common.exception.JeecgBootException;
import org.jeecg.modules.basics.allocat.util.ObtainUserUtils;
import org.jeecg.modules.basics.film.entity.FilmCarousel;
import org.jeecg.modules.basics.film.mapper.FilmCarouselMapper;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.Optional;

@Slf4j
@Api(tags = "轮播管理")
@RestController
@RequestMapping("/carousel")
public class FilmCarouselController {

    @Resource
    private FilmCarouselMapper filmCarouselMapper;

    @ApiOperation(value = "轮播管理-分页列表", notes = "轮播管理-分页列表")
    @GetMapping(value = "/list")
    public Result<?> list(FilmCarousel entity,
                          @RequestParam(value = "pageNo", defaultValue = "1") Integer pageNo,
                          @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize) {
        QueryWrapper<FilmCarousel> wrapper = new QueryWrapper<>();
        wrapper.likeRight("sys_org_code", ObtainUserUtils.getUser().getOrgCode());
        wrapper.eq(StrUtil.isNotBlank(entity.getTitle()), "title", entity.getTitle());
        wrapper.eq(StrUtil.isNotBlank(entity.getBaseVideoId()), "base_video_id", entity.getBaseVideoId());
        return Result.ok(filmCarouselMapper.selectPage(Page.of(pageNo, pageSize), wrapper));
    }


    @ApiOperation(value = "轮播管理-新增", notes = "轮播管理-新增")
    @PostMapping(value = "/save")
    public Result<?> save(@RequestBody FilmCarousel entity) {
        entity.setDelFlag(CommonConstant.DEL_FLAG_0);
        filmCarouselMapper.insert(entity);
        return Result.OK();
    }

    @ApiOperation(value = "轮播管理-编辑", notes = "轮播管理-编辑")
    @PostMapping(value = "/edit")
    public Result<?> edit(@RequestBody FilmCarousel entity) {
        filmCarouselMapper.updateById(entity);
        return Result.OK();
    }

    @ApiOperation(value = "轮播管理-轮播删除（物理）", notes = "轮播管理-轮播删除（物理）")
    @DeleteMapping(value = "/delete/{id}")
    public Result<?> delete(@PathVariable String id) {
        Optional.ofNullable(id).orElseThrow(() -> new JeecgBootException("请指定删除对象"));
        filmCarouselMapper.deleteById(id);
        return Result.OK();
    }

    @ApiOperation(value = "轮播管理-轮播删除（逻辑）", notes = "轮播管理-轮播删除（逻辑）")
    @DeleteMapping(value = "/deleteSoft/{id}")
    public Result<?> deleteSoft(@PathVariable String id) {
        Optional.ofNullable(id).orElseThrow(() -> new JeecgBootException("请指定删除对象"));
        FilmCarousel data = Optional.ofNullable(filmCarouselMapper.selectById(id))
                .orElseThrow(() -> new JeecgBootException("未找到指定对象"));
        data.setDelFlag(CommonConstant.DEL_FLAG_1);
        filmCarouselMapper.updateById(data);
        return Result.OK();
    }
}
