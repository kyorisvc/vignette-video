package org.jeecg.modules.wxApi.film.vo;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class DramaSeriesVo {

    private String id;//剧集id
    private String unlockMode;//解锁模式
    private BigDecimal price;//剧集价格
    private Integer unlockNumber;//解锁集数
    private Integer unlockFreeEnd;//解锁结束剧集
    private String filmDramaId;//剧目id
    private String dramaName;//剧目名称
    private String name;//剧集名称
    private String dramaSeries;//剧集集数
    private String producerName;//制片方名称
    private Integer tenantId;//租户ID
    private java.lang.String sysOrgCode;//部门编码
    private BigDecimal totalPrice;

}
