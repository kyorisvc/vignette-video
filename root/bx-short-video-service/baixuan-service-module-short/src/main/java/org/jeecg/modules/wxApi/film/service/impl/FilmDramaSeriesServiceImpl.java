package org.jeecg.modules.wxApi.film.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.IdWorker;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.jeecg.common.config.TenantContext;
import org.jeecg.common.constant.CommonConstant;
import org.jeecg.common.exception.JeecgBootException;
import org.jeecg.common.system.vo.LoginUser;
import org.jeecg.common.util.RedisUtil;
import org.jeecg.modules.base.service.BaseCommonService;
import org.jeecg.modules.basics.allocat.util.ObtainUserUtils;
import org.jeecg.modules.basics.common.constant.RedisKeyConstant;
import org.jeecg.modules.wxApi.film.util.AppIdAndSecretUtil;
import org.jeecg.modules.basics.common.util.WeChatClient;
import org.jeecg.modules.basics.film.vo.FilmVideoVo;
import org.jeecg.modules.wxApi.film.constant.DramaSeriesStatusSyncEnum;
import org.jeecg.modules.basics.common.constant.DramaStatusConstant;
import org.jeecg.modules.wxApi.film.entity.FilmDrama;
import org.jeecg.modules.wxApi.film.entity.FilmDramaSeries;
import org.jeecg.modules.basics.film.entity.FilmVideo;
import org.jeecg.modules.basics.film.entity.FilmVideoBase;
import org.jeecg.modules.wxApi.film.mapper.FilmDramaMapper;
import org.jeecg.modules.wxApi.film.mapper.FilmDramaSeriesMapper;
import org.jeecg.modules.basics.film.mapper.FilmVideoBaseMapper;
import org.jeecg.modules.basics.film.mapper.FilmVideoMapper;
import org.jeecg.modules.wxApi.film.service.IFilmDramaSeriesService;
import org.jeecg.modules.wxApi.film.vo.*;
import org.jeecg.modules.wxApi.vo.RechargeVo;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

/**
 * @Description: 剧集管理
 * @Author: jeecg-boot
 * @Date: 2024-04-30
 * @Version: V1.0
 */
@Service
@Slf4j
public class FilmDramaSeriesServiceImpl extends ServiceImpl<FilmDramaSeriesMapper, FilmDramaSeries> implements IFilmDramaSeriesService {

    @Resource
    private FilmDramaSeriesMapper filmDramaSeriesMapper;
    @Resource
    private FilmDramaMapper filmDramaMapper;
    @Resource
    private BaseCommonService commonService;
    @Resource
    private RedisUtil redisUtil;
    @Resource
    private AppIdAndSecretUtil appIdAndSecretUtil;
    @Resource
    private FilmVideoBaseMapper filmVideoBaseMapper;
    @Resource
    private FilmVideoMapper filmVideoMapper;


    @Override
    @Transactional
    public void deleteSeriesById(String id) {
        Optional.ofNullable(id).orElseThrow(() -> new JeecgBootException("请指定删除剧集"));
        FilmDramaSeries series = Optional.ofNullable(filmDramaSeriesMapper.selectById(id)).orElseThrow(() -> new JeecgBootException("找不到指定剧集"));
        LoginUser user = ObtainUserUtils.getUser();
        // 删除阿里云
        // em....这狗东西删不掉啊，先放着
        /*if (StrUtil.isNotBlank(series.getVideoUrl())) {
            String orgCode = user.getOrgCode();
            LambdaQueryWrapper<AllocatStorage> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(AllocatStorage::getSysOrgCode, orgCode);
            AllocatStorage storage = Optional.ofNullable(allocatStorageService.getOne(wrapper))
                    .orElseThrow(() -> new JeecgBootException("获取仓库配置异常"));
            String domain = storage.getCdnUrl().split("//")[1].split("\\.")[0];
            OssBootUtil.customDeleteUrl(series.getVideoUrl(), storage.getEndpoint(),
                    storage.getAccessKeyId(), domain, storage.getAccessKeySecret(), storage.getBucketName());
        }*/
        // 删除媒资
        if (ObjectUtil.isNotNull(series.getMediaId())) {
            List<String> idAndSec = appIdAndSecretUtil.getAppIdAndSecret(user.getOrgCode());
            if (CollUtil.isEmpty(idAndSec)) {
                throw new JeecgBootException("获取小程序配置异常");
            }
            WeChatClient.deleteMedia(idAndSec.get(0), idAndSec.get(1), Long.valueOf(series.getMediaId()));
        }
        // 删除本地
        filmDramaSeriesMapper.deleteById(id);
        // 更新集数
        LambdaQueryWrapper<FilmDramaSeries> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(FilmDramaSeries::getDelFlag, CommonConstant.DEL_FLAG_0)
                .eq(FilmDramaSeries::getForeignKey, series.getForeignKey());
        List<FilmDramaSeries> seriesList = filmDramaSeriesMapper.selectList(wrapper);
        int count = seriesList.size();
        seriesList.forEach(item -> item.setTotalEpisodes(count));
        updateBatchById(seriesList);

        FilmDrama drama = filmDramaMapper.selectById(series.getForeignKey());
        drama.setTotalEpisodes(count);
        filmDramaMapper.updateById(drama);
    }

