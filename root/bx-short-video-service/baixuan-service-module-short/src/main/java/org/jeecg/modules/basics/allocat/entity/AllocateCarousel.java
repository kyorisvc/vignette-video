package org.jeecg.modules.basics.allocat.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.jeecg.common.system.base.entity.JeecgEntity;
import org.jeecgframework.poi.excel.annotation.Excel;

import java.io.Serializable;

@Data
@TableName("bx_allocate_carousel")
@ApiModel(value="分配轮播图", description="分配轮播图")
public class AllocateCarousel extends JeecgEntity implements Serializable {


    @ApiModelProperty(value="轮播图标识", name="identifier", required=true)
    private Integer identifier;

    @ApiModelProperty(value="轮播标题", name="title", required=true)
    private String title;

    @ApiModelProperty(value="关联剧目id", name="DramaId", required=true)
    private String dramaId;

    @ApiModelProperty(value="设置排序", name="displayOrder", required=true)
    private Integer sort;

    @ApiModelProperty(value="轮播状态 0 禁用 1 启用", name="status", required=true)
    private Integer status;

    @ApiModelProperty(value="轮播图地址", name="url", required=true)
    private String url;

    @ApiModelProperty(value="轮播图位置 0 首页", name="position", required=true)
    private Integer position;


    @Excel(name = "部门编码", width = 25)
    @ApiModelProperty(value = "部门编码")
    private java.lang.String sysOrgCode;
    /**
     * 租户ID
     */
    @Excel(name = "租户ID", width = 15)
    @ApiModelProperty(value = "租户ID")
    private Integer tenantId;

    /**
     * 删除状态(0-正常,1-已删除)
     */
    @ApiModelProperty(value = "删除状态")
    @TableLogic
    private Integer delFlag;

    @TableField(exist = false)
    private String identifierStr;

    @TableField(exist = false)
    private String statusStr;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}
