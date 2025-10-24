package org.jeecg.modules.basics.publicize.entity;

import java.io.Serializable;
import java.util.Date;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.jeecg.common.aspect.annotation.Dict;
import org.jeecg.common.system.base.entity.JeecgEntity;
import org.springframework.format.annotation.DateTimeFormat;
import org.jeecgframework.poi.excel.annotation.Excel;

/**
 * @Description: 推广记录
 * @Author: jeecg-boot
 * @Date:   2024-07-15
 * @Version: V1.0
 */
@Data
@TableName("bx_publicize_record")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value="bx_publicize_record对象", description="推广记录")
public class PublicizeRecord extends JeecgEntity {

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
	/**绑定状态（1.已绑定，2.已解绑）*/
	@Excel(name = "绑定状态", width = 15, dicCode = "bind_state")
	@ApiModelProperty(value = "绑定状态")
	@Dict(dicCode = "bind_state")
	private Integer bindState;
	/**绑定会员ID*/
	@Excel(name = "绑定会员ID", width = 15)
    @ApiModelProperty(value = "绑定会员ID")
	private String bindMemberId;
	/**绑定会员昵称*/
	@Excel(name = "绑定会员昵称", width = 15)
    @ApiModelProperty(value = "绑定会员昵称")
	private String bindMemberName;
	/**会员ID*/
	@Excel(name = "会员ID", width = 15)
    @ApiModelProperty(value = "会员ID")
	private String memberId;
	/**会员昵称*/
	@Excel(name = "会员昵称", width = 15)
    @ApiModelProperty(value = "会员昵称")
	private String memberName;
	/**绑定时间*/
	@Excel(name = "绑定时间", width = 20, format = "yyyy-MM-dd HH:mm:ss")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "绑定时间")
	private Date bindTime;
	/**解绑时间*/
	@Excel(name = "解绑时间", width = 20, format = "yyyy-MM-dd HH:mm:ss")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "解绑时间")
	private Date unbindTime;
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
}
