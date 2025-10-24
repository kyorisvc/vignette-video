package org.jeecg.modules.basics.publicize.mapper;

import java.util.List;

import org.jeecg.modules.basics.publicize.entity.PublicizeWithdraw;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * @Description: 提现记录
 * @Author: jeecg-boot
 * @Date:   2024-07-15
 * @Version: V1.0
 */
public interface PublicizeWithdrawMapper extends BaseMapper<PublicizeWithdraw> {

    List<PublicizeWithdraw> withdrawList(String memberId);

}
