package org.jeecg.modules.basics.publicize.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.jeecg.modules.basics.member.entity.FilmDramaMember;
import org.jeecg.modules.basics.member.mapper.FilmDramaMemberMapper;
import org.jeecg.modules.basics.publicize.constant.PublicizeConstant;
import org.jeecg.modules.basics.publicize.entity.PublicizeRecord;
import org.jeecg.modules.basics.publicize.entity.PublicizeTask;
import org.jeecg.modules.basics.publicize.mapper.PublicizeRecordMapper;
import org.jeecg.modules.basics.publicize.mapper.PublicizeTaskMapper;
import org.jeecg.modules.basics.publicize.service.IPublicizeDivideService;
import org.jeecg.modules.basics.publicize.service.IPublicizeRecordService;
import org.jeecg.modules.basics.vo.OrderVipRechargeVo;
import org.jeecg.modules.basics.vo.PublicizeRecordVo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

/**
 * @Description: 推广记录
 * @Author: jeecg-boot
 * @Date:   2024-07-15
 * @Version: V1.0
 */
@Service
public class PublicizeRecordServiceImpl extends ServiceImpl<PublicizeRecordMapper, PublicizeRecord> implements IPublicizeRecordService {

    @Resource
    private PublicizeRecordMapper mapper;
    @Resource
    private FilmDramaMemberMapper memberMapper;
    @Resource
    private PublicizeTaskMapper publicizeTaskMapper;
    @Resource
    private IPublicizeDivideService publicizeDivideService;


    @Override
    public String publicizeRecordBind(PublicizeRecordVo publicizeRecordVo) {
        PublicizeTask publicizeTask = publicizeTaskMapper.selectById(publicizeRecordVo.getTaskId());
        return getPublicizeRecord(publicizeRecordVo, publicizeTask ,publicizeRecordVo.getMemberId(), publicizeRecordVo.getBindMemberId());

    }

