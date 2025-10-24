package org.jeecg.modules.basics.allocat.mapper;

import org.apache.ibatis.annotations.Param;
import org.jeecg.modules.basics.allocat.entity.AllocatVipPackage;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

/**
 * @Description: 套餐管理
 * @Author: jeecg-boot
 * @Date:   2024-04-24
 * @Version: V1.0
 */
public interface AllocatVipPackageMapper extends BaseMapper<AllocatVipPackage> {

    List<AllocatVipPackage> listAllVipPackage(AllocatVipPackage vipPackage);

    void deleteVipPackageById(String id);

    void deleteVipPackageByIds(List<String> idsList);

    void changeUploadStatusBatch(@Param("list") List<String> list, @Param("status") Integer status);

    void changePublishStatusBatch(@Param("list") List<String> list, @Param("status") Integer status);
}
