package org.jeecg.modules.basics.common.util;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.SecureUtil;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.google.common.collect.ImmutableMap;
import lombok.extern.slf4j.Slf4j;
import org.jeecg.common.exception.JeecgBootException;
import org.jeecg.common.util.RedisUtil;
import org.jeecg.modules.basics.common.constant.RedisKeyConstant;
import org.jeecg.modules.basics.common.constant.WeChatUrlConstant;
import org.jeecg.modules.basics.common.util.wexin.AesException;
import org.jeecg.modules.basics.common.util.wexin.WXBizMsgCrypt;
import org.jeecg.modules.basics.common.vo.*;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import java.io.File;
import java.util.*;

/**
 * @Title:
 * @author: c_huan
 * @date: 2024/5/19 0019 20:50
 * @Version: 1.0
 * @apiNote: 微信API的各种请求
 */
@Component
@Slf4j
public class WeChatClient {

    @Resource
    private RedisUtil redisUtil;

    public static RedisUtil redis;

    @PostConstruct
    private void init() {
        redis = this.redisUtil;
    }

    private static JSONObject request(String appId, String appSecret, String url, JSONObject body) {
        String accessToken = Optional.ofNullable(getAccessToken(appId, appSecret))
                .orElseThrow(() -> new JeecgBootException("获取查询token失败"));
        String requestUrl = url.replace("ACCESS_TOKEN", accessToken);

        String response = HttpUtil.post(requestUrl, body.toString());
        JSONObject data = JSONUtil.parseObj(response);
        if (ObjectUtil.isNull(data.getInt("errcode")) || !data.getInt("errcode").equals(0)) {
            log.info("请求失败:{}", response);
            if (data.getStr("errmsg").contains("access_token")) {
                redis.del(RedisKeyConstant.ACCESS_TOKEN + appId);
                return request(appId, appSecret, url, body);
            }
            throw new JeecgBootException(data.getStr("errmsg"));
        }
        return data;
    }

    /**
     * 使用wx.login获得的code获取用户openid和session_key
     *
     * @param code
     * @return
     */
    public static ImmutableMap<String, String> getOpenidAndSessionKeyByCode(String code, String appId, String appSecret) {
        String url = WeChatUrlConstant.OPENID_SESSIONKEY_GET_URL;
        String requestUrl = url.replace("APPID", appId)
                .replace("SECRET", appSecret)
                .replace("CODE", code);

        // {"session_key":"85PQZb0sMNIFt89Hd01Y7Q==","openid":"oPwSt658xbPdjeDm4lv30hkwDuC0"}
        String result = HttpUtil.get(requestUrl);
        JSONObject data = JSONUtil.parseObj(result);
        if (ObjectUtil.isNull(data.getStr("openid"))) {
            throw new JeecgBootException(String.valueOf(data));
        }
        String openId = data.getStr("openid");
        String sessionKey = data.getStr("session_key");
        return ImmutableMap.of("openid", openId, "sessionKey", sessionKey);
    }

    /**
     * 获取微信api接口必须的access_token
     *
     * @param appId
     * @param appSecret
     * @return
     */
    public static String getAccessToken(String appId, String appSecret) {
        log.info("开始获取小程序accessToken");
        Object accessToken = redis.get(RedisKeyConstant.ACCESS_TOKEN + appId);
        if (ObjectUtil.isNotNull(accessToken)) {
            return String.valueOf(accessToken);
        }
        String url = WeChatUrlConstant.ACCESS_TOKEN;
        String requestUrl = url.replace("APPID", appId)
                .replace("SECRET", appSecret);
        String result = HttpUtil.get(requestUrl);
        JSONObject data = JSONUtil.parseObj(result);
        if (ObjectUtil.isNull(data.getStr("access_token"))) {
            log.info("获取小程序accessToken失败:" + result);
            throw new JeecgBootException(data.getStr("errmsg"));
        }
        String acToken = data.getStr("access_token");
        if (StrUtil.isNotBlank(acToken)) {
            redis.set(RedisKeyConstant.ACCESS_TOKEN + appId, acToken, 7000);
            return acToken;
        }
        return null;
    }

