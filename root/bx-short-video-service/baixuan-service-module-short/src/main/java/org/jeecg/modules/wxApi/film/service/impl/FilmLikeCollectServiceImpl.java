package org.jeecg.modules.wxApi.film.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.jeecg.common.constant.CommonConstant;
import org.jeecg.modules.wxApi.film.entity.FilmLikeCollect;
import org.jeecg.modules.wxApi.film.mapper.FilmLikeCollectMapper;
import org.jeecg.modules.wxApi.film.service.IFilmLikeCollectService;
import org.jeecg.modules.wxApi.vo.ViewHistoryVo;
import org.jeecg.modules.basics.vo.WxDramaSeriesSecondVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.Date;
import java.util.List;

/**
 * @Description: 点赞收藏
 * @Author: jeecg-boot
 * @Date:   2024-05-16
 * @Version: V1.0
 */
@Service
public class FilmLikeCollectServiceImpl extends ServiceImpl<FilmLikeCollectMapper, FilmLikeCollect> implements IFilmLikeCollectService {

    @Autowired
    private FilmLikeCollectMapper filmLikeCollectMapper;

    private static String sysOrgCode = null;
    private static String memberId = null;
    private static String dataId = null;

    /**
     * @description: 点赞、收藏或取消点赞、收藏
     * @author hy
     * @date 2024/5/16 15:40
     */
    @Override
    public void addOrEditLikeCollect(WxDramaSeriesSecondVo wxDramaSeriesSecondVo) {

        FilmLikeCollect filmLikeCollect = new FilmLikeCollect();
        filmLikeCollect.setMemberId(wxDramaSeriesSecondVo.getMemberId());
        filmLikeCollect.setTenantId(wxDramaSeriesSecondVo.getTenantId());
        filmLikeCollect.setSysOrgCode(wxDramaSeriesSecondVo.getSysOrgCode());
        if (wxDramaSeriesSecondVo.getSecondType() == 2) {//点赞
            filmLikeCollect.setDataId(wxDramaSeriesSecondVo.getSeriesId());
            editLikeCollect(filmLikeCollect, wxDramaSeriesSecondVo.getCalculateType(), 1);
        } else {//收藏
            filmLikeCollect.setDataId(wxDramaSeriesSecondVo.getDramaId());
            editLikeCollect(filmLikeCollect, wxDramaSeriesSecondVo.getCalculateType(), 2);
        }


    }

    private void editLikeCollect(FilmLikeCollect filmLikeCollect, Integer calculateType, Integer dataType){

        QueryWrapper<FilmLikeCollect> wrapper = new QueryWrapper<FilmLikeCollect>();
        wrapper.likeRight("sys_org_code", filmLikeCollect.getSysOrgCode())
                .eq("member_id", filmLikeCollect.getMemberId())
                .eq("del_flag", CommonConstant.DEL_FLAG_0)
                .eq("data_id", filmLikeCollect.getDataId());
        FilmLikeCollect likeCollect = filmLikeCollectMapper.selectOne(wrapper);
        if (ObjectUtil.isNotNull(likeCollect) && calculateType == 2) {
            likeCollect.setDelFlag(CommonConstant.DEL_FLAG_1);
            this.updateById(likeCollect);
        } else if (ObjectUtil.isNull(likeCollect) && calculateType == 1){
            filmLikeCollect.setDataType(dataType);
            filmLikeCollect.setCreateTime(new Date());
            filmLikeCollect.setDelFlag(CommonConstant.DEL_FLAG_0);
            this.save(filmLikeCollect);
        }
    }

    @Override
    public List<ViewHistoryVo> filmLikeCollectList(String memberId) {
        return filmLikeCollectMapper.selectLikeCollectByMemberId(memberId);
    }

    @Override
    public void deleteLikeCollect(String ids) {
        String[] idsList = ids.split(",");
        for (String id : idsList) {
            filmLikeCollectMapper.delLikeCollectById(id);
        }
    }

}
