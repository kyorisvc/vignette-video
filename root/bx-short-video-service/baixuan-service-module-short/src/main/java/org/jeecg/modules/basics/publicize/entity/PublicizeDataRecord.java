package org.jeecg.modules.basics.publicize.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;
import org.jeecg.common.system.base.entity.JeecgEntity;
import org.jeecgframework.poi.excel.annotation.Excel;

import java.math.BigDecimal;

/**
 * @Description: 推广数据记录
 * @Author: jeecg-boot
 * @Date:   2024-07-19
 * @Version: V1.0
 */
@Data
@TableName("bx_publicize_data_record")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value="bx_publicize_data_record对象", description="推广数据记录")
public class PublicizeDataRecord extends JeecgEntity {

	/**数据id*/
	@Excel(name = "数据id", width = 15)
    @ApiModelProperty(value = "数据id")
	private String dataId;
	/**任务id*/
	@Excel(name = "任务id", width = 15)
    @ApiModelProperty(value = "任务id")
	private String taskId;
	/**任务名称*/
	@Excel(name = "任务名称", width = 15)
    @ApiModelProperty(value = "任务名称")
	private String taskName;
	/**剧目ID*/
	@Excel(name = "剧目ID", width = 15)
    @ApiModelProperty(value = "剧目ID")
	private String dramaId;
	/**剧目名称*/
	@Excel(name = "剧目名称", width = 15)
    @ApiModelProperty(value = "剧目名称")
	private String dramaName;
	/**剧目海报*/
	@Excel(name = "剧目海报", width = 15)
	@ApiModelProperty(value = "剧目海报")
	private String dramaPoster;
	/**删除状态(0-正常,1-删除)*/
	@Excel(name = "删除状态", width = 15, dicCode = "del_flag")
	@ApiModelProperty(value = "删除状态")
	@TableLogic
	private Integer delFlag;
	/**租户ID*/
	@Excel(name = "租户ID", width = 15)
    @ApiModelProperty(value = "租户ID")
	private Integer tenantId;
	/**所属部门*/
	@Excel(name = "所属部门", width = 15)
    @ApiModelProperty(value = "所属部门")
	private String sysOrgCode;

	@ApiModelProperty(value = "会员ID")
	@TableField(exist = false)
	private String memberId;
	@ApiModelProperty(value = "一级佣比")
	@TableField(exist = false)
	private BigDecimal oneLevelRatio;
	@ApiModelProperty(value = "二级佣比")
	@TableField(exist = false)
	private BigDecimal twoLevelRatio;
	@ApiModelProperty(value = "分成金额")
	@TableField(exist = false)
	private BigDecimal divideAmount;
	@ApiModelProperty(value = "消费人数")
	@TableField(exist = false)
	private Integer consumeNumber;
	@ApiModelProperty(value = "推广人数")
	@TableField(exist = false)
	private Integer publicizeNumber;

}
