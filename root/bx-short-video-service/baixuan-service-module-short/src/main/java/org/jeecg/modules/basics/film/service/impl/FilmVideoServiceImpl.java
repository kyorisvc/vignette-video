package org.jeecg.modules.basics.film.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.jeecg.common.constant.CommonConstant;
import org.jeecg.common.exception.JeecgBootException;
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
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class FilmVideoServiceImpl extends ServiceImpl<FilmVideoMapper, FilmVideo> implements IFilmVideoService {

    @Resource
    private FilmVideoMapper filmVideoMapper;
    @Resource
    private FilmVideoBaseMapper baseMapper;
    @Resource
    private FilmVideoActorMapper actorMapper;


    @Override
    @Transactional
    public void dramaCreate(FilmVideoBaseVo vo) {
        if (CollUtil.isEmpty(vo.getActorInfo())) {
            throw new JeecgBootException("请完善演员信息");
        }
        log.info("开始创建新的剧目:{}", vo.toString());
        FilmVideoBase film = BeanUtil.copyProperties(vo, FilmVideoBase.class);
        film.setAlbumStatus("3");
        film.setDelFlag(CommonConstant.DEL_FLAG_0);
        baseMapper.insert(film);

        List<FilmVideoActor> actors = vo.getActorInfo();
        actors.forEach(item -> {
            item.setBaseFilmId(film.getId());
            item.setDelFlag(CommonConstant.DEL_FLAG_0);
            actorMapper.insert(item);
        });
    }

    @Override
    @Transactional
    public void dramaEdit(FilmVideoBaseVo vo) {
        if (StrUtil.isBlank(vo.getId())) {
            throw new JeecgBootException("请指定修改剧目");
        }
        if (CollUtil.isEmpty(vo.getActorInfo())) {
            throw new JeecgBootException("请完善演员信息");
        }
        FilmVideoBase data = BeanUtil.copyProperties(vo, FilmVideoBase.class);
        baseMapper.updateById(data);

        // 因为演员可以增减，所以不能直接修改，需要清空后重新保存
        actorMapper.deleteByBaseFilmId(data.getId(), ObtainUserUtils.getUser().getOrgCode());

        List<FilmVideoActor> actors = vo.getActorInfo();
        actors.forEach(item -> {
            item.setId(null);
            item.setBaseFilmId(data.getId());
            item.setDelFlag(CommonConstant.DEL_FLAG_0);
            actorMapper.insert(item);
        });
    }

    @Override
    @Transactional
    public void seriesSave(FilmVideoSeriesVo vo) {
        if (StrUtil.isBlank(vo.getBaseFilmId())) {
            throw new JeecgBootException("请指定基础剧目");
        }
        if (CollUtil.isEmpty(vo.getVideos())) {
            throw new JeecgBootException("请上传剧集视频");
        }
        FilmVideoBase baseData = baseMapper.selectById(vo.getBaseFilmId());
        if (ObjectUtil.isNull(baseData.getTotal())) {
            baseData.setTotal(0);
        }
        // 保存剧集
        vo.getVideos().forEach(item -> {
            item.setBelongId(vo.getBaseFilmId());
            item.setPoster(baseData.getBaseVideoPoster());
            item.setDelFlag(CommonConstant.DEL_FLAG_0);
            filmVideoMapper.insert(item);
        });
        // 更新剧目总集数
        baseData.setTotal(baseData.getTotal() + vo.getVideos().size());
        baseMapper.updateById(baseData);
    }

    @Override
    @Transactional
    public void seriesDeleteById(String id) {
        Optional.ofNullable(id).orElseThrow(() -> new JeecgBootException("请指定删除剧集"));
        FilmVideo video = Optional.ofNullable(filmVideoMapper.selectById(id)).orElseThrow(() -> new JeecgBootException("未找到指定剧集"));
        FilmVideoBase baseData = baseMapper.selectById(video.getBelongId());
        filmVideoMapper.deleteById(video);
        baseData.setTotal(baseData.getTotal() - 1);
        baseMapper.updateById(baseData);
    }

    @Override
    public void seriesEdit(FilmVideo video) {
        Optional.ofNullable(video.getId()).orElseThrow(() -> new JeecgBootException("请指定修改剧集"));
        filmVideoMapper.updateById(video);
    }


    @Override
    public List<FilmVideoBase> baseVideoOptions() {
        QueryWrapper<FilmVideoBase> wrapper = new QueryWrapper<>();
        wrapper.eq("sys_org_code", ObtainUserUtils.getUser().getOrgCode());
        wrapper.select("DISTINCT id,base_video_name,base_video_poster,create_time").orderByDesc("create_time");
        return baseMapper.selectList(wrapper);
    }
}
