package org.jeecg.modules.basics.publicize.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.jeecg.modules.basics.publicize.constant.PublicizeConstant;
import org.jeecg.modules.basics.publicize.entity.PublicizeData;
import org.jeecg.modules.basics.publicize.entity.PublicizeDataRecord;
import org.jeecg.modules.basics.publicize.entity.PublicizeTask;
import org.jeecg.modules.basics.publicize.mapper.PublicizeDataMapper;
import org.jeecg.modules.basics.publicize.mapper.PublicizeDataRecordMapper;
import org.jeecg.modules.basics.publicize.mapper.PublicizeTaskMapper;
import org.jeecg.modules.basics.publicize.service.IPublicizeDataService;
import org.jeecg.modules.basics.vo.PublicizeDataVo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * @Description: 推广数据
 * @Author: jeecg-boot
 * @Date:   2024-07-15
 * @Version: V1.0
 */
@Service
public class PublicizeDataServiceImpl extends ServiceImpl<PublicizeDataMapper, PublicizeData> implements IPublicizeDataService {

    @Resource
    private PublicizeDataMapper mapper;
    @Resource
    private PublicizeTaskMapper publicizeTaskMapper;
    @Resource
    private PublicizeDataRecordMapper publicizeDataRecordMapper;
    @Override
    public PublicizeData addPublicizeData(PublicizeDataVo publicizeDataVo) {

        PublicizeData publicizeData = getPublicizeData(publicizeDataVo.getSysOrgCode(), publicizeDataVo.getMemberId());

        // 推广数据是否存在当前会员信息
        if (ObjectUtil.isNull(publicizeData)) {
            //不存在 新增推广数据信息 并返回
            publicizeData = new PublicizeData();
            publicizeData.setMemberId(publicizeDataVo.getMemberId());
            publicizeData.setMemberName(publicizeDataVo.getMemberName());
            publicizeData.setSysOrgCode(publicizeDataVo.getSysOrgCode());
            publicizeData.setTenantId(publicizeDataVo.getTenantId());
            publicizeData.setState(PublicizeConstant.PUBLICIZE_PUBLIC_STATE_1);
            publicizeData.setDelFlag(0);

            mapper.insert(publicizeData);
        }
        // 新增推广数据记录
        insertDataRecord(publicizeData, publicizeDataVo.getTaskId());
        //存在 返回查询到的推广数据信息
        return publicizeData;
    }

    private void insertDataRecord(PublicizeData publicizeData, String taskId){

        QueryWrapper<PublicizeDataRecord> wrapper = new QueryWrapper<>();
        wrapper.eq("data_id", publicizeData.getId())
                .eq("task_id", taskId);
        PublicizeDataRecord dataRecord = publicizeDataRecordMapper.selectOne(wrapper);
        if (ObjectUtil.isNull(dataRecord)) {
            PublicizeTask publicizeTask = publicizeTaskMapper.selectById(taskId);

            PublicizeDataRecord publicizeDataRecord = new PublicizeDataRecord();

            publicizeDataRecord.setDataId(publicizeData.getId());
            publicizeDataRecord.setTaskId(publicizeTask.getId());
            publicizeDataRecord.setTaskName(publicizeTask.getTaskName());
            publicizeDataRecord.setDramaId(publicizeTask.getDramaId());
            publicizeDataRecord.setDramaName(publicizeTask.getDramaName());
            publicizeDataRecord.setDramaPoster(publicizeTask.getDramaPoster());
            publicizeDataRecord.setSysOrgCode(publicizeData.getSysOrgCode());
            publicizeDataRecord.setTenantId(publicizeData.getTenantId());
            publicizeDataRecord.setDelFlag(0);

            publicizeDataRecordMapper.insert(publicizeDataRecord);
        }

    }

    @Override
    public PublicizeData getPublicizeData(String sysOrgCode, String memberId){
        QueryWrapper<PublicizeData> wrapper = new QueryWrapper<>();
        wrapper.eq("member_id", memberId)
                .eq("sys_org_code", sysOrgCode);
        return mapper.selectOne(wrapper);
    }

    @Override
    public List<PublicizeData> publicizeDataList(PublicizeData publicizeData) {
        return mapper.publicizeDataList(publicizeData);
    }

    @Override
    public void publicizeDataEdit(PublicizeDataVo publicizeDataVo) {
        String sysOrgCode = publicizeDataVo.getSysOrgCode();
        String memberId = publicizeDataVo.getMemberId();
        PublicizeData publicizeData = getPublicizeData(sysOrgCode, memberId);
        if (ObjectUtil.isNotNull(publicizeData)) {
            publicizeData.setRealName(publicizeDataVo.getRealName());
            publicizeData.setPaymentCode(publicizeDataVo.getPaymentCode());
            publicizeData.setPhone(publicizeDataVo.getPhone());
            mapper.updateById(publicizeData);
        }
    }

}
