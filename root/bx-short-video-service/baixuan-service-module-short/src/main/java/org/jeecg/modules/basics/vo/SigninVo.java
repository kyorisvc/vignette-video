package org.jeecg.modules.basics.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.jeecg.common.aspect.annotation.Dict;
import org.jeecgframework.poi.excel.annotation.Excel;

@Data
public class SigninVo {

    @ApiModelProperty(value = "会员id")
    public String memberId;
    @ApiModelProperty(value = "部门编号")
    public String sysOrgCode;
    @ApiModelProperty(value = "签到id")
    public String signInId;
    @ApiModelProperty(value = "币值数量")
    public Integer currencyQuantity;
    @ApiModelProperty(value = "任务键值")
    private String taskKey;
    @ApiModelProperty(value = "兑换商品id")
    private String goodsId;
    @ApiModelProperty(value = "真实姓名")
    private String realName;
    @ApiModelProperty(value = "联系电话")
    private String phone;
    @ApiModelProperty(value = "地区")
    private String area;
    @ApiModelProperty(value = "详细地址")
    private String address;
    @ApiModelProperty(value = "所属平台(1.微信,2.快手,3.抖音,4.H5/APP)")
    private Integer owningPlatform;;

}
