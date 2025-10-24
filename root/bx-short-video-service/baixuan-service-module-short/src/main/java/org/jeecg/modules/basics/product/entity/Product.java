package org.jeecg.modules.basics.product.entity;

import com.baomidou.mybatisplus.annotation.TableLogic;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.jeecg.common.aspect.annotation.Dict;
import org.jeecg.common.system.base.entity.JeecgEntity;


@Data
@EqualsAndHashCode(callSuper = false)
public class Product extends JeecgEntity {

    @ApiModelProperty(value = "产品名称")
    private String name;
    @ApiModelProperty(value = "排序标识，越小越好")
    private Integer sort;
    @ApiModelProperty(value = "创建时间")
    @Dict(dicCode = "proCategory")
    private Integer category;
    @ApiModelProperty(value = "产品简介")
    private String introduce;
    @ApiModelProperty(value = "产品详情，富文本格式")
    private String detail;
    @TableLogic
    @ApiModelProperty(value = "删除标识")
    private Integer delFlag;
}
