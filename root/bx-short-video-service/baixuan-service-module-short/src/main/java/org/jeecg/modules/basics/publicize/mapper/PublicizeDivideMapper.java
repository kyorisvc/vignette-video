package org.jeecg.modules.basics.publicize.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Param;
import org.jeecg.modules.basics.publicize.entity.PublicizeDivide;
import org.jeecg.modules.basics.publicize.vo.PublicizeDivideVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * @Description: 分成记录
 * @Author: jeecg-boot
 * @Date:   2024-07-15
 * @Version: V1.0
 */
public interface PublicizeDivideMapper extends BaseMapper<PublicizeDivide> {

    PublicizeDivide selectDivideById(String id);

    PublicizeDivideVo getWithdrawAmount(String memberId);

    List<PublicizeDivide> publicizeDivideList(String memberId);

    void updateSettleAccountsStateBatch(@Param("list") List<String> ids,@Param("updateBy") String updateBy,
                                        @Param("sysOrgCode") String sysOrgCode);

    void updateSettleAccountsStateAll(@Param("updateBy") String updateBy,@Param("sysOrgCode") String sysOrgCode);
}