    private String getPublicizeRecord(PublicizeRecordVo publicizeRecordVo, PublicizeTask publicizeTask, String memberId, String bindMemberId){

        String s = "绑定成功！";

        if (!memberId.equals(bindMemberId)){
            // 查询当前会员是否存在已绑定的数据
            PublicizeRecord publicizeRecord = selectPublicizeRecord(publicizeRecordVo.getSysOrgCode(), memberId, null);
            PublicizeRecord publicizeRecord2 = selectPublicizeRecord(publicizeRecordVo.getSysOrgCode(), bindMemberId, null);
            if (ObjectUtil.isNotNull(publicizeRecord) && ObjectUtil.isNotNull(publicizeRecord2)) {
                //这儿是绑定人和被绑定人都存在绑定数据
                if (compareUnbindTime(publicizeRecord.getUnbindTime()) && compareUnbindTime(publicizeRecord2.getUnbindTime())) {
                    //判断绑定信息都过期
                    editUnbindRecord(publicizeRecord);
                    editUnbindRecord(publicizeRecord2);
                    // 可以新增绑定
                    addBindRecord(publicizeTask, publicizeRecordVo);
                } else if (compareUnbindTime(publicizeRecord.getUnbindTime()) && !compareUnbindTime(publicizeRecord2.getUnbindTime())) {
                    //绑定人绑定信息过期
                    if (publicizeRecord.getBindMemberId().equals(bindMemberId)) {
                        //过期绑定信息的被绑定人和新被绑定人一至 重新修改绑定
                        editBindRecord(publicizeTask, publicizeRecord);
                    }else {
                        //过期绑定信息的被绑定人和新被绑定人不一至 重新新增绑定
                        editUnbindRecord(publicizeRecord);
                        addBindRecord(publicizeTask, publicizeRecordVo);
                    }
                } else if (!compareUnbindTime(publicizeRecord.getUnbindTime()) && compareUnbindTime(publicizeRecord2.getUnbindTime())) {
                    //被绑定人绑定信息过期 不新增 同一个绑定人只能存在一条未过期的绑定信息
                    editUnbindRecord(publicizeRecord2);
                } else {
                    s = "已存在绑定关系！";
                }
            } else if (ObjectUtil.isNotNull(publicizeRecord) && ObjectUtil.isNull(publicizeRecord2)) {
                //这儿是绑定人存在绑定数据，被绑定人不存在绑定数据
                if (compareUnbindTime(publicizeRecord.getUnbindTime())) {
                    //绑定人绑定信息过期
                    if (publicizeRecord.getBindMemberId().equals(bindMemberId)) {
                        //过期绑定信息的被绑定人和新被绑定人一至 重新修改绑定
                        editBindRecord(publicizeTask, publicizeRecord);
                    } else {
                        //过期绑定信息的被绑定人和新被绑定人不一至 重新新增绑定
                        editUnbindRecord(publicizeRecord);
                        addBindRecord(publicizeTask, publicizeRecordVo);
                    }
                } else {
                    s = "已存在绑定关系！";
                }
            } else if (ObjectUtil.isNull(publicizeRecord) && ObjectUtil.isNotNull(publicizeRecord2)) {
                //这儿是绑定人不存在绑定数据，被绑定人存在绑定数据
                //这儿有可能是存在的被绑定人上级来绑定存在的绑定人 即顶级要绑定第二级
                PublicizeRecord publicizeRecord3 = selectPublicizeRecord(publicizeRecordVo.getSysOrgCode(), null, memberId);
                if (ObjectUtil.isNotEmpty(publicizeRecord3)) {
                    // 存在一级绑定顶级信息
                    // 判断 一级绑定顶级 二级绑定一级的绑定关系是否过期
                    if (compareUnbindTime(publicizeRecord3.getUnbindTime()) && compareUnbindTime(publicizeRecord2.getUnbindTime())) {
                        //都过期 修改过期状态
                        editUnbindRecord(publicizeRecord3);
                        editUnbindRecord(publicizeRecord2);
                        //新增顶级可以绑定二级
                        addBindRecord(publicizeTask, publicizeRecordVo);
                    } else if (compareUnbindTime(publicizeRecord3.getUnbindTime()) && !compareUnbindTime(publicizeRecord2.getUnbindTime())) {
                        //一级绑顶级过期 修改过期状态
                        editBindRecord(publicizeTask, publicizeRecord3);
                        //新增顶级可以绑定二级
                        addBindRecord(publicizeTask, publicizeRecordVo);
                    } else if (!compareUnbindTime(publicizeRecord3.getUnbindTime()) && compareUnbindTime(publicizeRecord2.getUnbindTime())) {
                        //二级绑一级过期 修改过期状态
                        editUnbindRecord(publicizeRecord2);
                        //新增顶级可以绑定二级
                        addBindRecord(publicizeTask, publicizeRecordVo);
                    } else {
                        //都未过期
                        // 判断是否是顶级要绑定第二级 不是新增绑定 否则不管
                        if (!publicizeRecord3.getMemberId().equals(publicizeRecord2.getBindMemberId())
                                && !publicizeRecord3.getMemberId().equals(bindMemberId)) {
                            addBindRecord(publicizeTask, publicizeRecordVo);
                        }  else {
                            s = "不可绑定下级！";
                        }
                    }
                } else {
                    // 不存在一级绑定顶级信息
                    // 判断查询的绑定信息是否过期
                    if (compareUnbindTime(publicizeRecord2.getUnbindTime())) {
                        // 解除绑定 新增绑定
                        editUnbindRecord(publicizeRecord);
                        addBindRecord(publicizeTask, publicizeRecordVo);
                    } else {
                        addBindRecord(publicizeTask, publicizeRecordVo);
                    }
                }
            } else {
                addBindRecord(publicizeTask, publicizeRecordVo);
            }
        }
        return s;
    }

    // 判断是否绑定过期
    private Boolean compareUnbindTime(Date unbindTime){

        Date date = new Date();
        // 比较两个日期
        int result = date.compareTo(unbindTime);
        return result >= 0;
    }

    //根据条件查询绑定信息
    private PublicizeRecord selectPublicizeRecord(String sysOrgCode, String memberId, String bindMemberId){
        QueryWrapper<PublicizeRecord> wrapper = new QueryWrapper<>();
        wrapper.eq("sys_org_code", sysOrgCode)
                .eq("bind_state", PublicizeConstant.PUBLICIZE_PUBLIC_STATE_1);
        if (memberId != null) {
            wrapper.eq("member_id", memberId);
        }
        if (bindMemberId != null) {
            wrapper.eq("bind_member_id", bindMemberId);
        }
        return mapper.selectOne(wrapper);
    }

    //获取绑定时间和解绑时间
    public void getUnbindTime(PublicizeRecord record){
        Calendar calendar = Calendar.getInstance(); // 获取当前日期的Calendar实例
        calendar.add(Calendar.YEAR, PublicizeConstant.PUBLICIZE_BIND_TERM); // 在当前年份基础上加n年
        Date time = calendar.getTime();
        record.setBindTime(new Date());
        record.setUnbindTime(time);
    }

    //新增绑定记录
    private void addBindRecord(PublicizeTask publicizeTask, PublicizeRecordVo publicizeRecordVo){
        PublicizeRecord record = new PublicizeRecord();
        record.setBindMemberId(publicizeRecordVo.getBindMemberId());
        record.setBindMemberName(getMemberName(publicizeRecordVo.getBindMemberId()));
        record.setMemberId(publicizeRecordVo.getMemberId());
        record.setMemberName(getMemberName(publicizeRecordVo.getMemberId()));

        publicizeRecordVal(publicizeTask, record);

        record.setDelFlag(0);
        record.setSysOrgCode(publicizeRecordVo.getSysOrgCode());
        record.setTenantId(publicizeTask.getTenantId());

        mapper.insert(record);
    }