    @Override
    public List<FilmDramaSeries> selectByMainId(String dramaId) {
        FilmDramaSeries filmDramaSeries = new FilmDramaSeries();
        filmDramaSeries.setFilmDramaId(dramaId);
        filmDramaSeries.setDramaStatus(DramaStatusConstant.DRAMA_STATUS_1);
        return filmDramaSeriesMapper.queryList(filmDramaSeries);
    }

    @Override
    public Page<FilmDramaSeries> selectByForeignKey(FilmDramaSeriesVo vo, Integer pageNo, Integer pageSize) {
        Optional.ofNullable(vo.getId()).orElseThrow(() -> new JeecgBootException("请指定剧目"));
        QueryWrapper<FilmDramaSeries> wrapper = new QueryWrapper<>();
        wrapper.eq("foreign_key", vo.getId());
        wrapper.likeRight(StrUtil.isNotBlank(vo.getName()), "name", vo.getName());
        wrapper.eq(StrUtil.isNotBlank(vo.getDramaStatus()), "drama_status", vo.getDramaStatus());
        wrapper.eq(StrUtil.isNotBlank(vo.getUploadStatus()), "upload_status", vo.getUploadStatus());
        return filmDramaSeriesMapper.selectPage(Page.of(pageNo, pageSize), wrapper);
    }

    @Override
    public List<FilmDramaSeries> queryList(FilmDramaSeries filmDramaSeries) {
        filmDramaSeries.setSysOrgCode(ObtainUserUtils.getUser().getOrgCode());
        return filmDramaSeriesMapper.queryList(filmDramaSeries);
    }

    @Override
    @Transactional
    public void replace(FilmDramaSeriesReplaceVo vo) {
        List<String> appIdAndSecret = appIdAndSecretUtil.getAppIdAndSecret(ObtainUserUtils.getUser().getOrgCode());
        JSONObject reqData = new JSONObject();
        reqData.putOpt("drama_id", vo.getDramaId());
        reqData.putOpt("old_media_id", vo.getOldMediaId());
        reqData.putOpt("new_media_id", vo.getNewMediaId());
        WeChatClient.mediaDramaReplaceAfter(appIdAndSecret.get(0), appIdAndSecret.get(1), reqData);

        LambdaQueryWrapper<FilmDramaSeries> wrapper = new LambdaQueryWrapper<>();
        wrapper.in(FilmDramaSeries::getMediaId, Arrays.asList(vo.getOldMediaId(), vo.getNewMediaId()));
        List<FilmDramaSeries> series = filmDramaSeriesMapper.selectList(wrapper);
        series.forEach(s -> {
            if (s.getMediaId().equals(Integer.valueOf(vo.getOldMediaId()))) {
                s.setDramaStatus(DramaStatusConstant.DRAMA_STATUS_3);
            } else if (s.getMediaId().equals(Integer.valueOf(vo.getNewMediaId()))) {
                s.setDramaStatus(DramaStatusConstant.DRAMA_STATUS_0);
            }
        });
        updateBatchById(series);
    }

