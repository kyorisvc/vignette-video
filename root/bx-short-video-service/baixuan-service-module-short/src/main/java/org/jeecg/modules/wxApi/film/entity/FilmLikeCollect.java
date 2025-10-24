package org.jeecg.modules.wxApi.film.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;
import org.jeecg.common.system.base.entity.JeecgEntity;
import org.jeecgframework.poi.excel.annotation.Excel;

/**
 * @Description: 点赞收藏
 * @Author: jeecg-boot
 * @Date: 2024-05-16
 * @Version: V1.0
 */
@Data
@TableName("bx_film_like_collect")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value = "bx_film_like_collect对象", description = "点赞收藏")
public class FilmLikeCollect extends JeecgEntity {

    /**
     * 会员ID
     */
    @Excel(name = "会员ID", width = 15)
    @ApiModelProperty(value = "会员ID")
    private String memberId;
    /**
     * 剧目/剧集id
     */
    @Excel(name = "剧目/剧集id", width = 15)
    @ApiModelProperty(value = "剧目/剧集id")
    private String dataId;
    /**
     * 数据类型(1-收藏,2-点赞)
     */
    @Excel(name = "数据类型(1-收藏,2-点赞)", width = 15)
    @ApiModelProperty(value = "数据类型(1-收藏,2-点赞)")
    private Integer dataType;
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

    @TableField(exist = false)
    private String totalPlay;
}
