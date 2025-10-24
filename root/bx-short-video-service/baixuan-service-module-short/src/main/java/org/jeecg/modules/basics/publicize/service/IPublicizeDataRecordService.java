package org.jeecg.modules.basics.publicize.service;

import org.jeecg.modules.basics.publicize.entity.PublicizeDataRecord;
import com.baomidou.mybatisplus.extension.service.IService;
import org.jeecg.modules.basics.vo.PublicizeDataRecordVo;

import java.util.List;

/**
 * @Description: 推广数据记录
 * @Author: jeecg-boot
 * @Date:   2024-07-19
 * @Version: V1.0
 */
public interface IPublicizeDataRecordService extends IService<PublicizeDataRecord> {

    List<PublicizeDataRecord> publicizeDataRecordList(PublicizeDataRecordVo publicizeDataRecordVo);

}
