package org.jeecg.modules.basics.film.entity;

import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.jeecg.common.system.base.entity.JeecgEntity;

/**
 * 基础剧目演员表，bx_film_drama_actor这张表是微信专用的，不好动
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("bx_film_video_actor")
public class FilmVideoActor extends JeecgEntity {

    @ApiModelProperty(value = "演员照片")
    private String actorAvatar;

    @ApiModelProperty(value = "演员姓名")
    private String actorName;

    @ApiModelProperty(value = "演员角色")
    private String actorRole;

    @ApiModelProperty(value = "演员简介")
    private String actorIntroduce;

    @ApiModelProperty(value = "关联的基础剧目ID")
    private String baseFilmId;

    /**
     * 部门编码
     */
    @ApiModelProperty(value = "部门编码")
    private java.lang.String sysOrgCode;

    /**
     * 删除状态(0-正常,1-已删除)
     */
    @ApiModelProperty(value = "删除状态")
    @TableLogic
    private Integer delFlag;

    /**
     * 租户ID
     */
    @ApiModelProperty(value = "租户ID")
    private Integer tenantId;
}
