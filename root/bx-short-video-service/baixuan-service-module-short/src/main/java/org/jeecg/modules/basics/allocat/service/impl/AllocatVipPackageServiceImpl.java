package org.jeecg.modules.basics.allocat.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.jeecg.common.config.TenantContext;
import org.jeecg.common.constant.CommonConstant;
import org.jeecg.common.exception.JeecgBootException;
import org.jeecg.common.util.RedisUtil;
import org.jeecg.modules.basics.allocat.entity.AllocatVipPackage;
import org.jeecg.modules.basics.allocat.entity.AllocatVirtualPayment;
import org.jeecg.modules.basics.allocat.mapper.AllocatVipPackageMapper;
import org.jeecg.modules.basics.allocat.mapper.AllocatVirtualPaymentMapper;
import org.jeecg.modules.basics.allocat.service.IAllocatVipPackageService;
import org.jeecg.modules.basics.allocat.service.IAllocatVirtualPaymentService;
import org.jeecg.modules.basics.allocat.util.ObtainUserUtils;
import org.jeecg.modules.basics.allocat.util.propUtil.PropApi;
import org.jeecg.modules.basics.allocat.util.propUtil.PropInfoUtils;
import org.jeecg.modules.basics.allocat.vo.PaopVo;
import org.jeecg.modules.basics.common.constant.PropertyStatusConstant;
import org.jeecg.modules.basics.common.constant.RedisKeyConstant;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.*;

/**
 * @Description: 套餐管理
 * @Author: jeecg-boot
 * @Date: 2024-04-24
 * @Version: V1.0
 */
@Service
@Slf4j
public class AllocatVipPackageServiceImpl extends ServiceImpl<AllocatVipPackageMapper, AllocatVipPackage> implements IAllocatVipPackageService {

    @Resource
    private AllocatVipPackageMapper allocatVipPackageMapper;
    @Resource
    private AllocatVirtualPaymentMapper allocatVirtualPaymentMapper;
    @Resource
    private PropInfoUtils propInfoUtils;
    @Resource
    private RedisUtil redisUtil;
    @Value("${wechat.env}")
    private Integer wechatEnv;

    @Resource
    private IAllocatVirtualPaymentService allocatVirtualPaymentService;

    @Override
    public List<AllocatVipPackage> listAllVipPackage(AllocatVipPackage vipPackage) {
        if (ObjectUtil.isNotNull(ObtainUserUtils.getUser())) {
            vipPackage.setSysOrgCode(ObtainUserUtils.getUser().getOrgCode());
        }
        return allocatVipPackageMapper.listAllVipPackage(vipPackage);
    }

    /**
     * @description: 根据id单数据假删
     * @author hy
     * @date 2024/4/26 17:08
     */
    @Override
    public void deleteVipEequityById(String id) {
        allocatVipPackageMapper.deleteVipPackageById(id);
    }

    /**
     * @description: 根据id批量数据假删
     * @author hy
     * @date 2024/4/26 17:09
     */
    @Override
    public void deleteVipEequityByIds(List<String> idsList) {
        allocatVipPackageMapper.deleteVipPackageByIds(idsList);
    }

    /*
     * 启动批量上传道具任务
     * */
    @Override
    @Transactional
    public String startUploadGoods(String ids) {
        if (ObjectUtil.isNull(ids)) {
            throw new JeecgBootException("请选择需要批量上传道具！");
        }

        AllocatVirtualPayment payment = getAllocatVirtualPayment();
        List<String> idAndSecret = getAppIdAndSecret(payment);
        List<AllocatVipPackage> allocatVipPackages = getAllocatVipPackage(ids);
        JSONObject body = new JSONObject();
        JSONArray array = new JSONArray();
        if (ObjectUtil.isNotNull(allocatVipPackages) && allocatVipPackages.size() > 0) {

            allocatVipPackages.forEach(item -> {
                JSONObject obj = new JSONObject();
                obj.putOpt("id", item.getId());
                obj.putOpt("name", item.getPackageName());
                obj.putOpt("price", item.getPackageMoney().multiply(new BigDecimal(100)));
                obj.putOpt("remark", item.getPackageDescribe());
                obj.putOpt("item_url", item.getItemUrl());
                array.add(obj);
            });
        }
        body.putOpt("upload_item", array).putOpt("env", payment.getEnv());
        String res = PropApi.getStartUploadGoods(idAndSecret, body.toString());
        // 将上传的ID缓存，让定时任务检查状态
        String[] idList = ids.split(",");
        Integer tenentId = ObtainUserUtils.getLoginTenantId();
        for (String id : idList) {
            redisUtil.sSet(RedisKeyConstant.PROPERTY_UPLOAD_STATUS_TENANT_ID, tenentId);
            redisUtil.sSet(RedisKeyConstant.PROPERTY_UPLOAD_STATUS_ID_SET + tenentId, id);
        }
        // 将状态设置为上传中
        allocatVipPackageMapper.changeUploadStatusBatch(Arrays.asList(idList), PropertyStatusConstant.UPLOADING);
        return res;
    }

