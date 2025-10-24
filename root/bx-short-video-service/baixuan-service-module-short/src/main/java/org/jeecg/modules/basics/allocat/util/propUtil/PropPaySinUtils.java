package org.jeecg.modules.basics.allocat.util.propUtil;

import lombok.extern.slf4j.Slf4j;
import org.jeecg.common.util.RedisUtil;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;

@Component
@Slf4j
public class PropPaySinUtils {

    @Resource
    private RedisUtil redisUtil;

    public static RedisUtil redis;

    @PostConstruct
    private void init() {
        redis = this.redisUtil;
    }

    //支付签名
    public static String calcPaySig(String uri, String postBody, String appKey) {
        log.info("开始获取虚拟支付calcPaySig");
        String needSignMsg = uri + "&" + postBody;
        return getMac(needSignMsg, appKey);
    }

    public static String getMac(String msg, String key) {
        StringBuilder hexString = new StringBuilder();
        try {
            Mac sha256Hmac = Mac.getInstance("HmacSHA256");
            SecretKeySpec secretKey = new SecretKeySpec(key.getBytes(StandardCharsets.UTF_8), "HmacSHA256");
            sha256Hmac.init(secretKey);
            byte[] hmacBytes = sha256Hmac.doFinal(msg.getBytes(StandardCharsets.UTF_8));
            for (byte hmacByte : hmacBytes) {
                hexString.append(Integer.toHexString((hmacByte & 0xFF) | 0x100), 1, 3);
            }
        } catch (NoSuchAlgorithmException | InvalidKeyException e) {
            e.printStackTrace();
        }
        return hexString.toString();
    }

    // 签名密钥算法
    public static String calcSignature(String postBody, String sessionKey) {
        return getMac(postBody, sessionKey);
    }
}
