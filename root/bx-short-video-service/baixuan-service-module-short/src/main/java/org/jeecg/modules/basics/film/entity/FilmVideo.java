package org.jeecg.modules.basics.film.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.jeecg.common.system.base.entity.JeecgEntity;
import org.jeecgframework.poi.excel.annotation.Excel;

/**
 * @Title:
 * @author: c_huan
 * @date: 2024/5/20 0020 23:06
 * @Version: 1.0
 * @apiNote: 视频资源文件
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("bx_film_video")
public class FilmVideo extends JeecgEntity {


    @ApiModelProperty(value = "视频名称")
    private String videoName;
    @ApiModelProperty(value = "视频链接")
    private String link;
    @ApiModelProperty(value = "视频封面")
    private String poster;
    @ApiModelProperty(value = "视频大小")
    private String size;
    @ApiModelProperty(value = "归属剧目ID")
    private String belongId;
    @ApiModelProperty(value = "第几集")
    private String dramaSeries;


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