    @Override
    public void uploadGoodsTask() {
        // 检查是否有正在上传的道具
        Set<Object> tenantIds = redisUtil.sGet(RedisKeyConstant.PROPERTY_UPLOAD_STATUS_TENANT_ID);
        if (CollUtil.isEmpty(tenantIds)) {
            return;
        }
        for (Object tenantId : tenantIds) {
            String key = String.format("%s%s", RedisKeyConstant.PROPERTY_UPLOAD_STATUS_ID_SET, tenantId);
            Set<Object> ids = redisUtil.sGet(key);
            if (CollUtil.isEmpty(ids)) {
                continue;
            }
            TenantContext.setTenant(String.valueOf(tenantId));
            // 查询正在上传的道具信息
            QueryWrapper<AllocatVipPackage> wrapper = new QueryWrapper<>();
            wrapper.eq("del_flag", 0)
                    .eq("upload_status", 0);
            List<AllocatVipPackage> datas = allocatVipPackageMapper.selectList(wrapper);
            if (CollUtil.isEmpty(datas)) {
                return;
            }
            Map<String, AllocatVirtualPayment> tmpMap = new HashMap<>();
            datas.forEach(item -> {
                String mapKey = item.getTenantId() + ":" + item.getSysOrgCode();
                if (tmpMap.containsKey(mapKey)) {
                    return;
                }
                LambdaQueryWrapper<AllocatVirtualPayment> vpWrapper = new LambdaQueryWrapper<>();
                vpWrapper.eq(AllocatVirtualPayment::getTenantId, item.getTenantId())
                        .eq(AllocatVirtualPayment::getSysOrgCode, item.getSysOrgCode())
                        .eq(AllocatVirtualPayment::getDelFlag, CommonConstant.DEL_FLAG_0);
                AllocatVirtualPayment vp = allocatVirtualPaymentMapper.selectOne(vpWrapper);
                if (ObjectUtil.isNull(vp)) {
                    return;
                }
                tmpMap.put(mapKey, vp);
            });
            // 处理状态
            tmpMap.forEach((k, value) -> {
                List<String> idAndSecret = new ArrayList<>();
                idAndSecret.add(value.getAppId());
                idAndSecret.add(value.getAppSecret());
                String appKey = value.getAppKeySandbox();
                if (wechatEnv.equals(0)) {
                    appKey = value.getAppKeyFormal();
                }
                idAndSecret.add(appKey);
                JSONObject body = new JSONObject();
                body.putOpt("env", wechatEnv);
                String uploadGoods = PropApi.getQueryUploadGoods(idAndSecret, body.toString());
                List<PaopVo> paopVoList = new JSONObject(uploadGoods).getBeanList("upload_item", PaopVo.class);
                if (CollUtil.isEmpty(paopVoList)) {
                    return;
                }
                paopVoList.forEach(item -> {
                    if (item.getUpload_status().equals(0)) {
                        // 上传状态如果还是为上传中的话就忽略掉
                        return;
                    }
                    log.info("检查到上传道具：{},开始更改状态", item.getId());
                    AllocatVipPackage vipPackage = new AllocatVipPackage();
                    vipPackage.setId(item.getId());
                    vipPackage.setUploadErrmsg(item.getErrmsg());
                    vipPackage.setUploadStatus(item.getUpload_status());
                    allocatVipPackageMapper.updateById(vipPackage);
                    redisUtil.setRemove(key, item.getId());
                    log.info("{}状态已更改", item.getId());
                });
            });
        }

    }


    public List<String> getAppIdAndSecret(AllocatVirtualPayment param) {
        return propInfoUtils.getAppIdAndSecretAndKey(param);
    }