    @Override
    @Transactional
    public void replaceLocalSeries(FilmDramaSeriesReplaceVo vo) {
        if (StrUtil.isBlank(vo.getNewMediaId()) || StrUtil.isBlank(vo.getOldMediaId())) {
            throw new JeecgBootException("请指定需要替换的剧集");
        }
        FilmDramaSeries dramaSeries = Optional.ofNullable(filmDramaSeriesMapper.selectById(vo.getOldMediaId()))
                .orElseThrow(() -> new JeecgBootException("未找到指定被替换剧集信息"));

        FilmVideo item = Optional.ofNullable(filmVideoMapper.selectById(vo.getNewMediaId()))
                .orElseThrow(() -> new JeecgBootException("未找到指定替换剧集信息"));

        // 如果当前微信媒资剧集没有上传并且没有媒资ID，那么直接删除;如果有的话就不能删除了，和媒资交互需要新旧剧集信息
        if (ObjectUtil.isNull(dramaSeries.getMediaId()) || dramaSeries.getAuditingStatus().equals(DramaStatusConstant.AUDITING_STATUS_0)) {
            filmDramaSeriesMapper.deleteById(dramaSeries.getId());
        }

        FilmDramaSeries series = new FilmDramaSeries();
        series.setName(item.getVideoName());
        series.setVideoUrl(item.getLink());
        series.setCover(item.getPoster());
        series.setSize(item.getSize());
        series.setForeignKey(dramaSeries.getForeignKey());
        series.setDramaSeries(item.getDramaSeries());
        series.setPrice(BigDecimal.ZERO);
        series.setDramaStatus(DramaStatusConstant.DRAMA_STATUS_1);
        series.setUploadStatus(DramaStatusConstant.DRAMA_STATUS_0);
        series.setAuditingStatus(DramaStatusConstant.AUDITING_STATUS_0);
        series.setPlayUnreal(0);
        series.setLikeUnreal(0);
        series.setCollectUnreal(0);
        series.setTransmitUnreal(0);
        series.setTotalEpisodes(dramaSeries.getTotalEpisodes());
        series.setPlaySecond(0);
        series.setLikeSecond(0);
        series.setCollectSecond(0);
        series.setDramaName(dramaSeries.getDramaName());
        series.setProducerName(dramaSeries.getProducerName());
        series.setUnlockFreeEnd(3);
        series.setUnlockNumber(1);
        series.setUnlockStatus(1);
        series.setUnlockMode("2");
        series.setDelFlag(CommonConstant.DEL_FLAG_0);
        series.setVideoId(item.getId());

        filmDramaSeriesMapper.insert(series);
    }

    @Override
    @Transactional
    public void replaceAuditing(FilmReplaceAudtiingVo vo) {
        if (ObjectUtil.isNull(vo) || CollUtil.isEmpty(vo.getSeries())) {
            throw new JeecgBootException("提交替换剧集异常,请检查");
        }
        QueryWrapper<FilmDrama> dWrapper = new QueryWrapper<>();
        dWrapper.eq("drama_id", vo.getDramaId());
        FilmDrama drama = Optional.ofNullable(filmDramaMapper.selectOne(dWrapper))
                .orElseThrow(() -> new JeecgBootException("未找到指定剧目"));

        List<String> appidAndSecret = appIdAndSecretUtil.getAppIdAndSecret(ObtainUserUtils.getUser().getOrgCode());
        if (CollUtil.isEmpty(appidAndSecret)) {
            throw new JeecgBootException("获取秘钥异常");
        }
        // 检查当前剧目是否有替换中的剧集，需要等待处理完之后再提交
        Set<Object> datas = redisUtil.sGet(RedisKeyConstant.AUDIT_REPLACE_DRAMA_SET);
        if (CollUtil.isNotEmpty(datas) && CollUtil.contains(datas, String.valueOf(vo.getDramaId()))) {
            throw new JeecgBootException("当前该剧集还有审核进行中，请等待审核完毕后再提交");
        }
        LambdaQueryWrapper<FilmDramaSeries> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(FilmDramaSeries::getForeignKey, vo.getForeignKey())
                .eq(FilmDramaSeries::getDelFlag, CommonConstant.DEL_FLAG_0)
                .in(FilmDramaSeries::getDramaStatus, Arrays.asList(DramaStatusConstant.DRAMA_STATUS_0, DramaStatusConstant.DRAMA_STATUS_1));
        // 提交数据
        JSONObject reqData = new JSONObject();
        JSONArray replaceMediaList = new JSONArray();
        // 在库已审核的剧集，不包括待处理的
        List<FilmDramaSeries> mySeries = filmDramaSeriesMapper.selectList(wrapper);
        // 需要修改状态的剧集ids
        List<Integer> replaceIDs = new ArrayList<>();
        vo.getSeries().forEach(item -> {
            String name = item.getName();
            FilmDramaSeries film = mySeries.stream().filter(x -> x.getName().equals(name))
                    .findFirst().orElseThrow(() -> new JeecgBootException("未找到被替换剧集"));
            JSONObject tmp = new JSONObject();
            tmp.putOpt("old", film.getMediaId());
            tmp.putOpt("new", item.getMediaId());
            replaceMediaList.add(tmp);
            replaceIDs.add(item.getMediaId());
        });
        if (CollUtil.isNotEmpty(replaceIDs)) {
            reqData.putOpt("drama_id", vo.getDramaId());
            reqData.putOpt("replace_media_list", replaceMediaList);

            // 提交审核,分为剧目审核通过和剧目审核未通过两种分支，需要调用的接口不同
            String appid = appidAndSecret.get(0);
            String secret = appidAndSecret.get(1);
            if (drama.getAuditingStatus().equals(DramaStatusConstant.AUDITING_STATUS_2)) {
                WeChatClient.mediaDramaReplaceMedias(appid, secret, reqData);
            } else if (drama.getAuditingStatus().equals(DramaStatusConstant.AUDITING_STATUS_3)) {
                WeChatClient.mediaDramaArraign(appid, secret, reqData);
                drama.setDramaStatus(DramaStatusConstant.AUDITING_STATUS_1);
                filmDramaMapper.updateById(drama);
            }

            // 修改剧集状态
            filmDramaSeriesMapper.editAuditStatus2WaitBatch(replaceIDs);
            // 缓存键，用来轮询检查审核状态
            String redisKey = String.format("%s:%s", RedisKeyConstant.AUDIT_REPLACE_DRAMA_SERIES, vo.getDramaId());
            redisUtil.sSet(RedisKeyConstant.AUDIT_REPLACE_DRAMA_SET, vo.getDramaId());
            redisUtil.set(redisKey, String.format("%s:%s:%s:%s", appid, secret, ObtainUserUtils.getLoginTenantId(), CollUtil.join(replaceIDs, ",")));
        }
    }

