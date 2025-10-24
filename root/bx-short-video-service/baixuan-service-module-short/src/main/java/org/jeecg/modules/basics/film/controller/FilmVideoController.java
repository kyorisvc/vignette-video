package org.jeecg.modules.basics.film.controller;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.constant.CommonConstant;
import org.jeecg.common.exception.JeecgBootException;
import org.jeecg.modules.basics.allocat.entity.AllocatStorage;
import org.jeecg.modules.basics.allocat.service.IAllocatStorageService;
import org.jeecg.modules.basics.allocat.util.ObtainUserUtils;
import org.jeecg.modules.basics.film.entity.FilmVideo;
import org.jeecg.modules.basics.film.entity.FilmVideoActor;
import org.jeecg.modules.basics.film.entity.FilmVideoBase;
import org.jeecg.modules.basics.film.mapper.FilmVideoActorMapper;
import org.jeecg.modules.basics.film.mapper.FilmVideoBaseMapper;
import org.jeecg.modules.basics.film.mapper.FilmVideoMapper;
import org.jeecg.modules.basics.film.service.IFilmVideoService;
import org.jeecg.modules.basics.film.vo.FilmVideoBaseVo;
import org.jeecg.modules.basics.film.vo.FilmVideoSeriesVo;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;
import java.util.Optional;

/**
 * 视频资源管理接口
 */
@Slf4j
@Api(tags = "视频资源管理")
@RestController
@RequestMapping("/film/drama")
public class FilmVideoController {

    @Resource
    private IFilmVideoService filmVideoService;
    @Resource
    private FilmVideoBaseMapper baseMapper;
    @Resource
    private FilmVideoActorMapper actorMapper;
    @Resource
    private FilmVideoMapper videoMapper;
    @Resource
    private IAllocatStorageService allocatStorageService;


    @ApiOperation(value = "剧目管理-新增剧目", notes = "剧目管理-新增剧目")
    @PostMapping(value = "/create")
    public Result<?> dramaCreate(@RequestBody FilmVideoBaseVo vo) {
        filmVideoService.dramaCreate(vo);
        return Result.ok();
    }

    @ApiOperation(value = "剧目管理-编辑剧目", notes = "剧目管理-编辑剧目")
    @PostMapping(value = "/edit")
    public Result<?> dramaEdit(@RequestBody FilmVideoBaseVo vo) {
        filmVideoService.dramaEdit(vo);
        return Result.ok();
    }

    @ApiOperation(value = "剧目管理-剧目列表", notes = "剧目管理-剧目列表")
    @GetMapping(value = "/list")
    public Result<?> list(FilmVideoBaseVo vo,
                          @RequestParam(value = "pageNo", defaultValue = "1") Integer pageNo,
                          @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize) {
        QueryWrapper<FilmVideoBase> wrapper = new QueryWrapper<>();
        wrapper.likeRight(StrUtil.isNotBlank(vo.getBaseVideoName()), "base_video_name", vo.getBaseVideoName());
        wrapper.likeRight("sys_org_code", ObtainUserUtils.getUser().getOrgCode());
        wrapper.eq("del_flag", CommonConstant.DEL_FLAG_0);
        Page<FilmVideoBase> records = baseMapper.selectPage(Page.of(pageNo, pageSize), wrapper);
        return Result.ok(records);
    }

    @ApiOperation(value = "剧目管理-新增剧集", notes = "剧目管理-新增剧集")
    @PostMapping(value = "/series/save")
    public Result<?> seriesSave(@RequestBody FilmVideoSeriesVo vo) {
        filmVideoService.seriesSave(vo);
        return Result.ok();
    }

    @ApiOperation(value = "剧目管理-删减剧集", notes = "剧目管理-删减剧集")
    @DeleteMapping(value = "/series/delete/{id}")
    public Result<?> seriesSave(@PathVariable String id) {
        filmVideoService.seriesDeleteById(id);
        return Result.ok();
    }

    @ApiOperation(value = "剧目管理-编辑剧集", notes = "剧目管理-编辑剧集")
    @PostMapping(value = "/series/edit")
    public Result<?> seriesEdit(@RequestBody FilmVideo video) {
        filmVideoService.seriesEdit(video);
        return Result.ok();
    }

