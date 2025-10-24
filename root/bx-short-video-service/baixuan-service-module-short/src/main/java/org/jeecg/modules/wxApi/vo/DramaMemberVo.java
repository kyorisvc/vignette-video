package org.jeecg.modules.wxApi.vo;

import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;
import org.jeecgframework.poi.excel.annotation.Excel;

@Data
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
public class DramaMemberVo {

    @ApiModelProperty(value = "AppID")
    private String appId;
    @ApiModelProperty(value = "AppSecret")
    private String appSecret;
    @ApiModelProperty(value = "登录code")
    private String code;
    @ApiModelProperty(value = "登录openid")
    private String weixinOpenid;
    @ApiModelProperty(value = "登录会话KEY")
    private String sessionKey;
    @ApiModelProperty(value = "登录账号")
    private String accountNumber;
    @ApiModelProperty(value = "登录密码")
    private String password;
    @ApiModelProperty(value = "登录验证码")
    private String logonCode;
    @ApiModelProperty(value = "部门编码")
    private String sysOrgCode;

}