    @Override
    @Transactional
    public void replaceAuditingStatusCheck() {
        Set<Object> dramaIds = redisUtil.sGet(RedisKeyConstant.AUDIT_REPLACE_DRAMA_SET);
        if (CollUtil.isEmpty(dramaIds)) {
            return;
        }
        dramaIds.forEach(dramaId -> {
            String redisKey = String.format("%s:%s", RedisKeyConstant.AUDIT_REPLACE_DRAMA_SERIES, dramaId);
            Object seriesIds = redisUtil.get(redisKey);
            if (ObjectUtil.isNotNull(seriesIds)) {
                String[] tmp = String.valueOf(seriesIds).split(":");
                String appid = tmp[0];
                String secret = tmp[1];
                String tenantId = tmp[2];
                List<String> mediaIds = Arrays.asList(tmp[3].split(","));
                TenantContext.setTenant(tenantId);
                QueryWrapper<FilmDramaSeries> wrapper = new QueryWrapper<>();
                wrapper.in("media_id", mediaIds);
                List<FilmDramaSeries> series = filmDramaSeriesMapper.selectList(wrapper);
                // 需要保存的数据
                List<FilmDramaSeries> wait4Edit = new ArrayList<>();
                series.forEach(s -> {
                    JSONObject jsonObject = WeChatClient.mediaDetail(appid, secret, String.valueOf(s.getMediaId()));
                    if (ObjectUtil.isNotNull(jsonObject)) {
                        JSONObject auditDetail = jsonObject.getJSONObject("audit_detail");
                        if (ObjectUtil.isNotNull(auditDetail)) {
                            if (auditDetail.getInt("status").equals(3)) {
                                // 成功
                                s.setAuditingStatus(DramaStatusConstant.AUDITING_STATUS_2);
                                s.setUpdateBy("-1");
                                s.setUpdateTime(new Date());
                                wait4Edit.add(s);
                            } else if (auditDetail.getInt("status").equals(4)) {
                                // 失败
                                s.setAuditingStatus(DramaStatusConstant.AUDITING_STATUS_3);
                                s.setErrorMsg(auditDetail.getStr("reason"));
                                s.setUpdateBy("-1");
                                s.setUpdateTime(new Date());
                                wait4Edit.add(s);
                            }

                        }
                    }
                });
                if (CollUtil.isNotEmpty(wait4Edit)) {
                    updateBatchById(wait4Edit);
                }
                // 删除该剧目下的替换剧集
                redisUtil.del(redisKey);
            }
            // 移除缓存键
            redisUtil.setRemove(RedisKeyConstant.AUDIT_REPLACE_DRAMA_SET, dramaId);
        });

    }

    @Override
    @Transactional
    @Async
    public void uploadVideo(FilmVideoVo vo) {
        LoginUser user = ObtainUserUtils.getUser();
        List<FilmVideo> videos = vo.getVideos();
        // 需要先创建一个剧目名称，剧目名称是可以重复的
        FilmDrama filmDrama = BeanUtil.copyProperties(vo, FilmDrama.class);
        filmDrama.setDelFlag(CommonConstant.DEL_FLAG_0);
        filmDrama.setDramaStatus(CommonConstant.STATUS_0);
        filmDrama.setTotalEpisodes(videos.size());
        filmDrama.setTenantId(user.getLoginTenantId());
        filmDramaMapper.insert(filmDrama);
        // 将写入的剧目ID和剧集进行关联
        List<FilmDramaSeries> wait4save = new ArrayList<>();
        videos.forEach(item -> {
            FilmDramaSeries series = new FilmDramaSeries();
            series.setId(IdWorker.getIdStr());
            series.setVideoUrl(item.getLink());
            series.setTotalEpisodes(videos.size());
            series.setForeignKey(filmDrama.getId());
            series.setAuditingStatus(DramaSeriesStatusSyncEnum.NOT_START.getValue());
            series.setName(item.getVideoName());
            series.setCover(StrUtil.isBlank(item.getPoster()) ? vo.getDramaPoster() : item.getPoster());
            series.setSize(item.getSize());
            series.setDelFlag(CommonConstant.DEL_FLAG_0);
            series.setUploadStatus(DramaSeriesStatusSyncEnum.NOT_START.getValue());
            series.setCreateBy(user.getId());
            series.setTenantId(user.getLoginTenantId());
            wait4save.add(series);
        });
        if (CollUtil.isNotEmpty(wait4save)) {
            saveBatch(wait4save);
        }

    }


