package org.jeecg.modules.wxApi.film.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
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
import org.jeecg.common.util.oConvertUtils;
import org.jeecg.modules.base.service.BaseCommonService;
import org.jeecg.modules.basics.allocat.util.BigDecimalCalculateUtils;
import org.jeecg.modules.basics.allocat.util.ObtainUserUtils;
import org.jeecg.modules.basics.common.constant.DramaStatusConstant;
import org.jeecg.modules.basics.common.constant.RedisKeyConstant;
import org.jeecg.modules.basics.common.util.WeChatClient;
import org.jeecg.modules.basics.common.vo.MeiziArraignDramaInfoVo;
import org.jeecg.modules.basics.common.vo.MeiziDramaActorVo;
import org.jeecg.modules.basics.common.vo.MeiziInfoVo;
import org.jeecg.modules.basics.common.vo.MeiziPlayLinkVo;
import org.jeecg.modules.basics.film.entity.FilmVideo;
import org.jeecg.modules.basics.film.entity.FilmVideoActor;
import org.jeecg.modules.basics.film.entity.FilmVideoBase;
import org.jeecg.modules.basics.film.mapper.FilmVideoActorMapper;
import org.jeecg.modules.basics.film.mapper.FilmVideoBaseMapper;
import org.jeecg.modules.basics.film.mapper.FilmVideoMapper;
import org.jeecg.modules.wxApi.film.constant.DramaSeriesStatusSyncEnum;
import org.jeecg.modules.wxApi.film.entity.FilmDrama;
import org.jeecg.modules.wxApi.film.entity.FilmDramaActor;
import org.jeecg.modules.wxApi.film.entity.FilmDramaSeries;
import org.jeecg.modules.wxApi.film.mapper.FilmDramaActorMapper;
import org.jeecg.modules.wxApi.film.mapper.FilmDramaMapper;
import org.jeecg.modules.wxApi.film.mapper.FilmDramaSeriesMapper;
import org.jeecg.modules.wxApi.film.service.IFilmDramaSeriesSecondService;
import org.jeecg.modules.wxApi.film.service.IFilmDramaSeriesService;
import org.jeecg.modules.wxApi.film.service.IFilmDramaService;
import org.jeecg.modules.wxApi.film.util.AppIdAndSecretUtil;
import org.jeecg.modules.wxApi.film.vo.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @Description: 剧目信息
 * @Author: jeecg-boot
 * @Date: 2024-04-30
 * @Version: V1.0
 */
@Service
@Slf4j
public class FilmDramaServiceImpl extends ServiceImpl<FilmDramaMapper, FilmDrama> implements IFilmDramaService {

    @Resource
    private FilmDramaMapper filmDramaMapper;
    @Resource
    private FilmDramaSeriesMapper filmDramaSeriesMapper;
    @Resource
    private IFilmDramaSeriesService filmDramaSeriesService;
    @Resource
    private IFilmDramaSeriesSecondService filmDramaSeriesSecondService;
    @Resource
    private AppIdAndSecretUtil appIdAndSecretUtil;
    @Resource
    private FilmDramaActorMapper filmDramaActorMapper;
    @Resource
    private BaseCommonService commonService;
    @Resource
    private RedisUtil redisUtil;
    @Resource
    private FilmVideoBaseMapper filmVideoBaseMapper;
    @Resource
    private FilmVideoActorMapper actorMapper;
    @Resource
    private FilmVideoMapper videoMapper;
//    @Resource
//    private KsFilmVideoBaseMapper ksFilmVideoBaseMapper;

	/*@Autowired
	private FilmDramaSeriesSecondServiceImpl filmDramaSeriesSecondService;*/

    @Value("${jeecg.path.upload}")
    private String uploadPath;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void saveMain(FilmDrama filmDrama) {
        filmDrama.setCreateTime(new Date());
        filmDrama.setCreateBy(ObtainUserUtils.getUserName());
        filmDrama.setDelFlag(CommonConstant.DEL_FLAG_0);
        filmDrama.setDramaStatus(DramaStatusConstant.DRAMA_STATUS_0);//新增剧目信息 剧目都为下架状态 只有审核通过后才会修改为上架状态
        //pdFilmDrama(filmDrama);
        filmDramaMapper.insert(filmDrama);
    }

    @Override
    public FilmDramSubmitVo detail(String id) {
        Optional.ofNullable(id).orElseThrow(() -> new JeecgBootException("请指定查询对象"));
        FilmDrama data = filmDramaMapper.selectById(id);
        QueryWrapper<FilmDramaActor> wrapper = new QueryWrapper<>();
        wrapper.eq("foreign_key", id);
        List<FilmDramaActor> actors = filmDramaActorMapper.selectList(wrapper);

        FilmDramSubmitVo vo = BeanUtil.copyProperties(data, FilmDramSubmitVo.class);
        vo.setActorInfo(BeanUtil.copyToList(actors, FilmActorVo.class));
        return vo;
    }

