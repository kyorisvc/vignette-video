package org.jeecg.modules.wxApi.film.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.jeecg.common.constant.CommonConstant;
import org.jeecg.modules.wxApi.film.entity.FilmViewHistory;
import org.jeecg.modules.wxApi.film.mapper.FilmViewHistoryMapper;
import org.jeecg.modules.wxApi.film.service.IFilmViewHistoryService;
import org.jeecg.modules.wxApi.vo.ViewHistoryVo;
import org.jeecg.modules.basics.vo.WxDramaSeriesSecondVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.Date;
import java.util.List;

/**
 * @Description: 观看历史
 * @Author: jeecg-boot
 * @Date: 2024-05-16
 * @Version: V1.0
 */
@Service
public class FilmViewHistoryServiceImpl extends ServiceImpl<FilmViewHistoryMapper, FilmViewHistory> implements IFilmViewHistoryService {


    @Autowired
    private FilmViewHistoryMapper filmViewHistoryMapper;

    /**
     * @description: 新增或修改会员观看历史记录
     * @author hy
     * @date 2024/5/16 15:13
     */
    @Override
    public void addOrEditViewHistory(WxDramaSeriesSecondVo wxDramaSeriesSecondVo) {
        String dramaId = wxDramaSeriesSecondVo.getDramaId();
        String memberId = wxDramaSeriesSecondVo.getMemberId();
        String sysOrgCode = wxDramaSeriesSecondVo.getSysOrgCode();
        Integer tenantId = wxDramaSeriesSecondVo.getTenantId();
        String seriesId = wxDramaSeriesSecondVo.getSeriesId();

        String val = memberId + tenantId + sysOrgCode + dramaId + seriesId;

        FilmViewHistory filmViewHistory = new FilmViewHistory();
        filmViewHistory.setDramaId(dramaId);
        filmViewHistory.setMemberId(memberId);
        filmViewHistory.setSysOrgCode(sysOrgCode);
        filmViewHistory.setTenantId(tenantId);
        FilmViewHistory viewHistory = filmViewHistoryMapper.selectViewHistory(filmViewHistory);
        if (ObjectUtil.isNull(viewHistory)) {
            filmViewHistory.setSeriesId(seriesId);
            filmViewHistory.setCreateTime(new Date());
            filmViewHistory.setDelFlag(CommonConstant.DEL_FLAG_0);
            this.save(filmViewHistory);
        } else {
            viewHistory.setSeriesId(seriesId);
            viewHistory.setUpdateTime(new Date());
            this.updateById(viewHistory);
        }
    }

    @Override
    public void deleteViewHistory(String ids) {
        List<String> idsList = Arrays.asList(ids.split(","));
        for (String id : idsList) {
            filmViewHistoryMapper.delViewHistoryById(id);
        }
    }

    @Override
    public List<ViewHistoryVo> filmViewHistoryList(String memberId) {
        return filmViewHistoryMapper.filmViewHistoryByMemberId(memberId);
    }


}
