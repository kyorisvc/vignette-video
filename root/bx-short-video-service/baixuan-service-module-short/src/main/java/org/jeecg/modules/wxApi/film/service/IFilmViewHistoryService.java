package org.jeecg.modules.wxApi.film.service;

import org.jeecg.modules.wxApi.film.entity.FilmViewHistory;
import com.baomidou.mybatisplus.extension.service.IService;
import org.jeecg.modules.wxApi.vo.ViewHistoryVo;
import org.jeecg.modules.basics.vo.WxDramaSeriesSecondVo;

import java.util.List;

/**
 * @Description: 观看历史
 * @Author: jeecg-boot
 * @Date:   2024-05-16
 * @Version: V1.0
 */
public interface IFilmViewHistoryService extends IService<FilmViewHistory> {

    void addOrEditViewHistory(WxDramaSeriesSecondVo wxDramaSeriesSecondVo);

    List<ViewHistoryVo> filmViewHistoryList(String memberId);

    void deleteViewHistory(String ids);
}
