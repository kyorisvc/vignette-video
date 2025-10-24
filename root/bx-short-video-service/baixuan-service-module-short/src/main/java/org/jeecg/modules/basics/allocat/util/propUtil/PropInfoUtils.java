package org.jeecg.modules.basics.allocat.util.propUtil;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import lombok.extern.slf4j.Slf4j;
import org.jeecg.common.exception.JeecgBootException;
import org.jeecg.common.util.RedisUtil;
import org.jeecg.modules.basics.allocat.entity.AllocatVirtualPayment;
import org.jeecg.modules.basics.common.constant.RedisKeyConstant;
import org.parboiled.common.ImmutableList;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.List;

@Component
@Slf4j
public class PropInfoUtils {

    @Resource
    private RedisUtil redisUtil;

    public List<String> getAppIdAndSecretAndKey(AllocatVirtualPayment param){
        String key = RedisKeyConstant.APPID_SECRET_KEY;
        Object data = redisUtil.get(key);
        if (ObjectUtil.isNotNull(data)) {
            //redisUtil.del(key);
            //getAppIdAndSecretAndKey(param);
            return CollUtil.toList(String.valueOf(data).split("&"));
        }

        String appId = param.getAppId();
        String appSecret = param.getAppSecret();

        String appKey = param.getAppKeySandbox();
        if(param.getEnv().equals(0)){
            appKey = param.getAppKeyFormal();
        }

        if (StrUtil.isBlank(appId) || StrUtil.isBlank(appSecret) || StrUtil.isBlank(appKey)) {
            throw new JeecgBootException("用户用户微信虚拟支付配置信息配置异常，请先检查");
        }
        String value = String.format("%s&%s", appId, appSecret);
        String value1 = String.format("%s&%s", value, appKey);
        // 缓存并设定过期时间为1天
        redisUtil.set(key, value1, 86400);
        return ImmutableList.of(appId, appSecret, appKey);
    }


}
