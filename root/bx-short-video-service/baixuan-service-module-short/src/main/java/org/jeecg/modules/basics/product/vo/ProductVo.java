package org.jeecg.modules.basics.product.vo;

import com.baomidou.mybatisplus.annotation.TableLogic;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.jeecg.common.aspect.annotation.Dict;
import org.jeecg.common.system.base.entity.JeecgEntity;

import javax.validation.constraints.NotBlank;
import java.io.Serializable;

@Data
@EqualsAndHashCode(callSuper = false)
public class ProductVo extends JeecgEntity implements Serializable {


    @NotBlank(message = "产品名称不能为空")
    private String name;
    private Integer sort;
    @NotBlank(message = "产品种类不能为空")
    private Integer category;
    @NotBlank(message = "产品简介不能为空")
    private String introduce;
    @NotBlank(message = "产品详情不能为空")
    private String detail;
    private Integer delFlag;
}