    @Override
    @Transactional
    public void uploadVideoV3_0(FilmWechatMeiziSyncVo vo) {
        // 1、检查baseVideoId是否在FilmDrama表中存在，如果不存在则需要将信息初始化（为了兼容前面的逻辑）
        // 2、剧集数据分为再次同步和首次同步的，需要先根据uploadStatus进行检查，如果是再次同步的，那么表中已有数据，同步之后仅需要修改状态；首次同步则需要将数据插入
        FilmVideoBase baseVideo = filmVideoBaseMapper.selectById(vo.getBaseVideoId());
        QueryWrapper<FilmDrama> filmDramaQueryWrapper = new QueryWrapper<>();
        filmDramaQueryWrapper.eq("drama_name", baseVideo.getBaseVideoName());
        filmDramaQueryWrapper.eq("sys_org_code", ObtainUserUtils.getUser().getOrgCode());
        FilmDrama filmDrama = filmDramaMapper.selectOne(filmDramaQueryWrapper);
        FilmSyncVideoStatisticsVo statistics = this.synchronousStatistics(vo.getBaseVideoId());
        // 如果不存在的话需要先将信息在filmDrama表中保存一份，这步是为了兼容原来的逻辑，不然改动很大
        if (ObjectUtil.isNull(filmDrama)) {
            filmDrama = new FilmDrama();
            filmDrama.setDramaName(baseVideo.getBaseVideoName());
            filmDrama.setDelFlag(CommonConstant.DEL_FLAG_0);
            filmDrama.setDramaPoster(baseVideo.getBaseVideoPoster());
            filmDrama.setTotalEpisodes(statistics.getTotal());
            filmDramaMapper.insert(filmDrama);
        } else {
            // 如果存在的话仅需要修改海报和总集数
            filmDrama.setTotalEpisodes(statistics.getTotal());
            filmDrama.setDramaPoster(baseVideo.getBaseVideoPoster());
            filmDramaMapper.updateById(filmDrama);
        }
        // 处理各个剧集
        List<FilmDramaSeries> insertList = new ArrayList<>();
        FilmDrama finalFilmDrama = filmDrama;
        vo.getVos().forEach(item -> {
            if (StrUtil.isBlank(item.getUploadStatus()) || StrUtil.equals("0", item.getUploadStatus())) {
                // 如果是空或者0，说明没有同步过
                FilmDramaSeries series = new FilmDramaSeries();
                series.setVideoUrl(item.getLink());
                series.setDelFlag(CommonConstant.DEL_FLAG_0);
                series.setAuditingStatus(DramaStatusConstant.AUDITING_STATUS_0);
                series.setName(item.getVideoName());
                series.setCover(item.getPoster());
                series.setSize(String.valueOf(item.getSize()));
                series.setForeignKey(finalFilmDrama.getId());
                series.setUploadStatus(DramaStatusConstant.DRAMA_STATUS_1);
                series.setVideoId(item.getId());
                series.setTotalEpisodes(statistics.getTotal());
                insertList.add(series);
            } else {
                filmDramaSeriesMapper.changeUploadStatusByForeignKeyAndVideoId(finalFilmDrama.getId(), item.getId(),
                        DramaStatusConstant.DRAMA_STATUS_1, statistics.getTotal(), ObtainUserUtils.getUser().getOrgCode());
            }
        });
        saveBatch(insertList);
        // 同步媒资
        QueryWrapper<FilmDramaSeries> filmDramaSeriesQueryWrapper = new QueryWrapper<>();
        filmDramaSeriesQueryWrapper.eq("sys_org_code", ObtainUserUtils.getUser().getOrgCode());
        filmDramaSeriesQueryWrapper.eq("foreign_key", filmDrama.getId());
        filmDramaSeriesQueryWrapper.ne("upload_status", DramaStatusConstant.DRAMA_STATUS_2);
        filmDramaSeriesQueryWrapper.ne("upload_status", DramaStatusConstant.DRAMA_STATUS_1);
        List<FilmDramaSeries> series = filmDramaSeriesMapper.selectList(filmDramaSeriesQueryWrapper);
        List<FilmDramaSeries> unUploadList = series.stream()
                .filter(item -> !item.getUploadStatus().equals(DramaSeriesStatusSyncEnum.SUCCESS.getValue()) &&
                        !item.getUploadStatus().equals(DramaSeriesStatusSyncEnum.ON_GOING.getValue()))
                .collect(Collectors.toList());
        this.synchronous2meizi(filmDrama.getId(), ObtainUserUtils.getLoginTenantId(), unUploadList);
    }

