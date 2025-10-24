package org.jeecg.modules.wxApi.film.service;

import org.jeecg.modules.wxApi.film.entity.FilmLikeCollect;
import com.baomidou.mybatisplus.extension.service.IService;
import org.jeecg.modules.wxApi.vo.ViewHistoryVo;
import org.jeecg.modules.basics.vo.WxDramaSeriesSecondVo;

import java.util.List;

/**
 * @Description: 点赞收藏
 * @Author: jeecg-boot
 * @Date:   2024-05-16
 * @Version: V1.0
 */
public interface IFilmLikeCollectService extends IService<FilmLikeCollect> {

    void addOrEditLikeCollect(WxDramaSeriesSecondVo wxDramaSeriesSecondVo);

    List<ViewHistoryVo> filmLikeCollectList(String memberId);

    void deleteLikeCollect(String ids);
}
