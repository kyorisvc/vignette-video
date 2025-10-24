package org.jeecg.modules.wxApi.film.entity;

import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.jeecg.common.system.base.entity.JeecgEntity;
import org.jeecgframework.poi.excel.annotation.Excel;

/**
 * 演员表
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("bx_film_drama_actor")
@ApiModel(value = "FilmDramaActor", description = "剧目演员信息")
public class FilmDramaActor extends JeecgEntity {

    @Excel(name = "演员照片", width = 15)
    @ApiModelProperty(value = "演员照片")
    private String actorAvatar;

    @Excel(name = "演员姓名", width = 15)
    @ApiModelProperty(value = "演员姓名")
    private String actorName;

    @Excel(name = "演员角色", width = 15)
    @ApiModelProperty(value = "演员角色")
    private String actorRole;

    @Excel(name = "演员简介", width = 15)
    @ApiModelProperty(value = "演员简介")
    private String actorIntroduce;

    @ApiModelProperty(value = "关联剧目ID")
    private String dramaId;

    @ApiModelProperty(value = "关联剧目本地ID")
    private String foreignKey;

    /**
     * 部门编码
     */
    @Excel(name = "部门编码", width = 25)
    @ApiModelProperty(value = "部门编码")
    private java.lang.String sysOrgCode;

    /**
     * 删除状态(0-正常,1-已删除)
     */
    @Excel(name = "删除状态", width = 15, dicCode = "del_flag")
    @ApiModelProperty(value = "删除状态")
    @TableLogic
    private Integer delFlag;

    /**
     * 租户ID
     */
    @Excel(name = "租户ID", width = 15)
    @ApiModelProperty(value = "租户ID")
    private Integer tenantId;
}