    @ApiOperation(value = "剧目管理-剧集列表", notes = "剧目管理-剧集列表")
    @GetMapping(value = "/series/list/{id}")
    public Result<?> series(@PathVariable String id,
                            @RequestParam(value = "pageNo", defaultValue = "1") Integer pageNo,
                            @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize,
                            @RequestParam(value = "videoName", required = false) String videoName) {
        QueryWrapper<FilmVideo> wrapper = new QueryWrapper<>();
        wrapper.eq("belong_id", id);
        wrapper.likeRight("sys_org_code", ObtainUserUtils.getUser().getOrgCode());
        wrapper.like(StrUtil.isNotBlank(videoName), "video_name", videoName);
        Page<FilmVideo> records = videoMapper.selectPage(Page.of(pageNo, pageSize), wrapper);
        return Result.ok(records);
    }

    @ApiOperation(value = "剧目管理-剧目详情", notes = "剧目管理-剧目详情")
    @GetMapping(value = "/detail/{id}")
    public Result<?> detailById(@PathVariable String id) {
        FilmVideoBase data = Optional.ofNullable(baseMapper.selectById(id))
                .orElseThrow(() -> new JeecgBootException("未找到指定剧目"));
        QueryWrapper<FilmVideoActor> wrapper = new QueryWrapper<>();
        wrapper.eq("base_film_id", data.getId());
        List<FilmVideoActor> actors = actorMapper.selectList(wrapper);
        FilmVideoBaseVo vo = BeanUtil.copyProperties(data, FilmVideoBaseVo.class);
        vo.setActorInfo(actors);
        return Result.ok(vo);
    }

    @ApiOperation(value = "视频管理-获取当前用户仓库配置信息", notes = "视频管理-获取当前用户仓库配置信息")
    @GetMapping(value = "/user/storage")
    public Result<?> getCurrentAliOssConfig() {
        QueryWrapper<AllocatStorage> wrapper = new QueryWrapper<>();
        wrapper.eq("del_flag", CommonConstant.DEL_FLAG_0);
        wrapper.likeRight("sys_org_code", ObtainUserUtils.getUser().getOrgCode());
        AllocatStorage data = Optional.ofNullable(allocatStorageService.getOne(wrapper))
                .orElseThrow(() -> new JeecgBootException("未配置用户仓库信息"));
        JSONObject result = new JSONObject();
        String region = data.getEndpoint().split("//")[1].split("\\.")[0];
        result.putOpt("region", region);
        result.putOpt("cdnUrl", data.getCdnUrl());
        result.putOpt("accessKeyId", data.getAccessKeyId());
        result.putOpt("accessKeySecret", data.getAccessKeySecret());
        result.putOpt("bucket", data.getBucketName());
        return Result.ok(result);
    }

    @ApiOperation(value = "视频管理-获取相同名称的可替换选项", notes = "视频管理-获取相同名称的可替换选项")
    @GetMapping(value = "/replace/option")
    public Result<?> replaceOption(String videoName) {
        QueryWrapper<FilmVideo> wrapper = new QueryWrapper<>();
        wrapper.eq("del_flag", CommonConstant.DEL_FLAG_0);
        wrapper.likeRight("sys_org_code", ObtainUserUtils.getUser().getOrgCode());
        wrapper.eq("video_name", videoName);
        wrapper.orderByDesc("create_time");
        return Result.ok(videoMapper.selectList(wrapper));
    }

    /*@ApiOperation(value = "视频管理-视频列表", notes = "视频管理-视频列表")
    @GetMapping(value = "/list")
    public Result<?> list(FilmVideoVo vo,
                          @RequestParam(value = "pageNo", defaultValue = "1") Integer pageNo,
                          @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize) {
        return Result.ok(filmVideoService.filmVideos(vo, pageNo, pageSize));
    }

    @ApiOperation(value = "视频管理-视频上传", notes = "视频管理-视频上传")
    @PostMapping(value = "/save")
    public Result<?> save(@RequestBody FilmVideoVo vo) {
        filmVideoService.saveNewFilmVideo(vo);
        return Result.OK();
    }

    @ApiOperation(value = "视频管理-视频上传编辑与追加剧集", notes = "视频管理-视频上传编辑与追加剧集")
    @PostMapping(value = "/edit")
    public Result<?> edit(@RequestBody FilmVideoVo vo) {
        filmVideoService.editFilmVideo(vo);
        return Result.OK();
    }

    @ApiOperation(value = "视频管理-视频删除（物理）", notes = "视频管理-视频删除（物理）")
    @DeleteMapping(value = "/delete/{id}")
    public Result<?> delete(@PathVariable String id) {
        filmVideoMapper.deleteById(id);
        return Result.OK();
    }*/

    @ApiOperation(value = "剧目管理-可选剧目选项", notes = "剧目管理-可选剧目选项")
    @GetMapping(value = "/options")
    public Result<?> options() {
        return Result.ok(filmVideoService.baseVideoOptions());
    }

}