    private void publicizeRecordVal(PublicizeTask publicizeTask, PublicizeRecord publicizeRecord){
        publicizeRecord.setTaskId(publicizeTask.getId());
        publicizeRecord.setTaskName(publicizeTask.getTaskName());
        publicizeRecord.setDramaId(publicizeTask.getDramaId());
        publicizeRecord.setDramaName(publicizeTask.getDramaName());
        publicizeRecord.setDramaPoster(publicizeTask.getDramaPoster());
        publicizeRecord.setBindState(PublicizeConstant.PUBLICIZE_PUBLIC_STATE_1);
        getUnbindTime(publicizeRecord);
    }

    //获取会员名称
    private String getMemberName(String memberId){
        FilmDramaMember dramaMember = memberMapper.selectById(memberId);
        return dramaMember.getMemberName();
    }

    //修改绑定记录
    private void editBindRecord(PublicizeTask publicizeTask, PublicizeRecord publicizeRecord){

        publicizeRecordVal(publicizeTask, publicizeRecord);

        mapper.updateById(publicizeRecord);
    }

    //解除绑定
    private void editUnbindRecord(PublicizeRecord publicizeRecord){
        publicizeRecord.setBindState(PublicizeConstant.PUBLICIZE_PUBLIC_STATE_2);
        mapper.updateById(publicizeRecord);
    }

    //绑定关系是否过期
    @Override
    public Boolean selectBindState(Date unbindTime){
        return compareUnbindTime(unbindTime);
    }

    @Override
    public PublicizeRecord queryPublicizeRecord(String sysOrgCode, String memberId) {
        return selectPublicizeRecord(sysOrgCode, memberId, null);
    }

    @Override
    public void editPublicizeData(OrderVipRechargeVo orderVipRecharge){

        String sysOrgCode = orderVipRecharge.getSysOrgCode();
        String memberId = orderVipRecharge.getMemberId();
        BigDecimal packageMoney = orderVipRecharge.getUnrealMoney();

        // 查询会员上一级绑定信息
        PublicizeRecord publicizeRecord = selectPublicizeRecord(sysOrgCode, memberId, null);
        if (ObjectUtil.isNotNull(publicizeRecord)) {
            if (selectBindState(publicizeRecord.getUnbindTime())) {
                editUnbindRecord(publicizeRecord);
            } else {
                PublicizeTask publicizeTask = publicizeTaskMapper.selectById(publicizeRecord.getTaskId());
                BigDecimal amount = new BigDecimal(0);
                if (ObjectUtil.isNotNull(publicizeRecord)) {
                    //计算一级佣比
                    BigDecimal multiply = packageMoney.multiply(publicizeTask.getOneLevelRatio());
                    amount = multiply.divide(new BigDecimal(100), 2 , RoundingMode.HALF_UP);
                }
                // 添加分成记录
                publicizeDivideService.addPublicizeDivide(publicizeRecord, orderVipRecharge,
                        amount, publicizeTask.getOneLevelRatio(), PublicizeConstant.DIVIDE_TYPE_1);
            }

            // 查询会员顶级绑定信息
            PublicizeRecord publicizeRecord1 = selectPublicizeRecord(sysOrgCode, publicizeRecord.getBindMemberId(), null);
            if (ObjectUtil.isNotNull(publicizeRecord1)) {
                if (selectBindState(publicizeRecord1.getUnbindTime())) {
                    editUnbindRecord(publicizeRecord1);
                } else {
                    PublicizeTask publicizeTask = publicizeTaskMapper.selectById(publicizeRecord1.getTaskId());
                    BigDecimal amount = new BigDecimal(0);
                    if (ObjectUtil.isNotNull(publicizeRecord1)) {
                        //计算二级佣比
                        BigDecimal multiply = packageMoney.multiply(publicizeTask.getTwoLevelRatio());
                        amount = multiply.divide(new BigDecimal(100), 2 , RoundingMode.HALF_UP);
                    }
                    // 添加分成记录
                    publicizeDivideService.addPublicizeDivide(publicizeRecord1, orderVipRecharge,
                            amount, publicizeTask.getTwoLevelRatio(), PublicizeConstant.DIVIDE_TYPE_2);
                }
            }
        }

    }

    @Override
    public List<PublicizeRecord> oneLevelPublicize(String memberId) {
        return mapper.oneLevelPublicize(memberId);
    }

    @Override
    public List<PublicizeRecord> twoLevelPublicize(String memberId) {
        return mapper.twoLevelPublicize(memberId);
    }

}
