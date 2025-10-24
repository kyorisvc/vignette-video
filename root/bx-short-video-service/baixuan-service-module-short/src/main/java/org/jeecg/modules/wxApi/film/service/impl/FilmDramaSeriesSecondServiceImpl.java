package org.jeecg.modules.wxApi.film.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.jeecg.common.constant.CommonConstant;
import org.jeecg.common.util.oConvertUtils;
import org.jeecg.modules.wxApi.film.entity.FilmDramaSeries;
import org.jeecg.modules.wxApi.film.entity.FilmDramaSeriesSecond;
import org.jeecg.modules.wxApi.film.mapper.FilmDramaSeriesSecondMapper;
import org.jeecg.modules.wxApi.film.service.IFilmDramaSeriesSecondService;
import org.jeecg.modules.wxApi.film.service.IFilmLikeCollectService;
import org.jeecg.modules.wxApi.film.service.IFilmViewHistoryService;
import org.jeecg.modules.wxApi.film.vo.DramaSeriesSecondVo;
import org.jeecg.modules.basics.vo.WxDramaSeriesSecondVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

/**
 * @Description: 剧集操作
 * @Author: jeecg-boot
 * @Date: 2024-05-10
 * @Version: V1.0
 */
@Service
public class FilmDramaSeriesSecondServiceImpl extends ServiceImpl<FilmDramaSeriesSecondMapper, FilmDramaSeriesSecond> implements IFilmDramaSeriesSecondService {

    @Autowired
    private FilmDramaSeriesSecondMapper filmDramaSeriesSecondMapper;
    @Autowired
    private IFilmViewHistoryService filmViewHistoryService;
    @Autowired
    private IFilmLikeCollectService filmLikeCollectService;


    @Override
    public FilmDramaSeriesSecond selectByDramaIdId(String dramaId) {
        return filmDramaSeriesSecondMapper.selectByDramaIdId(dramaId);
    }

    @Override
    public FilmDramaSeriesSecond selectBySeriesId(String seriesId) {
        return filmDramaSeriesSecondMapper.selectBySeriesId(seriesId);
    }

    @Override
    public DramaSeriesSecondVo selectTotal(String dramaId) {
        DramaSeriesSecondVo dramaSeriesSecondVo = filmDramaSeriesSecondMapper.selectSonTotal(dramaId);
        if (ObjectUtil.isNotNull(dramaSeriesSecondVo)) {
            Integer transmitTotal = filmDramaSeriesSecondMapper.selectTransmitTotal(dramaId).getTransmitTotal();
            dramaSeriesSecondVo.setTransmitTotal(transmitTotal);
        }
        return dramaSeriesSecondVo;
    }

    @Override
    public DramaSeriesSecondVo selectSon(String dramaId) {
        DramaSeriesSecondVo dramaSeriesSecondVo = filmDramaSeriesSecondMapper.selectSon(dramaId);
        if (ObjectUtil.isNotNull(dramaSeriesSecondVo)) {
            FilmDramaSeriesSecond filmDramaSeriesSecond = selectByDramaIdId(dramaId);
            if (ObjectUtil.isNotNull(filmDramaSeriesSecond)) {
                dramaSeriesSecondVo.setTransmitSecondSum(filmDramaSeriesSecond.getTransmitSecond());
            }
        }
        return dramaSeriesSecondVo;
    }

