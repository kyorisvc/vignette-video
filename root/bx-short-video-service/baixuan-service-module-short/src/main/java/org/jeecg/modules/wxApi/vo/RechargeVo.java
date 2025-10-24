package org.jeecg.modules.wxApi.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.jeecgframework.poi.excel.annotation.Excel;

@Data
public class RechargeVo {

    @ApiModelProperty(value = "充值id")
    private String rechargeId;//充值id 即是套餐id
    @ApiModelProperty(value = "会员id")
    private String memberId;//会员id

    private String traCode;//微信交易单号
    @ApiModelProperty(value = "openId")
    private String openId;//微信支付账号

    @ApiModelProperty(value = "剧目id")
    private String dramaId;//剧目id
    @ApiModelProperty(value = "剧集id")
    private String seriesId;//剧集id
    @ApiModelProperty(value = "剧集集数")
    private String seriesSeries;//剧集集数
    @ApiModelProperty(value = "消费类型")
    private Integer payType;//消费类型(1-单集,2-广告解锁,3-VIP会员)
    @ApiModelProperty(value = "支付类型(1-APP支付,2-JSAPI支付,3-Native支付,4-H5支付)")
    private Integer platformType;//支付类型(1-APP支付,2-JSAPI支付,3-Native支付,4-H5支付)
    @ApiModelProperty(value = "支付方式")
    private String payMethod;//支付方式
    @ApiModelProperty(value = "支付平台类型(1.小程序,2.公众号)")
    private Integer runProgramType;//支付平台类型(1.小程序,2.公众号)

    /**
     * 租户ID
     */
    @ApiModelProperty(value = "租户ID")
    private Integer tenantId;
    /**
     * 部门编码
     */
    @ApiModelProperty(value = "部门编码")
    private java.lang.String sysOrgCode;
    /**
     * 部门编码
     */
    @ApiModelProperty(value = "微信登录code")
    private java.lang.String code;

    /**会员名称*/
    private String memberName;

    @ApiModelProperty(value = "解锁状态")
    private Boolean unlockState;//解锁状态

}
