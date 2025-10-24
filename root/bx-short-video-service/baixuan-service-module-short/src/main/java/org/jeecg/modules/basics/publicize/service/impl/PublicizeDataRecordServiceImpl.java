package org.jeecg.modules.basics.publicize.service.impl;

import org.jeecg.modules.basics.publicize.entity.PublicizeDataRecord;
import org.jeecg.modules.basics.publicize.mapper.PublicizeDataRecordMapper;
import org.jeecg.modules.basics.publicize.service.IPublicizeDataRecordService;
import org.jeecg.modules.basics.vo.PublicizeDataRecordVo;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import javax.annotation.Resource;
import java.util.List;

/**
 * @Description: 推广数据记录
 * @Author: jeecg-boot
 * @Date:   2024-07-19
 * @Version: V1.0
 */
@Service
public class PublicizeDataRecordServiceImpl extends ServiceImpl<PublicizeDataRecordMapper, PublicizeDataRecord> implements IPublicizeDataRecordService {

    @Resource
    private PublicizeDataRecordMapper mapper;


    @Override
    public List<PublicizeDataRecord> publicizeDataRecordList(PublicizeDataRecordVo publicizeDataRecordVo) {
        return mapper.publicizeDataRecordList(publicizeDataRecordVo);
    }
}