    @Override
    public FilmDramaSeriesSecond filmDramaSeriesSecond(FilmDramaSeries filmDramaSeries, WxDramaSeriesSecondVo wxDramaSeriesSecondVo) {

        String seriesId = filmDramaSeries.getId();
        if (wxDramaSeriesSecondVo.getSecondType() == 3 ) {
            seriesId = wxDramaSeriesSecondVo.getDramaId();
        }

        //查询操作记录信息
        QueryWrapper<FilmDramaSeriesSecond> wrapper = new QueryWrapper<FilmDramaSeriesSecond>();
        wrapper.likeRight("sys_org_code", wxDramaSeriesSecondVo.getSysOrgCode()).eq("series_id", seriesId);
        wxDramaSeriesSecondVo.setSeriesId(filmDramaSeries.getId());
        FilmDramaSeriesSecond filmDramaSeriesSecond = filmDramaSeriesSecondMapper.selectOne(wrapper);

        //没有查询出数据 添加
        if (oConvertUtils.isEmpty(filmDramaSeriesSecond)) {
            filmDramaSeriesSecond = new FilmDramaSeriesSecond();
            filmDramaSeriesSecond.setOperateType(2);
            filmDramaSeriesSecond.setTenantId(wxDramaSeriesSecondVo.getTenantId());
            filmDramaSeriesSecond.setSysOrgCode(wxDramaSeriesSecondVo.getSysOrgCode());
            filmDramaSeriesSecond.setSeriesId(wxDramaSeriesSecondVo.getSeriesId());
            if (wxDramaSeriesSecondVo.getSecondType() == 4) {
                filmDramaSeriesSecond.setTransmitSecond(1);
            } else if (wxDramaSeriesSecondVo.getSecondType() == 1) {
                filmViewHistoryService.addOrEditViewHistory(wxDramaSeriesSecondVo);//添加播放历史记录
                filmDramaSeriesSecond.setPlaySecond(1);
            } else if (wxDramaSeriesSecondVo.getSecondType() == 2) {
                filmLikeCollectService.addOrEditLikeCollect(wxDramaSeriesSecondVo);//添加点赞记录
                filmDramaSeriesSecond.setLikeSecond(1);
            } else if (wxDramaSeriesSecondVo.getSecondType() == 3) {
                filmLikeCollectService.addOrEditLikeCollect(wxDramaSeriesSecondVo);//添加收藏记录
                filmDramaSeriesSecond.setCollectSecond(1);
                filmDramaSeriesSecond.setOperateType(1);
                filmDramaSeriesSecond.setSeriesId(wxDramaSeriesSecondVo.getDramaId());
            }
            filmDramaSeriesSecond.setDelFlag(CommonConstant.DEL_FLAG_0);
            this.save(filmDramaSeriesSecond);
        } else {//修改
            //secondType 操作分类 1播放、2点赞、3收藏、4转
            //calculateType 计算分类 1加、2减
            if (oConvertUtils.isNotEmpty(wxDramaSeriesSecondVo.getCalculateType()) && wxDramaSeriesSecondVo.getCalculateType() == 2) {
                if (wxDramaSeriesSecondVo.getSecondType() == 2) {
                    filmLikeCollectService.addOrEditLikeCollect(wxDramaSeriesSecondVo);//取消点赞记录
                    filmDramaSeriesSecond.setLikeSecond(filmDramaSeriesSecond.getLikeSecond() - 1);
                } else if (wxDramaSeriesSecondVo.getSecondType() == 3) {
                    filmLikeCollectService.addOrEditLikeCollect(wxDramaSeriesSecondVo);//取消收藏记录
                    filmDramaSeriesSecond.setCollectSecond(filmDramaSeriesSecond.getCollectSecond() - 1);
                }
            } else {
                if (wxDramaSeriesSecondVo.getSecondType() == 1) {
                    filmViewHistoryService.addOrEditViewHistory(wxDramaSeriesSecondVo);//修改播放历史记录
                    filmDramaSeriesSecond.setPlaySecond(filmDramaSeriesSecond.getPlaySecond() + 1);
                } else if (wxDramaSeriesSecondVo.getSecondType() == 2) {
                    filmLikeCollectService.addOrEditLikeCollect(wxDramaSeriesSecondVo);//添加点赞记录
                    filmDramaSeriesSecond.setLikeSecond(filmDramaSeriesSecond.getLikeSecond() + 1);
                } else if (wxDramaSeriesSecondVo.getSecondType() == 3) {
                    filmLikeCollectService.addOrEditLikeCollect(wxDramaSeriesSecondVo);//添加收藏记录
                    filmDramaSeriesSecond.setCollectSecond(filmDramaSeriesSecond.getCollectSecond() + 1);
                } else if (wxDramaSeriesSecondVo.getSecondType() == 4) {
                    filmDramaSeriesSecond.setTransmitSecond(filmDramaSeriesSecond.getTransmitSecond() + 1);
                }
            }

            this.updateById(filmDramaSeriesSecond);
        }

        return filmDramaSeriesSecond;
    }


}
