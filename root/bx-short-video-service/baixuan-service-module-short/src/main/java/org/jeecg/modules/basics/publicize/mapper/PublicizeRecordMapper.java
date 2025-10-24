package org.jeecg.modules.basics.publicize.mapper;

import java.util.List;

import org.jeecg.modules.basics.publicize.entity.PublicizeRecord;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * @Description: 推广记录
 * @Author: jeecg-boot
 * @Date:   2024-07-15
 * @Version: V1.0
 */
public interface PublicizeRecordMapper extends BaseMapper<PublicizeRecord> {

    List<PublicizeRecord> oneLevelPublicize(String memberId);
    List<PublicizeRecord> twoLevelPublicize(String memberId);
}
