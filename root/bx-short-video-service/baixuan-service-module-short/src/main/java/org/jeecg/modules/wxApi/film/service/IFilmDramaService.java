package org.jeecg.modules.wxApi.film.service;

import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import org.jeecg.modules.basics.common.vo.MeiziArraignDramaInfoVo;
import org.jeecg.modules.wxApi.film.entity.FilmDrama;
import org.jeecg.modules.wxApi.film.vo.FilmDramSubmitVo;
import org.jeecg.modules.wxApi.film.vo.FilmDramaSeries4AppVo;
import org.jeecg.modules.wxApi.film.vo.FilmDramaSyncInfoVo;
import org.jeecg.modules.wxApi.film.vo.FilmDramaVo;

import java.util.List;
import java.util.Map;

/**
 * @Description: 剧目信息
 * @Author: jeecg-boot
 * @Date: 2024-04-30
 * @Version: V1.0
 */
public interface IFilmDramaService extends IService<FilmDrama> {

    /**
     * 添加一对多
     */
    void saveMain(FilmDrama filmDrama);

    FilmDramSubmitVo detail(String id);

    /**
     * 修改一对多
     */
    void updateMain(FilmDrama filmDrama);

    void updateMainNew(FilmDramSubmitVo vo);

    /**
     * 删除一对多
     */
    void delMain(String id);

    /**
     * 批量删除一对多
     */
    void delBatchMain(List<String> idList);

    /**
     * 绑定剧目
     *
     * @param baseFilmId
     */
    void bind(String baseFilmId);

    /*
     * 列表查询
     * */
    List<FilmDramaVo> listFilmDrama(FilmDramaVo filmDrama);

    List<FilmDramaVo> listFilmDramaNew(Integer pageNo, Integer pageSize, FilmDramaVo filmDrama);

    /**
     * 获取所有可同步的剧目
     *
     * @return
     */
    List<FilmDramaSyncInfoVo> getAllCanSyncDrama();

    /*
     * 小程序列表查询
     * */
    List<FilmDramaVo> wxFilmDramaList(FilmDramaVo filmDramaVo);

    /**
     * 精选剧集列表（审核通过剧目的第一集）
     *
     * @param filmDramaVo
     * @return
     */
    Page<FilmDramaSeries4AppVo> handpickList(Integer pageNo, Integer pageSize, String sysOrgCode);

    Page<FilmDramaSeries4AppVo> handpickListApp(Integer pageNo, Integer pageSize, String sysOrgCode);

    String getPlayTotal(String dramaId);

    /*
     * 通过剧目信息id进行提交视频审批
     * */
    void submitApproval(FilmDrama filmDrama);

    /**
     * 同步当前账号下小程序提升通过的剧目到本地
     */
    void synchronousFromMeizi();

    /**
     * 提审腾讯【初审】
     */
    void mediaDramaArraign(String localDramaId) throws Exception;

    /**
     * 提审【二审】
     *
     * @param localDramaId
     * @throws Exception
     */
    void mediaDramaArraignAgain(String localDramaId) throws Exception;

    /**
     * 微信提审通知
     *
     * @param json
     */
    void wexinAuditEventDrama(JSONObject json);

    MeiziArraignDramaInfoVo wexinAuditEventDramaTest(Integer dramaId);
}
