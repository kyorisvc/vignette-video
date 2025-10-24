package org.jeecg.modules.wxApi.film.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.jeecg.modules.wxApi.film.entity.FilmDramaSeries;
import org.jeecg.modules.wxApi.film.vo.DramaSeriesVo;
import org.jeecg.modules.wxApi.film.vo.FilmSyncVideoVo;
import org.jeecg.modules.wxApi.film.vo.WxDramaSeriesVo;
import org.jeecg.modules.wxApi.vo.RechargeVo;
import org.springframework.data.repository.query.Param;

import java.util.List;

/**
 * @Description: 剧集管理
 * @Author: jeecg-boot
 * @Date: 2024-04-30
 * @Version: V1.0
 */
public interface FilmDramaSeriesMapper extends BaseMapper<FilmDramaSeries> {

    boolean deleteByMainId(String mainId);

    List<FilmDramaSeries> queryList(FilmDramaSeries filmDramaSeries);


    FilmDramaSeries selectDramaSeriesById(String id);

    void editAuditStatus2WaitBatch(@Param("list") List<Integer> ids);

    void changeStatusAfterCheckTask(@Param("list") List<FilmDramaSeries> list);

    void selfSaveBatch(@Param("list") List<FilmDramaSeries> list);

    void updateAfterMeiziSync(FilmDramaSeries series);

    void updateFilmDramaIdAfterAss(@Param("foreignKey") String foreignKey, @Param("dramaId") String dramaId);

    DramaSeriesVo getPriceByDramaId(@Param("dramaId") String dramaId, @Param("sysOrgCode") String sysOrgCode, @Param("dramaSeries") String dramaSeries);

    WxDramaSeriesVo selectByIdAndMemberId(RechargeVo rechargeVo);

    Page<FilmSyncVideoVo> selectSyncVideoList(Page<FilmSyncVideoVo> page, @Param("sysOrgCode") String sysOrgCode, @Param("baseVideoId") String baseVideoId);

    List<FilmSyncVideoVo> selectSyncVideoListStatistics(@Param("sysOrgCode") String sysOrgCode, @Param("baseVideoId") String baseVideoId);

    void changeUploadStatusByForeignKeyAndVideoId(@Param("foreignKey") String foreignKey,
                                                  @Param("videoId") String videoId,
                                                  @Param("status") String status,
                                                  @Param("total") Integer total,
                                                  @Param("sysOrgCode") String sysOrgCode);
}
