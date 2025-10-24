package org.jeecg.modules.basics.must.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.jeecg.common.exception.JeecgBootException;
import org.jeecg.modules.basics.allocat.util.ObtainUserUtils;
import org.jeecg.modules.basics.must.service.IMustDramaService;
import org.jeecg.modules.basics.publicize.constant.PublicizeConstant;
import org.jeecg.modules.wxApi.film.entity.FilmDrama;
import org.jeecg.modules.wxApi.film.mapper.FilmDramaMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;


@Service
public class MustDramaServiceImpl implements IMustDramaService {

    @Resource
    private FilmDramaMapper filmDramaMapper;


    @Override
    public List<Map<String, String>> drama4options(String platform) {
        Optional.ofNullable(platform).orElseThrow(() -> new JeecgBootException("请指定平台"));
        List<Map<String, String>> result = new ArrayList<>();
        // todo 交付配置：快手和抖音获取剧目选项

        if (StrUtil.equals(String.valueOf(PublicizeConstant.TASK_OWNING_PLATFORM_WX), platform) ||
                StrUtil.equals(String.valueOf(PublicizeConstant.TASK_OWNING_PLATFORM_H5APP), platform)) {
            // 微信和H5、APP
            QueryWrapper<FilmDrama> wrapper = new QueryWrapper<>();
            wrapper.likeRight("sys_org_code", ObtainUserUtils.getUser().getOrgCode());
            wrapper.eq("del_flag", 0);
            wrapper.isNotNull("drama_id");
            wrapper.orderByDesc("create_time");
            List<FilmDrama> data = filmDramaMapper.selectList(wrapper);
            data.forEach(item -> result.add(Map.of("dramaName", item.getDramaName(), "dramaId", item.getDramaId())));
        }

        return result;
    }
}
