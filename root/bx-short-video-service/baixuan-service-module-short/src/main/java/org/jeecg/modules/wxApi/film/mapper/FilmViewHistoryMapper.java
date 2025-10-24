package org.jeecg.modules.wxApi.film.mapper;

import java.util.List;

import org.jeecg.modules.wxApi.film.entity.FilmViewHistory;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.jeecg.modules.wxApi.vo.ViewHistoryVo;

/**
 * @Description: 观看历史
 * @Author: jeecg-boot
 * @Date:   2024-05-16
 * @Version: V1.0
 */
public interface FilmViewHistoryMapper extends BaseMapper<FilmViewHistory> {

    FilmViewHistory selectViewHistory(FilmViewHistory filmViewHistory);

    void delViewHistoryById(String id);

    List<ViewHistoryVo> filmViewHistoryByMemberId(String memberId);
}