    @Override
    @Transactional
    public void appendVideo(FilmVideoVo vo) {
        // 这个地方编辑实际上就是追加剧集和修改总集数，其他内容不可更改，要更改去剧目管理那
        Optional.ofNullable(vo.getId()).orElseThrow(() -> new JeecgBootException("参数错误"));
        // 当前在库剧目
        FilmDrama drama = filmDramaMapper.selectById(vo.getId());
        // 当前在库剧目下的剧集
        QueryWrapper<FilmDramaSeries> wrapper = new QueryWrapper<>();
        wrapper.eq("foreign_key", vo.getId());
        wrapper.eq("del_flag", CommonConstant.DEL_FLAG_0);
        // 只查询未被替换的剧集信息
        wrapper.ne("drama_status", DramaStatusConstant.AUDITING_STATUS_2);
        List<FilmDramaSeries> serires = filmDramaSeriesMapper.selectList(wrapper);

        // 设置剧目总集数信息并保存,总集数=原有集数+新增集数-相同名称的剧集数
        AtomicInteger total = new AtomicInteger(serires.size() + vo.getVideos().size());
        LoginUser user = ObtainUserUtils.getUser();
        List<FilmDramaSeries> wait4save = new ArrayList<>();
        List<FilmVideo> videos = vo.getVideos();
        videos.forEach(item -> {
            FilmDramaSeries series = new FilmDramaSeries();
            series.setId(IdWorker.getIdStr());
            series.setVideoUrl(item.getLink());
            series.setForeignKey(vo.getId());
            series.setAuditingStatus(DramaSeriesStatusSyncEnum.NOT_START.getValue());
            series.setName(item.getVideoName());
            series.setCover(StrUtil.isBlank(item.getPoster()) ? vo.getDramaPoster() : item.getPoster());
            series.setSize(item.getSize());
            series.setDelFlag(CommonConstant.DEL_FLAG_0);
            series.setUploadStatus(DramaSeriesStatusSyncEnum.NOT_START.getValue());
            series.setCreateBy(user.getId());
            series.setTenantId(user.getLoginTenantId());
            series.setFilmDramaId(drama.getDramaId());

            // 追加的剧集如果名称相同，则需要将状态设置为待处理
            Optional<FilmDramaSeries> op = serires.stream().filter(s -> s.getName().equals(item.getVideoName())).findFirst();
            if (op.isPresent()) {
                // 有相同剧集名称的，则总集数不能增加
                total.addAndGet(-1);
                series.setDramaStatus(DramaStatusConstant.DRAMA_STATUS_2);
            }
            wait4save.add(series);
        });
        // 修改剧目总集数
        drama.setTotalEpisodes(total.get());
        filmDramaMapper.updateById(drama);
        // 设置在库剧集总集数并保存
        serires.forEach(item -> item.setTotalEpisodes(total.get()));
        updateBatchById(serires);
        // 对追加的剧集赋值集数
        wait4save.forEach(item -> item.setTotalEpisodes(total.get()));
        if (CollUtil.isNotEmpty(wait4save)) {
            saveBatch(wait4save);
        }
    }

