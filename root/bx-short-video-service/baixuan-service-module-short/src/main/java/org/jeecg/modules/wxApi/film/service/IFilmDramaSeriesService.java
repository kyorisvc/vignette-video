package org.jeecg.modules.wxApi.film.service;

import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import org.jeecg.modules.basics.film.vo.FilmVideoVo;
import org.jeecg.modules.wxApi.film.entity.FilmDramaSeries;
import org.jeecg.modules.wxApi.film.vo.*;
import org.jeecg.modules.wxApi.vo.RechargeVo;

import java.util.List;

/**
 * @Description: 剧集管理
 * @Author: jeecg-boot
 * @Date: 2024-04-30
 * @Version: V1.0
 */
public interface IFilmDramaSeriesService extends IService<FilmDramaSeries> {

    /**
     * 将剧集彻底删除
     *
     * @param id
     */
    void deleteSeriesById(String id);

    List<FilmDramaSeries> selectByMainId(String dramaId);

    Page<FilmDramaSeries> selectByForeignKey(FilmDramaSeriesVo vo, Integer pageNo, Integer pageSize);

    List<FilmDramaSeries> queryList(FilmDramaSeries filmDramaSeries);

    /**
     * 替换已审核通过剧集
     *
     * @param vo
     */
    void replace(FilmDramaSeriesReplaceVo vo);

    /**
     * 替换本地剧集
     *
     * @param vo
     */
    void replaceLocalSeries(FilmDramaSeriesReplaceVo vo);

    /**
     * 提交替换审核
     *
     * @param vo
     */
    void replaceAuditing(FilmReplaceAudtiingVo vo);


    /**
     * 替换审核轮询,定时任务处理
     */
    void replaceAuditingStatusCheck();


    FilmDramaSeries selectDramaSeriesById(String id);

    void uploadVideo(FilmVideoVo vo);

    /**
     * 3.0视频管理
     *
     * @param vo
     */
    void uploadVideoV3_0(FilmWechatMeiziSyncVo vo);

    void appendVideo(FilmVideoVo vo);

    /**
     * 同步媒资接口
     *
     * @param dramaId
     */
    void synchronous2meizi(String dramaId, Integer tenantId, List<FilmDramaSeries> datas);

    /**
     * 根据微信消息事件修改剧集上传状态
     *
     * @param obj
     */
    void changeStatusByWeixinEvent(JSONObject obj);

    /**
     * 启动轮询
     * 检查同步状态，这个需要使用轮询，当前方案是使用的定时任务轮询
     * 这个定时任务时间不能太短，该任务执行起来需要时间
     */
    void checkSynchronousStatus();

    //根据剧目id和剧集集数获取剧集信息
    List<FilmDramaSeries> selectFilmDramaSeries(FilmDramaSeries filmDramaSeries);

    DramaSeriesVo getPriceByDramaId(String dramaId, String sysOrgCode, String dramaSeries);

    WxDramaSeriesVo selectByIdAndMemberId(RechargeVo rechargeVo);

    List<FilmDramaSeries> selectByDramaId(String dramaId);

    /**
     * 微信媒资同步列表
     *
     * @return
     */
    Page<FilmSyncVideoVo> synchronousList(String baseVideoId, Integer pageNo, Integer pageSize);

    FilmSyncVideoStatisticsVo synchronousStatistics(String baseVideoId);
}