    /**
     * 网页授权的作用域为snsapi_base获取微信用户信息
     *
     * @param appId
     * @param appSecret
     * @return
     */
    public static JSONObject getAccessTokenAndOpenId(String appId, String appSecret, String code) {
        String url = WeChatUrlConstant.ACCESS_TOKEN_AND_OPENID;
        String requestUrl = url.replace("APPID", appId)
                .replace("SECRET", appSecret)
                .replace("CODE", code);
        String result = HttpUtil.get(requestUrl);
        JSONObject data = JSONUtil.parseObj(result);
        if (ObjectUtil.isNull(data.getStr("access_token"))) {
            log.info("获取小程序accessToken失败:" + result);
            throw new JeecgBootException(data.getStr("errmsg"));
        }
        return data;
    }

    /**
     * 获取媒资列表，媒资列表包含了所有上传到媒资的资源文件，包括审核和未审核的
     *
     * @param appId
     * @param appSecret
     * @param dramaId
     * @param total
     * @param offset
     * @return
     */
    public static List<MeiziInfoVo> getMeiziList(String appId, String appSecret, Integer dramaId, Integer total, Integer offset) {
        log.info("开始获取媒资列表");
        if (ObjectUtil.isNull(total)) {
            total = 0;
        }
        if (ObjectUtil.isNull(offset)) {
            offset = 0;
        }
        JSONObject body = new JSONObject();
        body.putOpt("limit", 100);
        body.putOpt("offset", offset);
        if (ObjectUtil.isNotNull(dramaId)) {
            body.putOpt("drama_id", dramaId);
        }

        JSONObject data = request(appId, appSecret, WeChatUrlConstant.MEIZI_LIST, body);
        List<MeiziInfoVo> datas = data.getBeanList("media_info_list", MeiziInfoVo.class);
        total += datas.size();
        if (total < data.getInt("total_count")) {
            offset += 1;
            datas.addAll(getMeiziList(appId, appSecret, dramaId, total, offset));
        }
        return datas;
    }

    /**
     * 获取剧集播放链接
     * 默认的链接有效期为1小时，如需修改，将代码中的 overtimeLimit 值更改即可，单位是秒
     *
     * @param appId
     * @param appSecret
     * @param mediaId    媒资剧集ID
     * @param operatorId 运营商ID，是当前操作的用户运营商ID
     * @param exper      可选试看时间(秒)，不能超过剧集总时长
     * @return
     */
    public static MeiziPlayLinkVo getMediaLink(String appId, String appSecret,
                                               Long mediaId, String operatorId, Integer exper) {
        log.info("开始获取用户播放链接");
        if (ObjectUtil.isNull(mediaId)) {
            throw new RuntimeException("需要指定播放资源");
        }
        // 请求参数
        JSONObject body = new JSONObject();
        // 链接有效期1小时
        long overtimeLimit = DateUtil.currentSeconds() + 7200;
        body.putOpt("media_id", mediaId);
        body.putOpt("t", overtimeLimit);
        // 运营商ID,可以用于统计某部影片在不同运营商下的播放次数
        body.putOpt("us", operatorId);
        if (ObjectUtil.isNotNull(exper)) {
            body.putOpt("exper", exper);
        }

        JSONObject data = request(appId, appSecret, WeChatUrlConstant.MEDIA_LINK, body);
        return JSONUtil.toBean(data.getJSONObject("media_info"), MeiziPlayLinkVo.class);
    }

    /**
     * 删除媒资资源
     *
     * @param appId
     * @param appSecret
     * @param mediaId
     */
    public static void deleteMedia(String appId, String appSecret, Long mediaId) {
        log.info("开始删除媒资资源");
        if (ObjectUtil.isNull(mediaId)) {
            throw new RuntimeException("需要指定媒资ID");
        }
        // 请求参数
        JSONObject body = new JSONObject();
        body.putOpt("media_id", mediaId);

        request(appId, appSecret, WeChatUrlConstant.MEDIA_DELETE, body);
    }

