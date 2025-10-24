package org.jeecg.modules.wxApi.film.util;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.jeecg.common.exception.JeecgBootException;
import org.jeecg.common.util.RedisUtil;
import org.jeecg.modules.wxApi.allocat.entity.AllocatProgram;
import org.jeecg.modules.wxApi.allocat.mapper.AllocatProgramMapper;
import org.jeecg.modules.basics.common.constant.RedisKeyConstant;
import org.parboiled.common.ImmutableList;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.List;
import java.util.Optional;

@Component
public class AppIdAndSecretUtil {

    @Resource
    private AllocatProgramMapper allocatProgramMapper;
    @Resource
    private RedisUtil redisUtil;

    /**
     * 获取当前用户的appid和appsecret
     *
     * @param orgCode 组织门牌
     * @return
     */
    public List<String> getAppIdAndSecret(String orgCode) {
        String key = RedisKeyConstant.APPID_SECRET + orgCode;
        Object data = redisUtil.get(key);
        if (ObjectUtil.isNotNull(data)) {
            return CollUtil.toList(String.valueOf(data).split("&"));
        }
        QueryWrapper<AllocatProgram> pWrapper = new QueryWrapper<>();
        pWrapper.eq("sys_org_code", orgCode);
        AllocatProgram param = Optional.ofNullable(allocatProgramMapper.selectOne(pWrapper))
                .orElseThrow(() -> new JeecgBootException("请先配置用户微信小程序信息"));
        String appId = param.getAppId();
        String appSecret = param.getAppSecret();
        if (StrUtil.isBlank(appId) || StrUtil.isBlank(appSecret)) {
            throw new JeecgBootException("用户微信小程序配置信息配置异常，请先检查");
        }
        String value = String.format("%s&%s", appId, appSecret);
        // 缓存并设定过期时间为1天
        redisUtil.set(key, value, 86400);
        return ImmutableList.of(appId, appSecret);
    }
}
