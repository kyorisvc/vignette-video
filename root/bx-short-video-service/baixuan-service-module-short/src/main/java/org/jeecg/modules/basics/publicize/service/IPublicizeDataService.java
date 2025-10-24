package org.jeecg.modules.basics.publicize.service;

import org.jeecg.modules.basics.publicize.entity.PublicizeData;
import com.baomidou.mybatisplus.extension.service.IService;
import org.jeecg.modules.basics.vo.PublicizeDataVo;

import java.util.List;

/**
 * @Description: 推广数据
 * @Author: jeecg-boot
 * @Date:   2024-07-15
 * @Version: V1.0
 */
public interface IPublicizeDataService extends IService<PublicizeData> {

    PublicizeData addPublicizeData(PublicizeDataVo publicizeDataVo);

    PublicizeData getPublicizeData(String sysOrgCode, String memberId);

    List<PublicizeData> publicizeDataList(PublicizeData publicizeData);

    void publicizeDataEdit(PublicizeDataVo publicizeDataVo);
}
