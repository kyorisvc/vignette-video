package org.jeecg.modules.wxApi.film.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.jeecg.common.aspect.annotation.Dict;
import org.jeecg.common.system.base.entity.JeecgEntity;
import org.jeecgframework.poi.excel.annotation.Excel;

/**
 * @Title:
 * @author: c_huan
 * @date: 2024/5/20 0020 23:06
 * @Version: 1.0
 * @apiNote: 视频授权实体
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("bx_film_drama_empower")
public class FilmDramaEmpower extends JeecgEntity {

    @ApiModelProperty(value = "授权的剧目ID")
    private Integer dramaId;
    @ApiModelProperty(value = "被授权的小程序ID")
    private String appId;
    @ApiModelProperty(value = "被授权的小程序名称")
    private String appName;
    @ApiModelProperty(value = "被授权的公司名称")
    private String company;
    @ApiModelProperty(value = "联系电话")
    private String phone;
    @ApiModelProperty(value = "授权开始日期")
    private String startDate;
    @ApiModelProperty(value = "授权结束日期")
    private String endDate;
    @ApiModelProperty(value = "授权状态，1-已授权，0-取消授权，2-授权异常")
    private String status;
    @ApiModelProperty(value = "分组ID")
    private String groupId;
    @ApiModelProperty(value = "授权异常信息")
    private String errmsg;


    /**
     * 租户ID
     */
    @Excel(name = "租户ID", width = 15)
    @ApiModelProperty(value = "租户ID")
    private Integer tenantId;
    /**
     * 所属部门
     */
    @Excel(name = "所属部门", width = 15)
    @ApiModelProperty(value = "所属部门")
    private String sysOrgCode;
    /**
     * 删除状态(1-正常,0-已删除)
     */
    @Excel(name = "删除状态(1-正常,0-已删除)", width = 15)
    @ApiModelProperty(value = "删除状态(1-正常,0-已删除)")
    private Integer delFlag;
}
