package org.jeecg.modules.wxApi.allocat.service;

import org.jeecg.modules.wxApi.allocat.entity.AllocatOfficialAccount;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * @Description: 微信公众号配置
 * @Author: jeecg-boot
 * @Date:   2024-07-24
 * @Version: V1.0
 */
public interface IAllocatOfficialAccountService extends IService<AllocatOfficialAccount> {

    AllocatOfficialAccount infoByDepartId(String departId);

}
