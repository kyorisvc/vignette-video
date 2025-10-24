package org.jeecg.modules.basics.common.vo;

import lombok.Data;

/**
 * 授权状态数据
 */
@Data
public class MeiziAuthorizationStatusVo {

    private Integer dramaId;
    private Integer errcode;
    private String errmsg;
}