    public void pdFilmDrama(FilmDrama filmDrama) {
        if (oConvertUtils.isEmpty(filmDrama.getProducerId())) {
            throw new RuntimeException("没有选择制作方，字段名：producerId!");
        }
        if (oConvertUtils.isEmpty(filmDrama.getProducerName())) {
            throw new RuntimeException("请传入制作方名称，字段名：producerName!");
        }
        // 租户ID有两种方式获取 1.获取当前登陆人的租户id 2.使用制作方id 推荐使用制作方id
        if (oConvertUtils.isEmpty(filmDrama.getTenantId())) {
            //filmDrama.setTenantId(ObtainUserUtils.getLoginTenantId());
            filmDrama.setTenantId(Integer.valueOf(filmDrama.getProducerId()));
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateMain(FilmDrama filmDrama) {
        filmDrama.setUpdateTime(new Date());
        filmDrama.setUpdateBy(ObtainUserUtils.getUserName());
        //pdFilmDrama(filmDrama);
        filmDramaMapper.updateById(filmDrama);
    }

    @Override
    @Transactional
    public void updateMainNew(FilmDramSubmitVo vo) {
        FilmDrama filmDrama = BeanUtil.copyProperties(vo, FilmDrama.class);
        updateById(filmDrama);
        List<FilmActorVo> actorInfos = vo.getActorInfo();
        if (CollUtil.isNotEmpty(actorInfos)) {
            List<FilmDramaActor> saveActors = new ArrayList<>();
            actorInfos.forEach(item -> {
                FilmDramaActor actor = BeanUtil.copyProperties(item, FilmDramaActor.class);
                actor.setForeignKey(filmDrama.getId());
                if (StrUtil.isNotBlank(filmDrama.getDramaId())) {
                    actor.setDramaId(filmDrama.getDramaId());
                }
                actor.setId(IdWorker.getIdStr());
                actor.setCreateBy(ObtainUserUtils.getUser().getId());
                actor.setDelFlag(CommonConstant.DEL_FLAG_0);
                actor.setTenantId(ObtainUserUtils.getLoginTenantId());
                actor.setSysOrgCode(ObtainUserUtils.getUser().getOrgCode());
                saveActors.add(actor);
            });
            if (CollUtil.isNotEmpty(saveActors)) {
                filmDramaActorMapper.selfRemoveByForeignKey(filmDrama.getId());
                filmDramaActorMapper.selfSaveBatch(saveActors);
            }
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delMain(String id) {
        filmDramaSeriesMapper.deleteByMainId(id);
        filmDramaMapper.deleteMainById(id);
        filmDramaActorMapper.loginDelByForeignKey(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delBatchMain(List<String> idList) {
        for (String id : idList) {
            filmDramaSeriesMapper.deleteByMainId(id);
            filmDramaMapper.deleteMainById(id);
        }
    }

    @Override
    @Transactional
    public void bind(String baseFilmId) {
        FilmVideoBase baseFilm = Optional.ofNullable(filmVideoBaseMapper.selectById(baseFilmId))
                .orElseThrow(() -> new JeecgBootException("未找到指定剧目"));

        // 检查是否关联
        QueryWrapper<FilmDrama> dramaWrapper = new QueryWrapper<>();
        dramaWrapper.eq("base_film_id", baseFilmId);
        dramaWrapper.eq("sys_org_code", ObtainUserUtils.getUser().getOrgCode());
        dramaWrapper.eq("del_flag", CommonConstant.DEL_FLAG_0);
        boolean exists = filmDramaMapper.exists(dramaWrapper);
        if (exists) {
            throw new JeecgBootException("该剧目已关联，请勿重复关联");
        }

        FilmDrama entity = new FilmDrama();
        // 保存剧目信息
        entity.setDramaName(baseFilm.getBaseVideoName());
        entity.setDramaPoster(baseFilm.getBaseVideoPoster());
        entity.setTotalEpisodes(baseFilm.getTotal());
        entity.setDelFlag(CommonConstant.DEL_FLAG_0);
        entity.setAuditingStatus(DramaStatusConstant.AUDITING_STATUS_0);
        entity.setDramaDescribe(baseFilm.getDesp());
        entity.setRecommendationLanguage(baseFilm.getRecommendation());
        entity.setDramaYear(String.valueOf(baseFilm.getYear()));
        entity.setDramaClassify(baseFilm.getLocalTags());
        entity.setDramaSign("1");
        entity.setDramaChannel("1");
        entity.setDramaMode("2");
        entity.setProducerName(baseFilm.getProductionOrganisation());
        entity.setDramaAuthType("2");
        entity.setDramaFreeStart(1);
        entity.setDramaFreeEnd(3);
        entity.setUnlockMode("2");
        entity.setUnlockNumber(1);
        entity.setDramaStatus("0");
        entity.setUnlockFreeStart(1);
        entity.setUnlockFreeEnd(3);
        entity.setBaseFilmId(baseFilmId);
        filmDramaMapper.insert(entity);

        // 演员信息
        QueryWrapper<FilmVideoActor> actorWrapper = new QueryWrapper<>();
        actorWrapper.eq("base_film_id", baseFilm.getId());
        List<FilmVideoActor> actors = actorMapper.selectList(actorWrapper);
        List<FilmDramaActor> wait4saveActors = CollUtil.newArrayList();
        actors.forEach(actor -> {
            FilmDramaActor wxActor = BeanUtil.copyProperties(actor, FilmDramaActor.class);
            wxActor.setForeignKey(entity.getId());
            wait4saveActors.add(wxActor);
        });
        filmDramaActorMapper.selfSaveBatch(wait4saveActors);

        // 保存剧集信息
        QueryWrapper<FilmVideo> wrapper = new QueryWrapper<>();
        wrapper.eq("belong_id", baseFilm.getId());
        List<FilmVideo> videos = videoMapper.selectList(wrapper);
        List<FilmDramaSeries> wait4save = CollUtil.newArrayList();

        Date now = new Date();
//        LoginUser currentUser = ObtainUserUtils.getUser();
        videos.forEach(item -> {
            FilmDramaSeries series = new FilmDramaSeries();
            series.setName(item.getVideoName());
            series.setVideoUrl(item.getLink());
            series.setCover(item.getPoster());
            series.setSize(item.getSize());
            series.setForeignKey(entity.getId());
            series.setDramaSeries(item.getDramaSeries());
            series.setPrice(BigDecimal.ZERO);
            series.setDramaStatus(DramaStatusConstant.DRAMA_STATUS_1);
            series.setUploadStatus(DramaStatusConstant.DRAMA_STATUS_0);
            series.setAuditingStatus(DramaStatusConstant.AUDITING_STATUS_0);
            series.setPlayUnreal(0);
            series.setLikeUnreal(0);
            series.setCollectUnreal(0);
            series.setTransmitUnreal(0);
            series.setTotalEpisodes(baseFilm.getTotal());
            series.setPlaySecond(0);
            series.setLikeSecond(0);
            series.setCollectSecond(0);
            series.setDramaName(baseFilm.getBaseVideoName());
            series.setProducerName(baseFilm.getProductionOrganisation());
            series.setUnlockFreeEnd(3);
            series.setUnlockNumber(1);
            series.setUnlockStatus(1);
            series.setUnlockMode("2");
            series.setDelFlag(CommonConstant.DEL_FLAG_0);
            series.setVideoId(item.getId());
            series.setCreateTime(now);
            series.setSysOrgCode(ObtainUserUtils.getUser().getOrgCode());
            wait4save.add(series);
        });
        if (CollUtil.isNotEmpty(wait4save)) {
            filmDramaSeriesMapper.selfSaveBatch(wait4save);
        }
    }

    @Override
    public List<FilmDramaVo> listFilmDrama(FilmDramaVo filmDrama) {
        if (oConvertUtils.isNotEmpty(filmDrama.getDramaClassify())) {
            List<String> stringList = Arrays.asList(filmDrama.getDramaClassify().split(","));
            filmDrama.setDramaClassifyList(stringList);
        }
        /*String sysOrgCode = filmDrama.getSysOrgCode();
        if (StrUtil.isNotBlank(sysOrgCode)) {
            if (ObtainUserUtils.getUser() != null) {
                filmDrama.setSysOrgCode(ObtainUserUtils.getUser().getOrgCode());
            }
        }*/
        filmDrama.setSysOrgCode(ObtainUserUtils.getUser().getOrgCode());
        List<FilmDramaVo> filmDramas = filmDramaMapper.listFilmDrama(filmDrama);
        if (filmDramas.size() > 0) {
            // 获取剧目对应的剧集播放、收藏、点赞、转发真实次数 播放、收藏、点赞、转发虚拟次数和
            for (FilmDramaVo drama : filmDramas) {
                DramaSeriesSecondVo dramaSeriesSecondVo = filmDramaSeriesSecondService.selectSon(drama.getDramaId());
                if (ObjectUtil.isNotNull(dramaSeriesSecondVo)) {
                    drama.setPlayUnreal(ObjectUtil.isNotNull(dramaSeriesSecondVo.getPlayUnrealSum()) ? dramaSeriesSecondVo.getPlayUnrealSum() : 0);
                    drama.setPlaySecond(ObjectUtil.isNotNull(dramaSeriesSecondVo.getPlaySecondSum()) ? dramaSeriesSecondVo.getPlaySecondSum() : 0);
                    drama.setLikeUnreal(ObjectUtil.isNotNull(dramaSeriesSecondVo.getLikeUnrealSum()) ? dramaSeriesSecondVo.getLikeUnrealSum() : 0);
                    drama.setLikeSecond(ObjectUtil.isNotNull(dramaSeriesSecondVo.getLikeSecondSum()) ? dramaSeriesSecondVo.getLikeSecondSum() : 0);
                    drama.setCollectUnreal(ObjectUtil.isNotNull(dramaSeriesSecondVo.getCollectUnrealSum()) ? dramaSeriesSecondVo.getCollectUnrealSum() : 0);
                    drama.setCollectSecond(ObjectUtil.isNotNull(dramaSeriesSecondVo.getCollectSecondSum()) ? dramaSeriesSecondVo.getCollectSecondSum() : 0);
                    drama.setTransmitSecond(ObjectUtil.isNotNull(dramaSeriesSecondVo.getTransmitSecondSum()) ? dramaSeriesSecondVo.getTransmitSecondSum() : 0);
                }
            }
        }
        return filmDramas;
    }

    @Override
    public List<FilmDramaVo> listFilmDramaNew(Integer pageNo, Integer pageSize, FilmDramaVo filmDrama) {
        QueryWrapper<FilmDrama> wrapper = new QueryWrapper<>();
        LoginUser user = ObtainUserUtils.getUser();
        wrapper.likeRight("sys_org_code", user.getOrgCode());
        wrapper.eq("del_flag", CommonConstant.DEL_FLAG_0);
        wrapper.likeRight(StrUtil.isNotBlank(filmDrama.getDramaName()), "drama_name", filmDrama.getDramaName());
        wrapper.likeRight(StrUtil.isNotBlank(filmDrama.getProducerName()), "producer_name", filmDrama.getProducerName());
        Page<FilmDrama> pageData = filmDramaMapper.selectPage(Page.of(pageNo, pageSize), wrapper);


        /*pageData.getRecords().forEach(drama->{
            DramaSeriesSecondVo dramaSeriesSecondVo = filmDramaSeriesSecondService.selectSon(drama.getId());
            drama.setPlayUnreal(dramaSeriesSecondVo.getPlayUnrealSum());
            drama.setPlaySecond(dramaSeriesSecondVo.getPlaySecondSum());
            drama.setLikeUnreal(dramaSeriesSecondVo.getLikeUnrealSum());
            drama.setLikeSecond(dramaSeriesSecondVo.getLikeSecondSum());
            drama.setCollectUnreal(dramaSeriesSecondVo.getCollectUnrealSum());
            drama.setCollectSecond(dramaSeriesSecondVo.getCollectSecondSum());
            drama.setTransmitSecond(dramaSeriesSecondVo.getTransmitSecondSum());
        });*/
        return null;
    }

    @Override
    public List<FilmDramaSyncInfoVo> getAllCanSyncDrama() {
        List<FilmDramaSyncInfoVo> result = new ArrayList<>();

        QueryWrapper<FilmDrama> wrapper = new QueryWrapper<>();
        LoginUser user = ObtainUserUtils.getUser();
        wrapper.eq("sys_org_code", user.getOrgCode());
        wrapper.eq("del_flag", CommonConstant.DEL_FLAG_0);
        List<FilmDrama> records = filmDramaMapper.selectList(wrapper);
        records.forEach(item -> {
            QueryWrapper<FilmDramaSeries> wrapper1 = new QueryWrapper<>();
            wrapper1.eq("foreign_key", item.getId());
            List<FilmDramaSeries> series = filmDramaSeriesMapper.selectList(wrapper1);
            long syncCount = series.stream().filter(x -> ObjectUtil.isNotNull(x.getUploadStatus()) && !x.getUploadStatus().equals("0")).count();
            FilmDramaSyncInfoVo data = BeanUtil.copyProperties(item, FilmDramaSyncInfoVo.class);
            data.setSyncCount(syncCount);
            data.setUnSyncCount(series.size() - syncCount);
            result.add(data);
        });
        return result;
    }

    @Override
    public List<FilmDramaVo> wxFilmDramaList(FilmDramaVo filmDrama) {

        if (oConvertUtils.isNotEmpty(filmDrama.getDramaClassify())) {
            List<String> stringList = Arrays.asList(filmDrama.getDramaClassify().split(","));
            filmDrama.setDramaClassifyList(stringList);
        }
        if (oConvertUtils.isNotEmpty(filmDrama.getDramaSign())) {
            List<String> stringList = Arrays.asList(filmDrama.getDramaSign().split(","));
            filmDrama.setDramaSignList(stringList);
        }
        List<FilmDramaVo> filmDramas = filmDramaMapper.listFilmDrama(filmDrama);
        if (filmDramas.size() > 0) {
            // 获取剧目对应的剧集播放次数和
            for (FilmDramaVo drama : filmDramas) {
                drama.setTotalPlay(getPlayTotal(drama.getDramaId()));
            }
        }
        return filmDramas;
    }


    @Override
    public Page<FilmDramaSeries4AppVo> handpickList(Integer pageNo, Integer pageSize, String sysOrgCode) {
        Page<FilmDramaSeries4AppVo> data = filmDramaMapper.handpickList(Page.of(pageNo, pageSize), sysOrgCode);

        Map<String, List<String>> appIdAndSecMap = new HashMap<>();

        data.getRecords().forEach(item -> {
            getHandpickList(item);
            List<String> idAndSec = appIdAndSecMap.get(item.getSysOrgCode());
            if (CollUtil.isEmpty(idAndSec)) {
                idAndSec = appIdAndSecretUtil.getAppIdAndSecret(item.getSysOrgCode());
                appIdAndSecMap.put(item.getSysOrgCode(), idAndSec);
            }
            MeiziPlayLinkVo vo = WeChatClient.getMediaLink(idAndSec.get(0), idAndSec.get(1), Long.valueOf(item.getMediaId()), String.format("%s%s", item.getTenantId(), item.getSysOrgCode()), null);
            item.setPlayLink(vo.getMp4Url());
        });
        return data;
    }

    private void getHandpickList(FilmDramaSeries4AppVo item) {

        Integer collectCount = item.getCollectUnreal() + item.getCollectSecond();
        Integer likeCount = item.getLikeUnreal() + item.getLikeSecond();
        Integer playCount = item.getPlayUnreal() + item.getPlaySecond();
        Integer transmitCount = item.getTransmitUnreal() + item.getTransmitSecond();

        String cCount = Double.valueOf(collectCount) > 10000 ?
                NumberUtil.decimalFormat("0.00", Double.valueOf(collectCount) / 10000) + "万" : String.valueOf(collectCount);
        String lCount = Double.valueOf(likeCount) > 10000 ?
                NumberUtil.decimalFormat("0.00", Double.valueOf(likeCount) / 10000) + "万" : String.valueOf(likeCount);
        String pCount = Double.valueOf(playCount) > 10000 ?
                NumberUtil.decimalFormat("0.00", Double.valueOf(playCount) / 10000) + "万" : String.valueOf(playCount);
        String tCount = Double.valueOf(transmitCount) > 10000 ?
                NumberUtil.decimalFormat("0.00", Double.valueOf(transmitCount) / 10000) + "万" : String.valueOf(transmitCount);

        item.setPlayCount(pCount);
        item.setCollectCount(cCount);
        item.setLikeCount(lCount);
        item.setTransMitCount(tCount);
    }

    @Override
    public Page<FilmDramaSeries4AppVo> handpickListApp(Integer pageNo, Integer pageSize, String sysOrgCode) {
        Page<FilmDramaSeries4AppVo> data = filmDramaMapper.handpickList(Page.of(pageNo, pageSize), sysOrgCode);
        data.getRecords().forEach(this::getHandpickList);
        return data;
    }


    @Override
    public String getPlayTotal(String dramaId) {
        String totalPlay = null;
        DramaSeriesSecondVo dramaSeriesSecondVo = filmDramaSeriesSecondService.selectTotal(dramaId);
        if (ObjectUtil.isNotNull(dramaSeriesSecondVo)) {
            totalPlay = getTotal(dramaSeriesSecondVo.getPlayTotal());
        }
        return totalPlay;
    }

    // 播放、收藏、点赞、转发总量转换
    private String getTotal(Integer t1) {
        String total = "";//总量
        if (t1 >= DramaStatusConstant.PLAYBACK_VOLUME) {
            //小于1万时显示具体的总量，大于等于1万时单位万，保留小数点后一位，四舍五入
            BigDecimal divide = BigDecimalCalculateUtils.divide(new BigDecimal(t1), new BigDecimal(DramaStatusConstant.PLAYBACK_VOLUME), 1);
            total = divide + "万";
        } else {
            total = t1.toString();
        }
        return total;
    }

    @Override
    public void submitApproval(FilmDrama filmDrama) {
        List<FilmDramaSeries> filmDramaSeriesList = filmDramaSeriesService.selectByMainId(filmDrama.getId());
        // 判断是否已经上传剧集 没有剧集无法审核
        if (filmDramaSeriesList.size() > 0) {
            submitApprovalUpdate(filmDrama, filmDramaSeriesList);
        } else {
            throw new RuntimeException("剧目剧集不存在，请检查是否上传了剧集!");
        }
    }

    @Override
    @Transactional
    public void synchronousFromMeizi() {
        String orgCode = ObtainUserUtils.getUser().getOrgCode();
        log.info("开始执行同步剧目操作，同步组织:{}", orgCode);
        List<String> res = Optional.ofNullable(appIdAndSecretUtil.getAppIdAndSecret(orgCode))
                .orElseThrow(() -> new JeecgBootException("获取用户组织门牌失败"));
        String appId = res.get(0);
        String appSecret = res.get(1);
        // 查询媒资库中已提审的剧目信息
        List<MeiziArraignDramaInfoVo> records = WeChatClient.mediaDramaList(appId, appSecret, 0);
        if (CollUtil.isEmpty(records)) {
            log.info("剧目信息:{}", records);
            throw new JeecgBootException("当前没有可同步数据");
        }
        // 只同步状态为可播放的
        records = records.stream().filter(item -> item.getStatus().equals(0))
                .collect(Collectors.toList());
        if (CollUtil.isEmpty(records)) {
            log.info("剧目信息:{}", records);
            throw new JeecgBootException("当前没有剧目通过审核，不可同步");
        }
        // 查询我们库中的剧目信息
        QueryWrapper<FilmDrama> wrapper = new QueryWrapper<>();
        wrapper.eq("sys_org_code", orgCode);
        List<FilmDrama> datas = filmDramaMapper.selectList(wrapper);
        // 比对，如果剧目名称和制作商相同，则视为同一部剧不处理，如果不同则需要同步
        Map<String, List<FilmDrama>> dataMap = datas.stream().collect(Collectors.groupingBy(FilmDrama::getDramaName));
        List<MeiziArraignDramaInfoVo> wait4sync = new ArrayList<>();
        records.forEach(item -> {
            List<FilmDrama> tmp = dataMap.get(item.getName());
            if (CollUtil.isNotEmpty(tmp)) {
                Optional<FilmDrama> opt = tmp.stream().filter(x -> x.getProducerName().equals(item.getProducer()))
                        .findAny();
                if (opt.isPresent()) {
                    return;
                }
            }
            wait4sync.add(item);
        });
        // 开始同步
        if (CollUtil.isNotEmpty(wait4sync)) {
            this.synchronousFromMeiziExecute(wait4sync, appId, appSecret);
        }
    }

    @Override
    public void mediaDramaArraign(String localDramaId) throws Exception {
        commonService.addLog("开始执行剧目提审" + localDramaId, CommonConstant.OPERATE_TYPE_3, null);
        Optional.ofNullable(localDramaId).orElseThrow(() -> new JeecgBootException("请指定需要提审的剧目"));
        // 剧目基本信息
        FilmDrama drama = Optional.ofNullable(filmDramaMapper.selectById(localDramaId))
                .orElseThrow(() -> new JeecgBootException("未找到指定剧目信息"));
        // 演员信息
        QueryWrapper<FilmDramaActor> actorQueryWrapper = new QueryWrapper<>();
        actorQueryWrapper.eq("foreign_key", drama.getId());
        List<FilmDramaActor> actors = filmDramaActorMapper.selectList(actorQueryWrapper);
        if (CollUtil.isEmpty(actors) || actors.size() < 2) {
            commonService.addLog("提审剧目异常，演员信息错误：" + localDramaId, CommonConstant.OPERATE_TYPE_3, null);
            throw new JeecgBootException("当前剧目演员信息异常，需要填写2-5位演员信息");
        }
        // 剧集信息
        QueryWrapper<FilmDramaSeries> wrapper = new QueryWrapper<>();
        wrapper.eq("foreign_key", drama.getId());
        wrapper.eq("del_flag", CommonConstant.DEL_FLAG_0);
        wrapper.in("drama_status", Arrays.asList(DramaStatusConstant.DRAMA_STATUS_1, DramaStatusConstant.DRAMA_STATUS_0));
        List<FilmDramaSeries> series = filmDramaSeriesMapper.selectList(wrapper);
        if (series.size() != drama.getTotalEpisodes()) {
            commonService.addLog("提审剧目异常，总集数不同：" + drama.getTotalEpisodes() + "," + series.size(), CommonConstant.OPERATE_TYPE_3, null);
            throw new JeecgBootException("剧目总集数与实际剧集数不相同，请检查处理后重新操作");
        }
        boolean unSync = series.stream().anyMatch(item -> ObjectUtil.isNull(item.getMediaId()));
        if (unSync) {
            throw new JeecgBootException("当前还有未同步的剧集，请先到剧集列表进行同步");
        }
        List<Integer> seriesMediaIds = series.stream().map(FilmDramaSeries::getMediaId).filter(ObjectUtil::isNotNull).collect(Collectors.toList());

        List<String> idAndSecret = appIdAndSecretUtil.getAppIdAndSecret(ObtainUserUtils.getUser().getOrgCode());
        // 检查参数
        this.checkArraignParams(drama, seriesMediaIds);
        // 构建参数
        JSONObject reqData = this.buildArraignRequestData(idAndSecret.get(0), idAndSecret.get(1), drama, null, seriesMediaIds, actors);
        // 提交审核
        JSONObject response = WeChatClient.mediaDramaArraign(idAndSecret.get(0), idAndSecret.get(1), reqData);
        commonService.addLog("审批结果：" + response, CommonConstant.OPERATE_TYPE_3, null);
        if (ObjectUtil.isNull(response.getInt("drama_id"))) {
            String err = response.getStr("errmsg");
            drama.setErrorMsg(err);
            commonService.addLog("提审异常：" + localDramaId + "，错误信息:" + err, CommonConstant.OPERATE_TYPE_3, null);
        }
        drama.setDramaId(response.getStr("drama_id"));
        drama.setAuditingStatus(DramaSeriesStatusSyncEnum.ON_GOING.getValue());
        updateById(drama);

        filmDramaSeriesMapper.updateFilmDramaIdAfterAss(drama.getBaseFilmId(), drama.getDramaId());

        redisUtil.set(RedisKeyConstant.AUDIT_TASK_ID + ":" + drama.getDramaId(), String.format("%s:%s:%s", idAndSecret.get(0),
                idAndSecret.get(1), ObtainUserUtils.getLoginTenantId()));
    }

    @Override
    public void mediaDramaArraignAgain(String localDramaId) throws Exception {
        List<String> idAndSec = appIdAndSecretUtil.getAppIdAndSecret(ObtainUserUtils.getUser().getOrgCode());
        Optional.ofNullable(localDramaId).orElseThrow(() -> new JeecgBootException("请指定提审剧目"));
        FilmDrama filmDrama = Optional.ofNullable(filmDramaMapper.selectById(localDramaId))
                .orElseThrow(() -> new JeecgBootException("未找到指定剧目"));
        if (ObjectUtil.isNull(filmDrama.getDramaId()) || !filmDrama.getAuditingStatus().equals(DramaStatusConstant.AUDITING_STATUS_2)) {
            throw new JeecgBootException("需要审核通过才可执行该操作");
        }
        // 检查剧集信息
        QueryWrapper<FilmDramaSeries> wrapper = new QueryWrapper<>();
        wrapper.eq("foreign_key", filmDrama.getId());
        wrapper.eq("del_flag", CommonConstant.DEL_FLAG_0);
        wrapper.in("drama_status", Arrays.asList(DramaStatusConstant.DRAMA_STATUS_1, DramaStatusConstant.DRAMA_STATUS_0));
        List<FilmDramaSeries> series = filmDramaSeriesMapper.selectList(wrapper);
        if (series.size() != filmDrama.getTotalEpisodes()) {
            commonService.addLog("提审剧目异常，总集数不同：" + filmDrama.getTotalEpisodes() + "," + series.size(), CommonConstant.OPERATE_TYPE_3, null);
            throw new JeecgBootException("剧目总集数与实际剧集数不相同，请检查处理后重新操作");
        }
        boolean unSync = series.stream().anyMatch(item -> ObjectUtil.isNull(item.getMediaId()));
        if (unSync) {
            throw new JeecgBootException("当前还有未同步的剧集，请先到剧集列表进行同步");
        }

        String appid = idAndSec.get(0);
        String appSecret = idAndSec.get(1);
        JSONObject reqData = new JSONObject();
        reqData.putOpt("drama_id", filmDrama.getDramaId());
        reqData.putOpt("description", filmDrama.getDramaDescribe());
        reqData.putOpt("recommendations", filmDrama.getRecommendationLanguage());
        reqData.putOpt("qualification_type", filmDrama.getQualificationsCategory());
        if (filmDrama.getQualificationsCategory().equals("1")) {
            // 发行许可
            String licensePhoto = filmDrama.getIssuanceLicensePhoto();
            String licensePhotoFileName = CollUtil.getLast(Arrays.asList(licensePhoto.split("/")));
            String licensePhotoFMaterialId = WeChatClient.materialUpload(appid, appSecret, licensePhoto, licensePhotoFileName, null);
            reqData.putOpt("qualification_certificate_material_id", licensePhotoFMaterialId);
            // 发行许可证号
            reqData.putOpt("registration_number", filmDrama.getIssuanceLicense());
        } else {
            // 制作成本
            String costLetter = filmDrama.getCostCommitmentLetter();
            String costLetterFileName = CollUtil.getLast(Arrays.asList(costLetter.split("/")));
            String costLetterMaterialId = WeChatClient.materialUpload(appid, appSecret, costLetter, costLetterFileName, null);
            reqData.putOpt("cost_commitment_letter_material_id", costLetterMaterialId);
            reqData.putOpt("cost_of_production", filmDrama.getCostOfProduction());
        }

        // 装配推广海报
        String promotionPoster = filmDrama.getPromotionPoster();
        String promotionFileName = CollUtil.getLast(Arrays.asList(promotionPoster.split("/")));
        String promotionFMaterialId = WeChatClient.materialUpload(appid, appSecret, promotionPoster, promotionFileName, null);
        reqData.putOpt("promotion_poster_material_id", promotionFMaterialId);
        // 装配海报
        String posterUrl = filmDrama.getDramaPoster();
        String fileName = CollUtil.getLast(Arrays.asList(posterUrl.split("/")));
        String posterMaterialId = WeChatClient.materialUpload(appid, appSecret, posterUrl, fileName, null);
        reqData.putOpt("cover_material_id", posterMaterialId);

        // 装配演员
        LambdaQueryWrapper<FilmDramaActor> actorLambdaQueryWrapper = new LambdaQueryWrapper<>();
        actorLambdaQueryWrapper.eq(FilmDramaActor::getForeignKey, filmDrama.getId());
        List<FilmDramaActor> actors = filmDramaActorMapper.selectList(actorLambdaQueryWrapper);
        List<MeiziDramaActorVo> meiziActor = new ArrayList<>();
        actors.forEach(actor -> {
            MeiziDramaActorVo vo = new MeiziDramaActorVo();
            vo.setName(actor.getActorName());
            vo.setProfile(actor.getActorIntroduce());
            vo.setRole(actor.getActorRole());
            String actorFileName = CollUtil.getLast(Arrays.asList(actor.getActorAvatar().split("/")));
            try {
                String materialId = WeChatClient.materialUpload(appid, appSecret, actor.getActorAvatar(), actorFileName, null);
                vo.setPhotoMaterialId(materialId);
            } catch (Exception e) {
                e.printStackTrace();
            }
            meiziActor.add(vo);
        });
        if (CollUtil.isNotEmpty(meiziActor)) {
            JSONArray actorArr = JSONUtil.parseArray(meiziActor);
            JSONObject actorObj = new JSONObject();
            actorObj.putOpt("actor", actorArr);
            reqData.putOpt("actor_list", actorObj);
        }

        // 更新剧目库信息
        WeChatClient.mediaDramaInfoEdit(idAndSec.get(0), idAndSec.get(1), reqData);
        filmDrama.setAuditingStatus(DramaStatusConstant.AUDITING_STATUS_1);
        filmDramaMapper.updateById(filmDrama);

        // 制作缓存键以便回调
        redisUtil.sSet(RedisKeyConstant.AUDIT_TASK_ID + ":" + filmDrama.getDramaId(),
                String.format("%s:%s:%s", appid, appSecret, ObtainUserUtils.getLoginTenantId()));
    }

    private JSONObject buildArraignRequestData(String appid, String appSecret, FilmDrama drama,
                                               Integer expedited, List<Integer> seriesMediaIds, List<FilmDramaActor> actors) throws Exception {
        // 请求参数体
        JSONObject reqData = new JSONObject();


        // 临时素材ID，用于剧目海报
        String mainPostMateriaId = WeChatClient.materialUpload(appid, appSecret, drama.getDramaPoster(), drama.getDramaName(), "image");
        // 授权材料
        String licenseMaterialMateriaId = WeChatClient.materialUpload(appid, appSecret, drama.getLicenseMaterial(), drama.getDramaName() + "_license", "image");
        if (StrUtil.isNotBlank(drama.getPromotionPoster())) {
            // 推广海报
            String promotionPosterMateriaId = WeChatClient.materialUpload(appid, appSecret, drama.getPromotionPoster(), drama.getDramaName() + "_promotion", "image");
            reqData.putOpt("promotion_poster_material_id", promotionPosterMateriaId);
        }
        // 发行许可等
        if (drama.getQualificationsCategory().equals("1")) {
            String issuanceLicensePhotorMateriaId = WeChatClient.materialUpload(appid, appSecret, drama.getIssuanceLicensePhoto(), drama.getDramaName() + "_promotion", "image");
            reqData.putOpt("registration_number", drama.getIssuanceLicense());
            reqData.putOpt("qualification_certificate_material_id", issuanceLicensePhotorMateriaId);
        } else if (drama.getQualificationsCategory().equals("2")) {
            if (StrUtil.isBlank(drama.getCostCommitmentLetter())) {
                throw new JeecgBootException("无许可证时，微信审核必须提交成本比例情况报告");
            }
            String costCommitmentLetterMateriaId = WeChatClient.materialUpload(appid, appSecret, drama.getCostCommitmentLetter(), drama.getDramaName() + "_promotion", "image");
            reqData.putOpt("cost_commitment_letter_material_id", costCommitmentLetterMateriaId);
            reqData.putOpt("cost_of_production", drama.getCostOfProduction());
        }
        // 是否加急，1-加急
        if (ObjectUtil.isNotNull(expedited)) {
            reqData.putOpt("expedited", expedited);
        }
        // 装配演员信息
        if (CollUtil.isNotEmpty(actors)) {
            JSONArray array = new JSONArray();
            JSONObject actorObj = new JSONObject();
            actors.forEach(item -> {
                try {
                    String photoMateriaId = WeChatClient.materialUpload(appid, appSecret, item.getActorAvatar(), item.getActorName(), "image");
                    JSONObject obj = new JSONObject();
                    obj.putOpt("name", item.getActorName());
                    obj.putOpt("photo_material_id", photoMateriaId);
                    obj.putOpt("role", item.getActorRole());
                    obj.putOpt("profile", item.getActorIntroduce());
                    array.add(obj);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            });
            actorObj.putOpt("actor", array);
            reqData.putOpt("actor_list", actorObj);
        }
        // 装配其他必填项
        reqData.putOpt("name", drama.getDramaName());
        reqData.putOpt("cover_material_id", mainPostMateriaId);
        reqData.putOpt("producer", drama.getProducerName());
        reqData.putOpt("qualification_type", drama.getQualificationsCategory());
        reqData.putOpt("description", drama.getDramaDescribe());
        reqData.putOpt("recommendations", drama.getRecommendationLanguage());
        reqData.putOpt("promotion_poster_material_id", mainPostMateriaId);
        reqData.putOpt("authorized_material_id", licenseMaterialMateriaId);
        if (ObjectUtil.isNotNull(drama.getDramaId())) {
            // 重新提审时需要更新
            reqData.putOpt("drama_id", drama.getDramaId());
        } else {
            // 初次提审时需要
            reqData.putOpt("media_count", drama.getTotalEpisodes());
            reqData.putOpt("media_id_list", seriesMediaIds);
        }
        return reqData;
    }

    private void checkArraignParams(FilmDrama drama, List<Integer> seriesMediaIds) {
        // 名称检查
        if (StrUtil.isBlank(drama.getDramaName())) {
            throw new JeecgBootException("剧目名称不能为空");
        }
        // 集数检查
        if (ObjectUtil.isNull(drama.getTotalEpisodes()) || drama.getTotalEpisodes() <= 0) {
            throw new JeecgBootException("剧集数量不符合审核要求");
        }
        // 剧集检查
        if (CollUtil.isEmpty(seriesMediaIds) || seriesMediaIds.size() != drama.getTotalEpisodes()) {
            throw new JeecgBootException("剧集数与剧目中剧集数量不符");
        }
        if (StrUtil.isBlank(drama.getDramaDescribe())) {
            throw new JeecgBootException("剧目描述不能为空");
        }
        if (StrUtil.isBlank(drama.getProducerName())) {
            throw new JeecgBootException("剧目制作商不能为空");
        }
        if (StrUtil.isBlank(drama.getDramaPoster())) {
            throw new JeecgBootException("剧目海报不能为空");
        }
        if (StrUtil.isBlank(drama.getLicenseMaterial())) {
            throw new JeecgBootException("剧目授权材料不能为空");
        }
        if (StrUtil.isBlank(drama.getQualificationsCategory())) {
            throw new JeecgBootException("剧目资质不能为空");
        }
    }

    @Override
    public void wexinAuditEventDrama(JSONObject json) {
        if (JSONUtil.isNull(json)) {
            return;
        }
        Integer dramaId = json.getInt("drama_id");
        if (ObjectUtil.isNull(dramaId)) {
            return;
        }
        String redisKey = RedisKeyConstant.AUDIT_TASK_ID + ":" + dramaId;
        Object appIdAndSecret = redisUtil.get(redisKey);
        if (ObjectUtil.isNull(appIdAndSecret)) {
            return;
        }
        String temp = String.valueOf(appIdAndSecret);
        List<String> appIdAndSecretAndTenantId = Arrays.asList(temp.split(":"));
        String appId = appIdAndSecretAndTenantId.get(0);
        String appSecret = appIdAndSecretAndTenantId.get(1);
        String tenantId = appIdAndSecretAndTenantId.get(2);
        TenantContext.setTenant(String.valueOf(tenantId));

        // 查询在库剧目
        LambdaQueryWrapper<FilmDrama> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(FilmDrama::getDramaId, dramaId)
                .eq(FilmDrama::getDelFlag, CommonConstant.DEL_FLAG_0);
        FilmDrama dramaInfo = filmDramaMapper.selectOne(wrapper);

        // 获取剧目信息
        MeiziArraignDramaInfoVo result = WeChatClient.mediaDramaDetail(appId, appSecret, dramaId);
        JSONObject auditDetail = result.getAuditDetail();
        if (auditDetail.getInt("status").equals(3)) {
            dramaInfo.setAuditingStatus(DramaStatusConstant.AUDITING_STATUS_2);
        } else if (auditDetail.getInt("status").equals(2) || auditDetail.getInt("status").equals(4)) {
            dramaInfo.setAuditingStatus(DramaStatusConstant.AUDITING_STATUS_3);
            dramaInfo.setErrorMsg(auditDetail.getStr("reason"));
        }
        filmDramaMapper.updateById(dramaInfo);
        redisUtil.del(redisKey);
    }

    @Override
    public MeiziArraignDramaInfoVo wexinAuditEventDramaTest(Integer dramaId) {

        List<String> idAndSec = appIdAndSecretUtil.getAppIdAndSecret(ObtainUserUtils.getUser().getOrgCode());
        // 查询在库剧目
        LambdaQueryWrapper<FilmDrama> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(FilmDrama::getDramaId, dramaId)
                .eq(FilmDrama::getDelFlag, CommonConstant.DEL_FLAG_0);
        FilmDrama dramaInfo = filmDramaMapper.selectOne(wrapper);

        // 获取剧目信息
        return WeChatClient.mediaDramaDetail(idAndSec.get(0), idAndSec.get(1), dramaId);
    }

    /**
     * 同步媒资审核通过的剧目
     */
    private void synchronousFromMeiziExecute(List<MeiziArraignDramaInfoVo> records, String appid, String appSecret) {
        log.info("有可同步剧目，执行操作:{}", records);
        // 1、同步剧目信息和演员信息
        // 待保存的剧目信息
        List<FilmDrama> wait4save = new ArrayList<>();
        // 待保存的演员信息
        List<FilmDramaActor> wait4SaveActor = new ArrayList<>();
        // 待保存的剧集信息
        List<FilmDramaSeries> wait4saveSeries = new ArrayList<>();
        records.forEach(item -> {
            // 剧目信息
            FilmDrama drama = new FilmDrama();
            String dramaId = IdWorker.getIdStr();
            // 数据库ID
            drama.setId(dramaId);
            // 媒资剧目ID
            drama.setDramaId(item.getDramaId());
            drama.setAuditingStatus(DramaStatusConstant.AUDITING_STATUS_2);
            drama.setDramaStatus(DramaStatusConstant.DRAMA_STATUS_0);
            drama.setDramaDescribe(item.getDescription());
            drama.setDramaName(item.getName());
            drama.setDelFlag(CommonConstant.DEL_FLAG_0);
            drama.setDramaPoster(item.getCoverUrl());
            drama.setPromotionPoster(WeChatClient.getMaterialById(appid, appSecret, item.getPromotionPoster(), uploadPath + "/material/"));
            drama.setRecommendationLanguage(item.getRecommendations());
            drama.setTotalEpisodes(item.getMediaCount());
            drama.setProducerName(item.getProducer());
            drama.setQualificationsCategory("2");
            drama.setIssuanceLicense(item.getProductionLicense());
            wait4save.add(drama);

            // 演员信息
            item.getActorList().forEach(actor -> {
                FilmDramaActor dramaActor = new FilmDramaActor();
                dramaActor.setId(IdWorker.getIdStr());
                dramaActor.setDramaId(drama.getDramaId());
                dramaActor.setForeignKey(drama.getId());
                dramaActor.setActorName(actor.getName());
                dramaActor.setActorRole(actor.getRole());
                dramaActor.setActorIntroduce(actor.getProfile());
                dramaActor.setCreateBy(ObtainUserUtils.getUser().getId());
                dramaActor.setTenantId(ObtainUserUtils.getUser().getLoginTenantId());
                dramaActor.setSysOrgCode(ObtainUserUtils.getUser().getOrgCode());
                dramaActor.setActorAvatar(WeChatClient.getMaterialById(appid, appSecret, actor.getPhotoMaterialId(), uploadPath + "/material/"));
                dramaActor.setDelFlag(CommonConstant.DEL_FLAG_0);
                wait4SaveActor.add(dramaActor);
            });
            // 剧集信息
            List<MeiziInfoVo> dList = WeChatClient.getMeiziList(appid, appSecret, Integer.valueOf(item.getDramaId()), null, null);
            if (CollUtil.isNotEmpty(dList)) {
                dList.forEach(y -> {
                    JSONObject audit = y.getAuditDetail();
                    FilmDramaSeries series = new FilmDramaSeries();
                    series.setForeignKey(drama.getId());
                    series.setFilmDramaId(drama.getDramaId());
                    series.setDramaSeries(drama.getDramaName());
                    series.setTotalEpisodes(drama.getTotalEpisodes());
                    series.setUploadStatus(DramaSeriesStatusSyncEnum.SUCCESS.getValue());
                    String audiStatus = "";
                    if (audit.getInt("status") == 3) {
                        audiStatus = DramaStatusConstant.AUDITING_STATUS_2;
                    } else if (audit.getInt("status") == 2 || audit.getInt("status") == 4) {
                        audiStatus = DramaStatusConstant.AUDITING_STATUS_3;
                    }
                    series.setAuditingStatus(audiStatus);
                    series.setErrorMsg(audit.getStr("reason"));
                    series.setSize(y.getFileSize());
                    series.setCover(y.getCoverUrl());
                    series.setMediaId(Integer.valueOf(y.getMediaId()));
                    series.setName(y.getName());
                    series.setSysOrgCode(ObtainUserUtils.getUser().getOrgCode());
                    series.setMediaId(Integer.valueOf(y.getMediaId()));
                    series.setCreateBy(ObtainUserUtils.getUser().getId());
                    wait4saveSeries.add(series);
                });
            }
        });
        // 保存剧目
        if (CollUtil.isNotEmpty(wait4save)) {
            saveBatch(wait4save);
        }
        // 保存演员
        if (CollUtil.isNotEmpty(wait4SaveActor)) {
            filmDramaActorMapper.selfSaveBatch(wait4SaveActor);
        }
        // 保存剧集
        if (CollUtil.isNotEmpty(wait4saveSeries)) {
            filmDramaSeriesMapper.selfSaveBatch(wait4saveSeries);
        }
        // 2、同步剧集信息

    }

    /**
     * @description: 视频审批通过后修改剧目和剧集的上下架状态
     * @author hy
     * @date 2024/4/30 18:23
     */
    public void submitApprovalUpdate(FilmDrama filmDrama, List<FilmDramaSeries> filmDramaSeriesList) {
        filmDrama.setUpdateTime(new Date());
        filmDrama.setUpdateBy(ObtainUserUtils.getUserName());
        // 审核通过
        if (filmDrama.getAuditingStatus().equals(DramaStatusConstant.AUDITING_STATUS_1)) {

            if (filmDramaSeriesList.size() > 0) {
                // 修改该审核通过的剧目下的剧集
                for (FilmDramaSeries filmDramaSeries : filmDramaSeriesList) {
                    filmDramaSeries.setDramaStatus(DramaStatusConstant.DRAMA_STATUS_1);//把审核通过的剧目剧集修改为上架
                    filmDramaSeries.setUpdateTime(new Date());
                    filmDramaSeries.setUpdateBy(ObtainUserUtils.getUserName());
                    filmDramaSeriesService.updateById(filmDramaSeries);
                }
            }
            filmDrama.setDramaStatus(DramaStatusConstant.DRAMA_STATUS_1);//把审核通过的剧目修改为上架
        }
        filmDramaMapper.updateById(filmDrama);
    }

}