    public AllocatVirtualPayment getAllocatVirtualPayment() {
        String orgCode = ObtainUserUtils.getUser().getOrgCode();
        QueryWrapper<AllocatVirtualPayment> pWrapper = new QueryWrapper<>();
        pWrapper.eq("sys_org_code", orgCode).eq("virtual_pay_status", 1);
        return Optional.ofNullable(allocatVirtualPaymentService.getOne(pWrapper))
                .orElseThrow(() -> new JeecgBootException("请先配置用户微信虚拟支付信息"));
    }

    public List<AllocatVipPackage> getAllocatVipPackage(String ids) {
        List<String> idlist = Arrays.asList(ids.split(","));
        return allocatVipPackageMapper.selectBatchIds(idlist);
    }


    @Override
    public String getQueryUploadGoods() {
        AllocatVirtualPayment payment = getAllocatVirtualPayment();
        List<String> idAndSecret = getAppIdAndSecret(payment);
        JSONObject body = new JSONObject();
        body.putOpt("env", payment.getEnv());
        String uploadGoods = PropApi.getQueryUploadGoods(idAndSecret, body.toString());
        List<PaopVo> paopVoList = new JSONObject(uploadGoods).getBeanList("upload_item", PaopVo.class);
        if (ObjectUtil.isNotNull(paopVoList)) {
            for (PaopVo paopVo : paopVoList) {
                AllocatVipPackage allocatVipPackage = allocatVipPackageMapper.selectById(paopVo.getId());

                if (ObjectUtil.isNotNull(allocatVipPackage)) {
                    allocatVipPackage.setItemUrl(paopVo.getItem_url())
                            .setUploadStatus(paopVo.getUpload_status())
                            .setUploadErrmsg(paopVo.getErrmsg());
                    allocatVipPackageMapper.updateById(allocatVipPackage);
                }
            }

        }

        return uploadGoods;
    }

    @Override
    public String getStartPublishGoods(String ids) {
        if (ObjectUtil.isNull(ids)) {
            throw new JeecgBootException("请选择需要批量发布道具");
        }

        AllocatVirtualPayment payment = getAllocatVirtualPayment();
        List<String> idAndSecret = getAppIdAndSecret(payment);
        List<AllocatVipPackage> allocatVipPackages = getAllocatVipPackage(ids);
        JSONObject body = new JSONObject();
        JSONArray array = new JSONArray();
        if (ObjectUtil.isNotNull(allocatVipPackages) && allocatVipPackages.size() > 0) {

            allocatVipPackages.forEach(item -> {
                if (item.getUploadStatus().equals(2)) {
                    JSONObject obj = new JSONObject();
                    obj.putOpt("id", item.getId());
                    array.add(obj);
                }
            });
        }
        body.putOpt("publish_item", array).putOpt("env", payment.getEnv());
        String res = PropApi.getStartPublishGoods(idAndSecret, body.toString());
        // 将上传的ID缓存，让定时任务检查状态
        String[] idList = ids.split(",");
        Integer tenentId = ObtainUserUtils.getLoginTenantId();
        for (String id : idList) {
            redisUtil.sSet(RedisKeyConstant.PROPERTY_PUBLISH_STATUS_TENANT_ID, tenentId);
            redisUtil.sSet(RedisKeyConstant.PROPERTY_PUBLISH_STATUS_ID_SET + tenentId, id);
        }
        // 将状态设置为上传中
        allocatVipPackageMapper.changePublishStatusBatch(Arrays.asList(idList), PropertyStatusConstant.UPLOADING);
        return res;
    }

