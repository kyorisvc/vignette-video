package org.jeecg.modules.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.jeecg.modules.system.entity.SysFormFile;
import org.jeecg.modules.system.vo.BxAllocatStorageConfigVo;

/**
 * @Description: 表单评论文件
 * @Author: jeecg-boot
 * @Date: 2022-07-21
 * @Version: V1.0
 */
public interface SysFormFileMapper extends BaseMapper<SysFormFile> {

    BxAllocatStorageConfigVo getBxAllocatStorageConfig(@Param("tenantId") String tenantId,
                                                       @Param("sysOrgCode") String sysOrgCode);
}
