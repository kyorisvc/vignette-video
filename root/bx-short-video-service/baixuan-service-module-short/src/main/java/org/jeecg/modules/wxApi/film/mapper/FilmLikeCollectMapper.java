package org.jeecg.modules.wxApi.film.mapper;

import java.util.List;

import org.jeecg.modules.wxApi.film.entity.FilmLikeCollect;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.jeecg.modules.wxApi.vo.ViewHistoryVo;

/**
 * @Description: 点赞收藏
 * @Author: jeecg-boot
 * @Date:   2024-05-16
 * @Version: V1.0
 */
public interface FilmLikeCollectMapper extends BaseMapper<FilmLikeCollect> {

    List<FilmLikeCollect> selectLikeCollect(FilmLikeCollect filmLikeCollect);

    void delLikeCollectById(String id);

    List<ViewHistoryVo> selectLikeCollectByMemberId(String memberId);
}
