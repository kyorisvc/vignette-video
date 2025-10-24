package org.jeecg.modules.basics.publicize.mapper;

import java.util.List;

import org.jeecg.modules.basics.publicize.entity.PublicizeData;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * @Description: 推广数据
 * @Author: jeecg-boot
 * @Date:   2024-07-15
 * @Version: V1.0
 */
public interface PublicizeDataMapper extends BaseMapper<PublicizeData> {

    List<PublicizeData> publicizeDataList(PublicizeData publicizeData);

}
