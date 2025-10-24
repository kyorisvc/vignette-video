package org.jeecg.modules.basics.publicize.mapper;

import java.util.List;

import org.jeecg.modules.basics.publicize.entity.PublicizeDataRecord;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.jeecg.modules.basics.vo.PublicizeDataRecordVo;

/**
 * @Description: 推广数据记录
 * @Author: jeecg-boot
 * @Date:   2024-07-19
 * @Version: V1.0
 */
public interface PublicizeDataRecordMapper extends BaseMapper<PublicizeDataRecord> {

    List<PublicizeDataRecord> publicizeDataRecordList(PublicizeDataRecordVo publicizeDataRecordVo);


}