    @Override
    @Async
    public void synchronous2meizi(String dramaId, Integer tenantId, List<FilmDramaSeries> unUploadList) {
        // 测试这个之前，必须要先把定时任务开启了，这样才能检查同步状态
        commonService.addLog("用户执行视频同步操作,本地剧目ID:" + dramaId, CommonConstant.OPERATE_TYPE_3, null);

        // 2、查询当前用户的appid和secret,如果没有则抛异常
        List<String> appIdAndSecret = appIdAndSecretUtil.getAppIdAndSecret(ObtainUserUtils.getUser().getOrgCode());
        if (CollUtil.isEmpty(appIdAndSecret)) {
            commonService.addLog("同步视频获取appid异常：" + appIdAndSecret, CommonConstant.OPERATE_TYPE_3, null);
            throw new JeecgBootException("用户小程序配置信息异常");
        }

        String appId = appIdAndSecret.get(0);
        String appSecret = appIdAndSecret.get(1);
        TenantContext.setTenant(String.valueOf(tenantId));
        // 开始同步媒资
        unUploadList.forEach(item -> {
            try {
                Integer taskId = WeChatClient.uploadMeiziFromUrl(appId, appSecret, item.getName(), item.getVideoUrl(),
                        item.getCover(), null);
                // 将需要检查的任务id缓存
                redisUtil.sSet(RedisKeyConstant.UPLOAD_TASK_ID, taskId);
                // 将任务ID关联的appid和secret缓存
                redisUtil.set(RedisKeyConstant.UPLOAD_TASK_ID + ":" + taskId, appId + "&" + appSecret + "&" + item.getId() + "&" + tenantId);
                // 修改状态
                item.setUploadStatus(DramaSeriesStatusSyncEnum.ON_GOING.getValue());
            } catch (Exception e) {
                item.setErrorMsg(e.getMessage());
                // 修改状态
                item.setUploadStatus(DramaSeriesStatusSyncEnum.EXCEPTION.getValue());
            }
        });
        // 将同步完成后的状态写回数据库
        if (CollUtil.isNotEmpty(unUploadList)) {
            updateBatchById(unUploadList);
        }
    }

    @Override
    public void changeStatusByWeixinEvent(JSONObject obj) {
        Integer taskId = obj.getInt("media_id");
        Integer errcode = obj.getInt("errcode");

        if (errcode != 0) {
            obj.putOpt("status", 4);
        } else {
            obj.putOpt("status", 3);
        }
        List<FilmDramaSeries> wait4Edit = CollUtil.newArrayList();
        this.handleMeiziUploadEventTask(taskId, wait4Edit, obj);
        // 更新状态
        if (CollUtil.isNotEmpty(wait4Edit)) {
            wait4Edit.forEach(item -> {
                filmDramaSeriesMapper.updateAfterMeiziSync(item);
            });
            commonService.addLog("微信事件操作视频状态成功", CommonConstant.OPERATE_TYPE_3, null);
        }
    }

    @Override
    public void checkSynchronousStatus() {
        Set<Object> caches = redisUtil.sGet(RedisKeyConstant.UPLOAD_TASK_ID);
        if (CollUtil.isEmpty(caches)) {
            return;
        }
        List<FilmDramaSeries> wait4Edit = CollUtil.newArrayList();
        caches.forEach(item -> {
            handleMeiziUploadEventTask(Integer.valueOf(String.valueOf(item)), wait4Edit, null);
        });
        // 更新状态
        if (CollUtil.isNotEmpty(wait4Edit)) {
            wait4Edit.forEach(item -> filmDramaSeriesMapper.updateAfterMeiziSync(item));
            commonService.addLog("用户执行视频同步操作成功", CommonConstant.OPERATE_TYPE_3, null);
        }

    }

    private void handleMeiziUploadEventTask(Integer taskId, List<FilmDramaSeries> wait4Edit, JSONObject data) {
        log.info("检测到可同步数据:{}", taskId);
        Object appIdAndSecret = redisUtil.get(RedisKeyConstant.UPLOAD_TASK_ID + ":" + taskId);
        if (ObjectUtil.isNull(appIdAndSecret)) {
            log.info("未查询到对应的appid和secret,可能已被处理:{}", taskId);
            return;
        }
        ArrayList<String> idAndSecret = CollUtil.toList(String.valueOf(appIdAndSecret).split("&"));
        String tenantId = String.valueOf(idAndSecret.get(3));
        TenantContext.setTenant(tenantId);
        if (ObjectUtil.isNull(data)) {
            data = WeChatClient.uploadTaskCheck(idAndSecret.get(0), idAndSecret.get(1), taskId);
        }

        if (ObjectUtil.isNull(data) || data.getInt("status") == 2) {
            return;
        }
        // 媒资返回的任务状态
        Integer taskStatus = data.getInt("status");
        // 需要更新的数据
        FilmDramaSeries series = new FilmDramaSeries();
        if (taskStatus.equals(3)) {
            commonService.addLog("开始进行媒资同步：" + series, CommonConstant.OPERATE_TYPE_3, null);
            // 上传成功
            // 将返回的meidia_id与库中的剧集绑定
            Integer mediaId = data.getInt("media_id");
            // 装配需要更新的数据
            series.setId(idAndSecret.get(2));
            series.setMediaId(mediaId);
            series.setUploadStatus(DramaSeriesStatusSyncEnum.SUCCESS.getValue());
            wait4Edit.add(series);
            // 然后将缓存内容删除
            redisUtil.setRemove(RedisKeyConstant.UPLOAD_TASK_ID, taskId);
            redisUtil.del(RedisKeyConstant.UPLOAD_TASK_ID + ":" + taskId);
        } else if (taskStatus.equals(4)) {
            // 上传失败了,失败原因需要同步到数据库
            commonService.addLog("媒资同步异常：" + series, CommonConstant.OPERATE_TYPE_3, null);
            String errmsg = data.getStr("errmsg");
            series.setId(idAndSecret.get(2));
            series.setErrorMsg(errmsg);
            series.setUploadStatus(DramaSeriesStatusSyncEnum.FAILURE.getValue());
            wait4Edit.add(series);
            // 彻底失败了，需要重新上传，所以要把缓存清掉
            redisUtil.setRemove(RedisKeyConstant.UPLOAD_TASK_ID, taskId);
            redisUtil.del(RedisKeyConstant.UPLOAD_TASK_ID + ":" + taskId);
        }
    }