    @Override
    public void publishGoodsTask() {
        // 检查是否有正在上传的道具
        Set<Object> tenantIds = redisUtil.sGet(RedisKeyConstant.PROPERTY_PUBLISH_STATUS_TENANT_ID);
        if (CollUtil.isEmpty(tenantIds)) {
            return;
        }
        for (Object tenantId : tenantIds) {
            String key = String.format("%s%s", RedisKeyConstant.PROPERTY_PUBLISH_STATUS_ID_SET, tenantId);
            Set<Object> ids = redisUtil.sGet(key);
            if (CollUtil.isEmpty(ids)) {
                continue;
            }
            TenantContext.setTenant(String.valueOf(tenantId));
            // 查询正在上传的道具信息
            QueryWrapper<AllocatVipPackage> wrapper = new QueryWrapper<>();
            wrapper.eq("del_flag", 0)
                    .eq("publish_status", 0);
            List<AllocatVipPackage> datas = allocatVipPackageMapper.selectList(wrapper);
            if (CollUtil.isEmpty(datas)) {
                return;
            }
            Map<String, AllocatVirtualPayment> tmpMap = new HashMap<>();
            datas.forEach(item -> {
                String mapKey = item.getTenantId() + ":" + item.getSysOrgCode();
                if (tmpMap.containsKey(mapKey)) {
                    return;
                }
                LambdaQueryWrapper<AllocatVirtualPayment> vpWrapper = new LambdaQueryWrapper<>();
                vpWrapper.eq(AllocatVirtualPayment::getTenantId, item.getTenantId())
                        .eq(AllocatVirtualPayment::getSysOrgCode, item.getSysOrgCode())
                        .eq(AllocatVirtualPayment::getDelFlag, CommonConstant.DEL_FLAG_0);
                AllocatVirtualPayment vp = allocatVirtualPaymentMapper.selectOne(vpWrapper);
                if (ObjectUtil.isNull(vp)) {
                    return;
                }
                tmpMap.put(mapKey, vp);
            });
            // 处理状态
            tmpMap.forEach((k, value) -> {
                List<String> idAndSecret = new ArrayList<>();
                idAndSecret.add(value.getAppId());
                idAndSecret.add(value.getAppSecret());
                String appKey = value.getAppKeySandbox();
                if (wechatEnv.equals(0)) {
                    appKey = value.getAppKeyFormal();
                }
                idAndSecret.add(appKey);
                JSONObject body = new JSONObject();
                body.putOpt("env", wechatEnv);
                String uploadGoods = PropApi.getQueryPublishGoods(idAndSecret, body.toString());
                JSONObject json = JSONUtil.parseObj(uploadGoods);
                if (CollUtil.isNotEmpty(json.getJSONArray("publish_item"))) {
                    json.getJSONArray("publish_item").forEach(item -> {
                        JSONObject obj = JSONUtil.parseObj(item);
                        if (obj.getInt("publish_status").equals(0)) {
                            // 上传状态如果还是为上传中的话就忽略掉
                            return;
                        }
                        log.info("检查到发布道具：{},开始更改状态", obj.getStr("id"));
                        AllocatVipPackage vipPackage = new AllocatVipPackage();
                        vipPackage.setId(obj.getStr("id"));
                        vipPackage.setPublishErrmsg(obj.getStr("errmsg"));
                        vipPackage.setPublishStatus(obj.getInt("publish_status"));
                        allocatVipPackageMapper.updateById(vipPackage);
                        redisUtil.setRemove(key, obj.getStr("id"));
                        log.info("{}状态已更改", obj.getStr("id"));
                    });
                }
            });
        }
    }

    public String publishGoods(AllocatVirtualPayment payment, List<String> idAndSecret) {
        JSONObject body = new JSONObject();
        body.putOpt("env", payment.getEnv());
        String publishGoods = PropApi.getQueryPublishGoods(idAndSecret, body.toString());
        List<PaopVo> paopVoList = new JSONObject(publishGoods).getBeanList("publish_item", PaopVo.class);

        if (ObjectUtil.isNotNull(paopVoList)) {
            paopVoList.forEach(paopVo -> {
                AllocatVipPackage allocatVipPackage = allocatVipPackageMapper.selectById(paopVo.getId());
                if (ObjectUtil.isNotNull(allocatVipPackage)) {
                    allocatVipPackage.setPublishStatus(paopVo.getPublish_status())
                            .setPublishErrmsg(paopVo.getErrmsg());
                    allocatVipPackageMapper.updateById(allocatVipPackage);
                }
            });

        }
        return publishGoods;
    }

    @Override
    public String getQueryPublishGoods() {
        AllocatVirtualPayment payment = getAllocatVirtualPayment();
        List<String> idAndSecret = getAppIdAndSecret(payment);
        return publishGoods(payment, idAndSecret);
    }

    @Override
    public List<AllocatVipPackage> vipPackageList(AllocatVipPackage vipPackage) {
        QueryWrapper<AllocatVipPackage> wrapper = new QueryWrapper<AllocatVipPackage>();
        wrapper.eq("sys_org_code", vipPackage.getSysOrgCode())
                .eq("del_flag", CommonConstant.DEL_FLAG_0)
                .orderByAsc("sort");
        return allocatVipPackageMapper.selectList(wrapper);
    }


}
