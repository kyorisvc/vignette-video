package org.jeecg.modules.basics.common.constant;

/**
 * @Title:
 * @author: c_huan
 * @date: 2024/5/19 0019 20:56
 * @Version: 1.0
 * @apiNote: 微信服务URL
 */
public class WeChatUrlConstant {

    /****************************** 常规接口 **********************************/
    /**
     * 获取微信openid和session_key，session_key一般用来加密操作,需要wx.login得到的code
     */
    public static final String OPENID_SESSIONKEY_GET_URL = "https://api.weixin.qq.com/sns/jscode2session?appid=APPID&secret=SECRET&js_code=CODE&grant_type=authorization_code";
    /**
     * 获取接口调用access_token字段
     */
    public static final String ACCESS_TOKEN = "https://api.weixin.qq.com/cgi-bin/token?grant_type=client_credential&appid=APPID&secret=SECRET";

    public static final String ACCESS_TOKEN_AND_OPENID = "https://api.weixin.qq.com/sns/oauth2/access_token?appid=APPID&secret=SECRET&code=CODE&grant_type=authorization_code";

    /****************************** 临时素材接口 **********************************/
    /**
     * 上传临时素材，在提审时需要调用该接口上传一些媒体文件，比如像演员照片之类的
     */
    public static final String MATERIAL_UPLOAD = "https://api.weixin.qq.com/cgi-bin/media/upload?access_token=ACCESS_TOKEN&type=TYPE";
    /**
     * 获取临时素材
     */
    public static final String MATERIAL_GET = "https://api.weixin.qq.com/cgi-bin/media/get?access_token=ACCESS_TOKEN&media_id=MEDIA_ID";
//    public static final String MATERIAL_GET = "https://api.weixin.qq.com/cgi-bin/material/get_material?access_token=ACCESS_TOKEN";


    /****************************** 媒资接口 **********************************/
    /**
     * 获取媒资列表
     */
    public static final String MEIZI_LIST = "https://api.weixin.qq.com/wxa/sec/vod/listmedia?access_token=ACCESS_TOKEN";
    /**
     * 获取媒资详情
     */
    public static final String MEIZI_DETAIL = "https://api.weixin.qq.com/wxa/sec/vod/getmedia?access_token=ACCESS_TOKEN";
    /**
     * 媒资用户播放链接
     */
    public static final String MEDIA_LINK = "https://api.weixin.qq.com/wxa/sec/vod/getmedialink?access_token=ACCESS_TOKEN";
    /**
     * 删除媒资文件
     */
    public static final String MEDIA_DELETE = "https://api.weixin.qq.com/wxa/sec/vod/deletemedia?access_token=ACCESS_TOKEN";
    /**
     * 从网络链接拉取文件上传
     */
    public static final String MEDIA_PULL_UPLOAD = "https://api.weixin.qq.com/wxa/sec/vod/pullupload?access_token=ACCESS_TOKEN";
    /**
     * 媒资上传任务检查
     */
    public static final String MEDIA_TASK_CHECK = "https://api.weixin.qq.com/wxa/sec/vod/gettask?access_token=ACCESS_TOKEN";
    /**
     * 剧目提审
     */
    public static final String MEDIA_DRAMA_ARRAIGN = "https://api.weixin.qq.com/wxa/sec/vod/auditdrama?access_token=ACCESS_TOKEN";
    /**
     * 剧目列表
     */
    public static final String MEDIA_DRAMA_LIST = "https://api.weixin.qq.com/wxa/sec/vod/listdramas?access_token=ACCESS_TOKEN";
    /**
     * 剧目详细信息
     */
    public static final String MEDIA_DRAMA_DETAIL = "https://api.weixin.qq.com/wxa/sec/vod/getdrama?access_token=ACCESS_TOKEN";
    /**
     * 提交多个剧集的替换审核
     */
    public static final String MEDIA_DRAMA_REPLACE_BATCH = "https://api.weixin.qq.com/wxa/sec/vod/submitreplacedramamedias?access_token=ACCESS_TOKEN";
    /**
     * 替换已审核剧集
     */
    public static final String MEDIA_DRAMA_REPLACE_AFTER = "https://api.weixin.qq.com/wxa/sec/vod/replacedramamedia?access_token=ACCESS_TOKEN";
    /**
     * 查询剧目最后的审核，可以查询替换和修改
     */
    public static final String MEDIA_DRAMA_LATEST_AUDITINFO = "https://api.weixin.qq.com/wxa/sec/vod/getdramalatestauditinfo?access_token=ACCESS_TOKEN";
    /**
     * 修改剧目基本信息
     */
    public static final String MEDIA_DRAMA_INFO_EDIT = "https://api.weixin.qq.com/wxa/sec/vod/modifydramabasicinfo?access_token=ACCESS_TOKEN";
    /**
     * 授权剧目
     */
    public static final String MEDIA_DRAMA_AUTHORIZATION = "https://api.weixin.qq.com/wxa/sec/vod/authorizedrama?access_token=ACCESS_TOKEN";
    /**
     * 解除授权
     */
    public static final String MEDIA_DRAMA_UN_AUTHORIZATION = "https://api.weixin.qq.com/wxa/sec/vod/deauthorizedrama?access_token=ACCESS_TOKEN";

}