    @Override
    public List<FilmDramaSeries> selectFilmDramaSeries(FilmDramaSeries filmDramaSeries) {

        QueryWrapper<FilmDramaSeries> wrapper = new QueryWrapper<>();
        wrapper.eq("film_drama_id", filmDramaSeries.getFilmDramaId())
                .eq("drama_series", filmDramaSeries.getDramaSeries())
                .eq("tenant_id", filmDramaSeries.getTenantId())
                .eq("sys_org_code", filmDramaSeries.getSysOrgCode());
        List<FilmDramaSeries> list = filmDramaSeriesMapper.selectList(wrapper);
        if (list.size() > 0) {
            for (FilmDramaSeries dramaSeries : list) {
                QueryWrapper<FilmDrama> queryWrapper = new QueryWrapper<>();
                queryWrapper.eq("drama_id", filmDramaSeries.getFilmDramaId());
                FilmDrama drama = filmDramaMapper.selectOne(queryWrapper);
                dramaSeries.setDramaName(drama.getDramaName());
                dramaSeries.setUnlockMode(drama.getUnlockMode());
                dramaSeries.setUnlockNumber(drama.getUnlockNumber());
                dramaSeries.setUnlockFreeEnd(drama.getUnlockFreeEnd());
            }
        }
        return list;
    }

    @Override
    public DramaSeriesVo getPriceByDramaId(String dramaId, String sysOrgCode, String dramaSeries) {
        return filmDramaSeriesMapper.getPriceByDramaId(dramaId, sysOrgCode, dramaSeries);
    }

    @Override
    public WxDramaSeriesVo selectByIdAndMemberId(RechargeVo rechargeVo) {
        return filmDramaSeriesMapper.selectByIdAndMemberId(rechargeVo);
    }

    @Override
    public List<FilmDramaSeries> selectByDramaId(String dramaId) {
        FilmDramaSeries filmDramaSeries = new FilmDramaSeries();
        filmDramaSeries.setFilmDramaId(dramaId);
        filmDramaSeries.setDramaStatus(DramaStatusConstant.DRAMA_STATUS_1);
        return filmDramaSeriesMapper.queryList(filmDramaSeries);
    }

    @Override
    public Page<FilmSyncVideoVo> synchronousList(String baseVideoId, Integer pageNo, Integer pageSize) {
        return filmDramaSeriesMapper.selectSyncVideoList(Page.of(pageNo, pageSize), ObtainUserUtils.getUser().getOrgCode(), baseVideoId);
    }

    @Override
    public FilmSyncVideoStatisticsVo synchronousStatistics(String baseVideoId) {
        List<FilmSyncVideoVo> vo = filmDramaSeriesMapper.selectSyncVideoListStatistics(ObtainUserUtils.getUser().getOrgCode(), baseVideoId);
        AtomicReference<Integer> total = new AtomicReference<>(0);
        AtomicReference<Integer> unSyncCount = new AtomicReference<>(0);
        AtomicReference<Integer> syncCount = new AtomicReference<>(0);
        vo.forEach(item -> {
            total.updateAndGet(v -> v + 1);
            if (!StrUtil.equals(item.getUploadStatus(), "0") && StrUtil.isNotBlank(item.getUploadStatus())) {
                syncCount.updateAndGet(v -> v + 1);
            } else {
                unSyncCount.updateAndGet(v -> v + 1);
            }
        });
        FilmSyncVideoStatisticsVo records = new FilmSyncVideoStatisticsVo();
        records.setTotal(total.get());
        records.setUnSyncCount(unSyncCount.get());
        records.setSyncCount(syncCount.get());
        return records;
    }

    @Override
    public FilmDramaSeries selectDramaSeriesById(String id) {
        return filmDramaSeriesMapper.selectDramaSeriesById(id);
    }

}
