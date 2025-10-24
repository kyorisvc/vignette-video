package org.jeecg.modules.basics.common.vo;

import cn.hutool.json.JSONObject;
import lombok.Data;

import java.util.List;

/**
 * 媒资提审剧目信息
 */
@Data
public class MeiziArraignDramaInfoVo {

    private String dramaId;
    private String name;
    /**
     * 剧目海报，这个是长期的
     */
    private String coverUrl;
    private Integer mediaCount;
    private String producer;
    /**
     * 编剧 ？？？
     */
    private String playwright;
    /**
     * 剧目描述
     */
    private String description;
    /**
     * 广播电视节目制作经营许可证
     */
    private String productionLicense;
    /**
     * 审核详情 其中有字段 status : 0为无效值；1为审核中；2为最终失败；3为审核通过；4为驳回重填
     */
    private JSONObject auditDetail;
    /**
     * 媒资列表ID:[{"media_id": 10001},{"media_id": 10002}]
     */
    private List<JSONObject> mediaList;
    /**
     * 剧目推荐语
     */
    private String recommendations;
    /**
     * 推广海报
     */
    private String promotionPoster;
    /**
     * 剧目演员信息
     */
    private List<MeiziDramaActorVo> actorList;
    /**
     * 剧目状态。0为正常可播；1为审核中；2为审核失败；3为平台下架
     */
    private Integer status;
}
