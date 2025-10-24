package org.jeecg.modules.wxApi.film.vo;

import lombok.Data;

import java.util.List;

/**
 * @Title:
 * @author: c_huan
 * @date: 2024/8/17 0017 23:16
 * @Version: 1.0
 * @apiNote: 微信同步媒资参数类
 */
@Data
public class FilmWechatMeiziSyncVo {

    private String baseVideoId;
    private List<FilmSyncVideoVo> vos;
}