    /**
     * 使用网络链接调用媒资拉取文件上传接口进行上传，返回一个taskId，由于是异步的所以需要使用这个taskId
     * 进行轮询查看上传是否完成
     *
     * @param appId
     * @param appSecret
     * @param mediaName
     * @param mediaUrl
     * @param coverUrl
     * @param sourceContext
     * @return
     */
    public static Integer uploadMeiziFromUrl(String appId, String appSecret, String mediaName,
                                             String mediaUrl, String coverUrl, String sourceContext) {
        log.info("开始使用网络链接调取拉取上传");
        if (ObjectUtil.isNull(mediaName) || ObjectUtil.isNull(mediaUrl)) {
            throw new RuntimeException(mediaName + "出现异常，需要完善参数:mediaName,mediaUrl");
        }
        // 请求参数
        JSONObject body = new JSONObject();
        body.putOpt("media_name", mediaName);
        body.putOpt("media_url", mediaUrl);
        body.putOpt("cover_url", coverUrl);
        if (StrUtil.isNotBlank(sourceContext)) {
            body.putOpt("source_context", sourceContext);
        }
        // 请求
        JSONObject data = request(appId, appSecret, WeChatUrlConstant.MEDIA_PULL_UPLOAD, body);
        // 这个是任务ID，需要将其作为参数调用查询状态轮询检查是否完成
        return data.getInt("task_id");
    }

    /**
     * @param appId
     * @param appSecret
     * @param taskId
     * @return
     */
    public static JSONObject uploadTaskCheck(String appId, String appSecret, Integer taskId) {
        log.info("开始检查上传任务状态");
        if (ObjectUtil.isNull(taskId)) {
            throw new RuntimeException("需要完善参数:taskId");
        }

        // 请求参数
        JSONObject body = new JSONObject();
        body.putOpt("task_id", taskId);

        JSONObject data = request(appId, appSecret, WeChatUrlConstant.MEDIA_TASK_CHECK, body);

        // 这个是任务ID，需要将其作为参数调用查询状态轮询检查是否完成
        return data.getJSONObject("task_info");

    }


    /**
     * 媒资文件提审
     *
     * @param appId
     * @param appSecret
     * @param reqData
     * @return
     */
    public static JSONObject mediaDramaArraign(String appId, String appSecret, JSONObject reqData) {
        log.info("开始提审剧目：{}", reqData);
        if (ObjectUtil.isNull(reqData)) {
            throw new RuntimeException("需要提供剧目参数");
        }
        String url = WeChatUrlConstant.MEDIA_DRAMA_ARRAIGN;
        return request(appId, appSecret, url, reqData);
    }

    /**
     * 获取已提审的剧目列表，其中可以根据status来判断是否能播放，在同步的时候可以使用该方法
     *
     * @param appId
     * @param appSecret
     * @param offset
     * @return
     */
    public static List<MeiziArraignDramaInfoVo> mediaDramaList(String appId, String appSecret, Integer offset) {
        log.info("开始获取提审剧目列表");
        if (ObjectUtil.isNull(offset)) {
            offset = 0;
        }
        JSONObject body = new JSONObject();
        body.putOpt("offset", offset);
        body.putOpt("limit", 100);

        List<MeiziArraignDramaInfoVo> result = new ArrayList<>();
        JSONObject data = request(appId, appSecret, WeChatUrlConstant.MEDIA_DRAMA_LIST, body);
        JSONArray array = data.getJSONArray("drama_info_list");
        array.forEach(item -> {
            JSONObject baseObj = JSONUtil.parseObj(item);
            JSONObject actorListObj = baseObj.getJSONObject("actor_list");
            JSONArray actors = actorListObj.getJSONArray("actor");
            List<MeiziDramaActorVo> actorsList = new ArrayList<>();
            actors.forEach(a -> {
                JSONObject aj = JSONUtil.parseObj(a);
                actorsList.add(aj.toBean(MeiziDramaActorVo.class));
            });
            MeiziArraignDramaInfoVo d = baseObj.toBean(MeiziArraignDramaInfoVo.class);
            if (CollUtil.isNotEmpty(actorsList)) {
                d.setActorList(actorsList);
            } else {
                d.setActorList(new ArrayList<>());
            }
            result.add(d);
        });

        if (result.size() >= 100) {
            offset += 1;
            List<MeiziArraignDramaInfoVo> circle = mediaDramaList(appId, appSecret, offset);
            result.addAll(circle);
        }
        return result;
    }

