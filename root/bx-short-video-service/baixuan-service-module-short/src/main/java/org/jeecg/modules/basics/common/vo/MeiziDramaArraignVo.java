package org.jeecg.modules.basics.common.vo;

import cn.hutool.json.JSONObject;
import lombok.Data;

import java.util.List;

/**
 * 媒资提审数据对象
 */
@Data
public class MeiziDramaArraignVo {

    /**
     * 剧目ID，首次提审的时候不需要
     */
    private Integer dramaId;

    private String name;
    /**
     * 剧集数
     */
    private Integer mediaCount;
    /**
     * 上传到媒资的剧集ID，长度必须和mediaCount相同
     */
    private List<Integer> mediaIdList;
    /**
     * 制作商
     */
    private String producer;
    /**
     * 封面临时素材ID，需要调用微信素材上传接口获取
     * 首次必填，后续如有修改选填
     */
    private String coverMaterialId;
    /**
     * 权利声明/播放授权材料material_id。
     * 需上传《权利声明及不侵权承诺函》
     * 注：⑴剧目制作方/版权方与账号主体一致时，请上传附件1（需签章）；
     * ⑵剧目制作方/版权方与账号主体不一致时，请上传附件2或完整的播放授权材料（需签章）
     */
    private String authorizedMaterialId;
    /**
     * 剧目备案号。首次提审时剧目备案号与网络剧片发行许可证编号二选一。重新提审时根据是否需要修改选填
     * 2024-05-27开始，如果qualificationType字段为1，则该值必填
     * <p>
     * 如：(沪)网剧审字(2023)第001号 或 V123456788888888
     */
    private String registrationNumber;
    /**
     * 网络剧片发行许可证编号。首次提审时剧目备案号与网络剧片发行许可证编号二选一。重新提审时根据是否需要修改选填
     */
    private String publishLicense;
    /**
     * 网络剧片发行许可证图片，首次提审时如果网络剧片发行许可证编号非空，则该改字段也非空。重新提审时根据是否变化选填
     */
    private String publishLicenseMaterialId;
    /**
     * 填1表示审核加急，0或不填为不加急。每天有5次加急机会。该字段在首次提审时才有效，重新提审时会沿用首次提审时的属性，重新提审不会扣次数。
     * 最终是否为加急单，可以根据DramaInfo.expedited属性判断
     */
    private Integer expedited;
    /**
     * 用于重新提审时替换审核不通过的剧集
     * <p>
     * 格式为:[{old:old_media_id,new:new_media_id}]
     */
    private List<JSONObject> replaceMediaList;

    /**
     * 剧目描述,长度200以内
     */
    private String description;
    /**
     * 剧目推荐语，30字符以内
     */
    private String recommendations;

    /**
     * 推广海报临时素材ID
     */
    private String promotionPosterMaterialId;
    /**
     * 演员信息
     */
    private List<MeiziDramaActorVo> actorList;

    /*****************5.27号生效字段*********************/
    /**
     * 剧目资质：1-取得《网络剧片发行许可证》或重点节目备案号；2-未取得《网络剧片发行许可证》或重点节目备案，且制作成本小于30万元
     * 注：
     * 1、
     * （1）剧目资质=1：需上传“网络剧片发行许可证”或“广电备案系统截图”，平台会在视频播放环节展示备案号水印；
     * （2）剧目资质=2：制作成本在30万以内，需上传《成本配置比例情况报告》。剧目经平台审核后由平台下发备案号（备案号仅适用微信小程序平台）并在视频播放环节展示备案号水印。
     * 2、2024年5月27日前发起提审的剧目可支持修改，且同一剧目仅支持修改一次。
     */
    private Integer qualificationType;
    /**
     * 剧目资质证明文件，当qualification_type=1时必填。请提供网络剧片发行许可证或广电备案系统截图
     */
    private String qualificationCertificateMaterialId;
    /**
     * 《成本配置比例情况报告》，当qualification_type=2时必填
     */
    private String costCommitmentLetterMaterialId;
}
