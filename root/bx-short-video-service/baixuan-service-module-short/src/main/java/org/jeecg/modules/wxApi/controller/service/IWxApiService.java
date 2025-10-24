package org.jeecg.modules.wxApi.controller.service;

import org.jeecg.common.api.vo.Result;
import org.jeecg.modules.basics.member.entity.FilmDramaMember;
import org.jeecg.modules.basics.vo.WxDramaSeriesSecondVo;
import org.jeecg.modules.wxApi.vo.DramaMemberVo;
import org.jeecg.modules.wxApi.vo.RechargeVo;
import org.jeecg.modules.wxApi.vo.VirtualPaymentVo;
import org.jeecg.modules.wxApi.vo.WxPaymentVo;

/**
 * @Description: 消费订单
 * @Author: jeecg-boot
 * @Date:   2024-05-09
 * @Version: V1.0
 */
public interface IWxApiService {

    //微信授权登录
    FilmDramaMember filmDramaMemberAdd(DramaMemberVo dramaMemberVo) throws Exception;
    Result<?> buyDramaSeries(WxDramaSeriesSecondVo rechargeVo);

    void virtualPaymentPackage(VirtualPaymentVo virtualPaymentVo);

    void rechargePackage(RechargeVo rechargeVo, WxPaymentVo wxPaymentVo);

    void rechargeVip(RechargeVo rechargeVo, WxPaymentVo wxPaymentVo);

    VirtualPaymentVo virtualPaymentVip(VirtualPaymentVo virtualPaymentVo);
}