    /**
     * 获取已提审的剧目ID详情
     *
     * @param appId
     * @param appSecret
     * @param dramaId
     * @return
     */
    public static MeiziArraignDramaInfoVo mediaDramaDetail(String appId, String appSecret, Integer dramaId) {
        log.info("开始获取剧目详细信息:{}", dramaId);
        if (ObjectUtil.isNull(dramaId)) {
            throw new RuntimeException("需要指定查询剧目ID：dramaId");
        }
        JSONObject body = new JSONObject();
        body.putOpt("drama_id", dramaId);

        JSONObject data = request(appId, appSecret, WeChatUrlConstant.MEDIA_DRAMA_DETAIL, body);
        JSONObject jsonObj = data.getJSONObject("drama_info");
        MeiziArraignDramaInfoVo result = null;
        if (ObjectUtil.isNotNull(jsonObj)) {
            result = jsonObj.toBean(MeiziArraignDramaInfoVo.class);
        }
        return result;
    }

    /**
     * 该接口用来替换多个剧集信息，但是要注意，根据文档，有限制要求：
     * 该接口用于提交剧目替换剧集审核。待审核通过后7天内可使用替换审核通过的剧集接口（replacedramamedia）正式替换剧目中的相应的剧集，
     * 之后可以使用新的media_id播放。如7天内没有使用replacedramamedia进行剧集替换，则之后无法再发起替换。
     * <p>
     * 这个应该是这样理解的：假设当前有一个剧集是审核通过的，那么现在需要替换这个剧集，那就要提交一个新的剧集进行审核。
     * 在审核过程中原来的剧集仍然正常播放，新的剧集也在审核中。
     * 等到新的剧集审核通过之后，才能调用具体的替换审核接口，将原来的剧集变成新的剧集
     * <p>
     * 请求参数
     * {
     * "drama_id": 10001,
     * "replace_media_list": [
     * {
     * "old": 20001,
     * "new": 20021
     * },
     * {
     * "old": 20002,
     * "new": 20022
     * }
     * ]
     * }
     *
     * @param appId
     * @param appSecret
     * @param reqData
     */
    public static void mediaDramaReplaceMedias(String appId, String appSecret, JSONObject reqData) {
        log.info("开始替换剧集审核:{}", reqData);
        if (ObjectUtil.isNull(reqData)) {
            throw new RuntimeException("请完善请求参数");
        }

        request(appId, appSecret, WeChatUrlConstant.MEDIA_DRAMA_REPLACE_BATCH, reqData);
    }

    /**
     * 剧集媒资详情
     *
     * @param appId
     * @param appSecret
     * @param mediaId
     * @return
     */
    public static JSONObject mediaDetail(String appId, String appSecret, String mediaId) {
        if(StrUtil.isBlank(mediaId)){
            return null;
        }
        JSONObject reqData = new JSONObject();
        reqData.putOpt("media_id",mediaId);
        log.info("开始替换剧集审核:{}", reqData);
        if (ObjectUtil.isNull(reqData)) {
            throw new RuntimeException("请完善请求参数");
        }

        JSONObject response = request(appId, appSecret, WeChatUrlConstant.MEIZI_DETAIL, reqData);
        return response.getJSONObject("media_info");
    }

