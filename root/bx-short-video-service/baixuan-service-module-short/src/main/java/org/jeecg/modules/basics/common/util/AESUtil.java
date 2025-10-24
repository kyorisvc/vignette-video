package org.jeecg.modules.basics.common.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

public class AESUtil {

    private static final Logger logger = LoggerFactory.getLogger(AESUtil.class);

    /**
     * AES 加解密密钥，请勿擅自修改！！！
     */
    private static final String key = "0000000000000000";


    /**
     * AES 加密 使用AES-128-ECB加密模式
     *
     * @param sSrc 需要加密的字段
     * @param sKey 16 位密钥
     * @return
     * @throws Exception
     */
    public static String enc(String sSrc, String sKey) {
        try {
            if (sKey == null) {
                logger.info("Key为空null");
                return null;
            }
            /** 判断Key是否为16位 */
            if (sKey.length() != 16) {
                logger.info("Key长度不是16位");
                return null;
            }
            byte[] raw = sKey.getBytes(StandardCharsets.UTF_8);
            SecretKeySpec skeySpec = new SecretKeySpec(raw, "AES");
            /** "算法/模式/补码方式" */
            Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
            cipher.init(Cipher.ENCRYPT_MODE, skeySpec);
            byte[] encrypted = cipher.doFinal(sSrc.getBytes(StandardCharsets.UTF_8));
            /** 此处使用BASE64做转码功能，同时能起到2次加密的作用。 */
            return Base64.getEncoder().encodeToString(encrypted);
//            return new Base64().encodeToString(encrypted);
        } catch (Exception e) {
            logger.info(sSrc + " AES加密异常！");
            e.printStackTrace();
            return null;
        }
    }

    public static String encrypt(String content, String mKey) {
        return enc(content, mKey);
    }

    /**
     * AES 解密 使用AES-128-ECB加密模式
     *
     * @param sSrc 需要解密的字段
     * @param sKey 16 位密钥
     * @return
     * @throws Exception
     */
    public static String dec(String sSrc, String sKey) {
        try {
            // 判断Key是否正确
            if (sKey == null) {
                logger.info("Key为空null");
                return null;
            }
            // 判断Key是否为16位
            if (sKey.length() != 16) {
                logger.info("Key长度不是16位");
                return null;
            }
            byte[] raw = sKey.getBytes(StandardCharsets.UTF_8);
            SecretKeySpec skeySpec = new SecretKeySpec(raw, "AES");
            Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
            cipher.init(Cipher.DECRYPT_MODE, skeySpec);
            /** 先用base64解密 */
            byte[] encrypted1 = Base64.getDecoder().decode(sSrc);
            try {
                byte[] original = cipher.doFinal(encrypted1);
                return new String(original, StandardCharsets.UTF_8);
            } catch (Exception e) {
                System.out.println(e.toString());
                return null;
            }
        } catch (Exception e) {
            logger.info(sSrc + " AES解密异常！");
            e.printStackTrace();
            return null;
        }
    }


    public static String decrypt(String content, String mKey) {
        return dec(content, mKey);
    }
}
