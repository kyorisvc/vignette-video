package org.jeecg.modules.basics.publicize.service;

import org.jeecg.modules.basics.publicize.entity.PublicizeWithdraw;
import org.jeecg.modules.basics.publicize.vo.PublicizeWithdrawVo;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * @Description: 提现记录
 * @Author: jeecg-boot
 * @Date:   2024-07-15
 * @Version: V1.0
 */
public interface IPublicizeWithdrawService extends IService<PublicizeWithdraw> {

    void addPublicizeWithdraw(PublicizeWithdrawVo publicizeWithdrawVo);

    List<PublicizeWithdraw> withdrawList(String memberId);
}