    /**
     * 替换剧集
     * <p>
     * 该接口用于替换剧目审核通过的剧集。替换后可使用新的media_id获取播放链接，替换后旧media_id的播放链接不会马上失效，
     * 并且在7天内依然可以获取播放链接。为避免影响业务，调用该接口成功后，请及时替换获取播放链接时使用的media_id。
     *
     * @param appId
     * @param appSecret
     * @param reqData
     */
    public static void mediaDramaReplaceAfter(String appId, String appSecret, JSONObject reqData) {
        log.info("开始替换剧集:{}", reqData);
        if (ObjectUtil.isNull(reqData)) {
            throw new RuntimeException("请完善请求参数");
        }

        request(appId, appSecret, WeChatUrlConstant.MEDIA_DRAMA_REPLACE_AFTER, reqData);
    }

    /**
     * 剧目基本信息修改
     *
     * @param appId
     * @param appSecret
     * @param vo
     */
    public static void mediaDramaInfoEdit(String appId, String appSecret, MeiziDramaArraignVo vo) {
        log.info("开始初次审核:{}", vo);
        if (ObjectUtil.isNull(vo)) {
            throw new RuntimeException("请完善请求参数");
        }

        JSONObject reqData = JSONUtil.parseObj(vo);
        request(appId, appSecret, WeChatUrlConstant.MEDIA_DRAMA_INFO_EDIT, reqData);
    }

    public static void mediaDramaInfoEdit(String appId, String appSecret, JSONObject reqData) {
        log.info("开始二次审核:{}", reqData);
        if (ObjectUtil.isNull(reqData)) {
            throw new RuntimeException("请完善请求参数");
        }
        request(appId, appSecret, WeChatUrlConstant.MEDIA_DRAMA_INFO_EDIT, reqData);
    }

    /**
     * 剧目授权
     * <p>
     * 授权方与被授权方都需申请【文娱-微短剧】类目;
     * 被授权的剧目必须已经审核通过;
     * 如果指定授权到期时间，授权时长不能小于7天（从当前时间算起）。
     *
     * @param appId
     * @param appSecret
     * @param authorizedAppId 被授权的小程序appid
     * @param dramaIds        需要授权的剧目ID :[100001,100002]
     * @param authExpireDay   授权的天数，不填则永久;填的话不能低于7天
     * @return
     */
    public static List<MeiziAuthorizationStatusVo> mediaDramaAuthorization(String appId, String appSecret,
                                                                           String authorizedAppId, List<Integer> dramaIds,
                                                                           Long authExpireDay) {
        log.info("开始授权剧集，授权剧目：{}，授权ID：{}，授权时长:{}", dramaIds, authorizedAppId, authExpireDay);
        if (ObjectUtil.isNull(authorizedAppId) || CollUtil.isEmpty(dramaIds)) {
            throw new RuntimeException("请完善请求参数");
        }

        JSONObject reqData = new JSONObject();
        reqData.putOpt("authorized_appid", authorizedAppId);
        reqData.putOpt("drama_id", dramaIds);

        JSONObject result = request(appId, appSecret, WeChatUrlConstant.MEDIA_DRAMA_AUTHORIZATION, reqData);
        JSONArray arr = result.getJSONArray("result");
        return arr.toList(MeiziAuthorizationStatusVo.class);
    }

    /**
     * @Title:
     * @author: c_huan
     * @date: 2024/5/20 0020 21:42
     * @Version: 1.0
     * @apiNote: 解除指定用户appid下的剧目授权
     */
    public static List<MeiziAuthorizationStatusVo> mediaDramaUnAuthorization(String appId, String appSecret,
                                                                             String authorizedAppId, List<Integer> dramaIds) {
        log.info("开始替换剧集");
        if (ObjectUtil.isNull(authorizedAppId) || CollUtil.isEmpty(dramaIds)) {
            throw new RuntimeException("请完善请求参数");
        }

        JSONObject reqData = new JSONObject();
        reqData.putOpt("authorized_appid", authorizedAppId);
        reqData.putOpt("drama_id", dramaIds);

        JSONObject result = request(appId, appSecret, WeChatUrlConstant.MEDIA_DRAMA_UN_AUTHORIZATION, reqData);
        JSONArray arr = result.getJSONArray("result");
        return arr.toList(MeiziAuthorizationStatusVo.class);
    }

