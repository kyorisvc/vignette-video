package org.jeecg.modules.wxApi.film.vo;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.Data;

@Data
public class FilmSyncVideoStatisticsVo {

    private Integer total;
    private Integer unSyncCount;
    private Integer syncCount;
}
