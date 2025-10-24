package org.jeecg.modules.wxApi.film.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUnit;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.google.common.collect.ImmutableList;
import org.jeecg.common.constant.CommonConstant;
import org.jeecg.common.exception.JeecgBootException;
import org.jeecg.modules.basics.allocat.util.ObtainUserUtils;
import org.jeecg.modules.wxApi.film.util.AppIdAndSecretUtil;
import org.jeecg.modules.basics.common.util.WeChatClient;
import org.jeecg.modules.basics.common.vo.MeiziAuthorizationStatusVo;
import org.jeecg.modules.basics.common.constant.DramaStatusConstant;
import org.jeecg.modules.wxApi.film.entity.FilmDrama;
import org.jeecg.modules.wxApi.film.entity.FilmDramaEmpower;
import org.jeecg.modules.wxApi.film.mapper.FilmDramaEmpowerMapper;
import org.jeecg.modules.wxApi.film.mapper.FilmDramaMapper;
import org.jeecg.modules.wxApi.film.service.IFilmDramaEmpowerService;
import org.jeecg.modules.wxApi.film.vo.FilmDramaEmpowerVo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class FilmDramaEmpowerServiceImpl extends ServiceImpl<FilmDramaEmpowerMapper, FilmDramaEmpower> implements IFilmDramaEmpowerService {


    @Resource
    private FilmDramaEmpowerMapper filmDramaEmpowerMapper;
    @Resource
    private FilmDramaMapper filmDramaMapper;
    @Resource
    private AppIdAndSecretUtil appIdAndSecretUtil;

    @Override
    public List<FilmDrama> dramaOptions() {
        LambdaQueryWrapper<FilmDrama> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(FilmDrama::getDelFlag, CommonConstant.DEL_FLAG_0)
                .eq(FilmDrama::getAuditingStatus, DramaStatusConstant.AUDITING_STATUS_2);
        return filmDramaMapper.selectList(wrapper);
    }

    @Override
    public Page<FilmDramaEmpower> pages(Integer pageNo, Integer pageSize, String dramaName) {
        return filmDramaEmpowerMapper.selectPage(Page.of(pageNo,pageSize),null);
    }

    @Override
    @Transactional
    public void saveOne(FilmDramaEmpowerVo vo) {
        String ids = vo.getDramaId();
        if(StrUtil.isBlank(ids)){
            throw new JeecgBootException("请指定授权对象");
        }
        // 到期时间戳，为0的话则是无限期
        long expireTimestamp = 0L;
        if(StrUtil.isNotBlank(vo.getStartDate())){
            DateTime start = DateUtil.parse(vo.getStartDate());
            DateTime end = DateUtil.parse(vo.getEndDate());
            long days = DateUtil.between(start,end, DateUnit.DAY);
            if(days < 7){
                throw new JeecgBootException("指定日期需要大于七天");
            }
            expireTimestamp = end.getTime() / 1000;
        }
        List<Integer> dramaIds = new ArrayList<>();
        for(String id : ids.split(",")){
            Integer dId = Integer.valueOf(id);
            QueryWrapper<FilmDramaEmpower> wrapper = new QueryWrapper<>();
            wrapper.exists("drama_id",dId);
            boolean eExists = filmDramaEmpowerMapper.exists(wrapper);
            if(eExists){
                continue;
            }
            QueryWrapper<FilmDrama> fWrapper = new QueryWrapper<>();
            fWrapper.exists("drama_id",dId);
            boolean exists = filmDramaMapper.exists(fWrapper);
            if(exists){
                // 已有剧目，无需操作
                continue;
            }
            dramaIds.add(dId);
        }

        List<String> idAndSecret = appIdAndSecretUtil.getAppIdAndSecret(ObtainUserUtils.getUser().getOrgCode());
        List<MeiziAuthorizationStatusVo> res = WeChatClient.mediaDramaAuthorization(idAndSecret.get(0),idAndSecret.get(1),vo.getAppId(),dramaIds,expireTimestamp);
        List<FilmDramaEmpower> wait4save = new ArrayList<>();
        String groutId = IdUtil.fastSimpleUUID();
        Integer tenantId = ObtainUserUtils.getLoginTenantId();
        String sysOrgCode = ObtainUserUtils.getUser().getOrgCode();
        res.forEach(item->{
            FilmDramaEmpower filmDramaEmpower = BeanUtil.copyProperties(vo,FilmDramaEmpower.class);
            filmDramaEmpower.setTenantId(tenantId);
            filmDramaEmpower.setSysOrgCode(sysOrgCode);
            filmDramaEmpower.setGroupId(groutId);
            filmDramaEmpower.setDramaId(item.getDramaId());
            filmDramaEmpower.setStartDate(vo.getStartDate());
            filmDramaEmpower.setEndDate(vo.getEndDate());
            filmDramaEmpower.setCompany(vo.getCompany());
            if(item.getErrcode() != 0){
                filmDramaEmpower.setStatus("2");
                filmDramaEmpower.setErrmsg(item.getErrmsg());
            }else{
                filmDramaEmpower.setStatus("1");
            }
            wait4save.add(filmDramaEmpower);
        });
        saveBatch(wait4save);
    }

    @Override
    public void edit(FilmDramaEmpower filmDramaEmpower) {
        updateById(filmDramaEmpower);
    }

    @Override
    public void cancel(String id) {
        FilmDramaEmpower data = Optional.ofNullable(getById(id)).orElseThrow(()-> new JeecgBootException("未找到指定数据"));
        List<String> idAndSecret = appIdAndSecretUtil.getAppIdAndSecret(ObtainUserUtils.getUser().getOrgCode());
        WeChatClient.mediaDramaUnAuthorization(idAndSecret.get(0),idAndSecret.get(1),data.getAppId(), ImmutableList.of(data.getDramaId()));
        data.setStatus("0");
        updateById(data);
    }

    @Override
    public void deleteById(String id) {
        Optional.ofNullable(id).orElseThrow(()->new JeecgBootException("请指定删除对象"));
        filmDramaEmpowerMapper.deleteById(id);
    }
}
