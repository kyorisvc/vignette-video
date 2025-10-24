package org.jeecg.modules.basics.film.service.impl;

import cn.hutool.core.util.ObjectUtil;
import org.jeecg.modules.basics.allocat.util.ObtainUserUtils;
import org.jeecg.modules.basics.film.entity.FilmDlassify;
import org.jeecg.modules.basics.film.mapper.FilmDlassifyMapper;
import org.jeecg.modules.basics.film.service.IFilmDlassifyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;

/**
 * @Description: 影片分类
 * @Author: jeecg-boot
 * @Date: 2024-05-02
 * @Version: V1.0
 */
@Service
public class FilmDlassifyServiceImpl extends ServiceImpl<FilmDlassifyMapper, FilmDlassify> implements IFilmDlassifyService {

    @Autowired
    private FilmDlassifyMapper filmDlassifyMapper;

    @Override
    public List<FilmDlassify> listFilmDlassify(FilmDlassify filmDlassify) {
        if(ObjectUtil.isNotNull(ObtainUserUtils.getUser())){
            filmDlassify.setSysOrgCode(ObtainUserUtils.getUser().getOrgCode());
        }
        return filmDlassifyMapper.listFilmDlassify(filmDlassify);
    }

    @Override
    public void deleteById(String id) {
        filmDlassifyMapper.deleteFilmDlassifyById(id);
    }

    @Override
    public void deleteByIds(List<String> asList) {
        filmDlassifyMapper.deleteFilmDlassifyByIds(asList);
    }
}