    /**
     * 上传临时素材,提审时有些内容需要先行调用该方法得到素材ID
     *
     * @param appId
     * @param appSecret
     * @param type      可选：image,voice,video,thumb-缩略图
     * @return
     */
    public static String materialUpload(String appId, String appSecret, String url, String name, String type) throws Exception {
        String accessToken = Optional.ofNullable(getAccessToken(appId, appSecret))
                .orElseThrow(() -> new JeecgBootException("请检查小程序配置"));
        if (StrUtil.isBlank(type)) {
            throw new RuntimeException("请指定文件类型");
        }
        String fName = CollUtil.getLast(Arrays.asList(url.split("/")));
        MultipartFile file = BxFileUtil.urlToMultipartFile(url, fName);

        String reqUrl = WeChatUrlConstant.MATERIAL_UPLOAD.replace("ACCESS_TOKEN", accessToken)
                .replace("TYPE", type);

        String fileName = file.getOriginalFilename();
        String response = HttpRequest.post(reqUrl).form("media", file.getBytes(), fileName).execute().body();
        JSONObject data = JSONUtil.parseObj(response);
        if (StrUtil.isBlank(data.getStr("media_id"))) {
            throw new RuntimeException("上传临时文件失败:" + data);
        }
        return data.getStr("media_id");
    }

    public static String getMaterialById(String appId, String appSecret, String photoMaterialId, String path) {
        String accessToken = Optional.ofNullable(getAccessToken(appId, appSecret))
                .orElseThrow(() -> new JeecgBootException("请检查小程序配置"));
        if (StrUtil.isBlank(photoMaterialId)) {
            throw new RuntimeException("请传入图片ID");
        }
        String reqUrl = WeChatUrlConstant.MATERIAL_GET.replace("ACCESS_TOKEN", accessToken)
                .replace("MEDIA_ID", photoMaterialId);
        File file = HttpUtil.downloadFileFromUrl(reqUrl, path);

        return file.getPath();
    }

    /**
     * 域名验证签名
     *
     * @return
     */
    public static String signatureInValid(String token, String timestamp, String nonce) {
        // 排序
        List<String> list = new ArrayList<>();
        list.add(token);
        list.add(timestamp);
        list.add(nonce);
        Collections.sort(list);
        // 将排序后的所有参数拼接
        String str = CollUtil.join(list, "");
        // 签名
        return SecureUtil.sha1(str);
    }

    public static String signatureInReceive(String token, String timestamp, String nonce, String encrypt) {
        // 排序
        List<String> list = new ArrayList<>();
        list.add(token);
        list.add(timestamp);
        list.add(nonce);
        list.add(encrypt);
        Collections.sort(list);
        // 将排序后的所有参数拼接
        String str = CollUtil.join(list, "");
        // 签名
        return SecureUtil.sha1(str);
    }

    public static JSONObject parseEventRequestBody(Map<String, String> requestBody,
                                                   String msgToken, String encodingAesKey,
                                                   String appId, String timestamp, String nonce,
                                                   String msg_signature) throws AesException {
        String encryptParam = requestBody.get("Encrypt");
        String sign = WeChatClient.signatureInReceive(msgToken, timestamp, nonce, encryptParam);
        if (!msg_signature.equals(sign)) {
            log.error("解析微信事通知签名异常");
            return null;
        }
        String format = "<xml><ToUserName><![CDATA[toUser]]></ToUserName><Encrypt><![CDATA[%1$s]]></Encrypt></xml>";
        String fromXML = String.format(format, encryptParam);
        WXBizMsgCrypt pc = new WXBizMsgCrypt(msgToken, encodingAesKey, appId);
        String result = pc.decryptMsg(msg_signature, timestamp, nonce, fromXML);
        return JSONUtil.parseObj(result);
    }

}
