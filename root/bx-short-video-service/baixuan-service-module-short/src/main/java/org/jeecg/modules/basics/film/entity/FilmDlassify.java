package org.jeecg.modules.basics.film.entity;

import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;
import org.jeecg.common.aspect.annotation.Dict;
import org.jeecg.common.system.base.entity.JeecgEntity;
import org.jeecgframework.poi.excel.annotation.Excel;

/**
 * @Description: 影片分类
 * @Author: jeecg-boot
 * @Date: 2024-05-02
 * @Version: V1.0
 */
@Data
@TableName("bx_film_classify")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value = "bx_film_classify对象", description = "影片分类")
public class FilmDlassify extends JeecgEntity {

    /**
     * 分类名称
     */
    @Excel(name = "分类名称", width = 15)
    @ApiModelProperty(value = "分类名称")
    private String classifyName;
    /**
     * 分类状态（1-启用显示,0-禁用隐藏)
     */
    @Excel(name = "分类状态", width = 15, dicCode = "classify_status")
    @ApiModelProperty(value = "分类状态")
    @Dict(dicCode = "classify_status")
    private String classifyStatus;
    /**
     * 分类描述
     */
    @Excel(name = "分类描述", width = 15)
    @ApiModelProperty(value = "分类描述")
    private String classifyDescribe;
    /**
     * 租户ID
     */
    @Excel(name = "租户ID", width = 15)
    @ApiModelProperty(value = "租户ID")
    private Integer tenantId;
    /**
     * 排序
     */
    @Excel(name = "排序", width = 15)
    @ApiModelProperty(value = "排序")
    private Integer sort;
    /**
     * 删除状态(0-正常,1-已删除)
     */
    @Excel(name = "删除状态", width = 15, dicCode = "del_flag")
    @ApiModelProperty(value = "删除状态")
    @TableLogic
    private Integer delFlag;
    /**
     * 部门编码
     */
    @Excel(name = "部门编码", width = 25)
    @ApiModelProperty(value = "部门编码")
    private java.lang.String sysOrgCode;
}
