package org.jeecg.modules.wxApi.film.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.jeecg.common.aspect.annotation.Dict;
import org.jeecg.common.system.base.entity.JeecgEntity;
import org.jeecgframework.poi.excel.annotation.Excel;

/**
 * @Description: 剧集管理
 * @Author: jeecg-boot
 * @Date: 2024-04-30
 * @Version: V1.0
 */
@Data
@TableName("bx_film_drama_series")
@ApiModel(value = "bx_film_drama_series对象", description = "剧集管理")
public class FilmDramaSeries extends JeecgEntity {

    /**
     * 剧集名称 应该是规范名称：大时代 - 第1集
     */
    @Excel(name = "剧集名称", width = 15)
    @ApiModelProperty(value = "剧集名称")
    private String name;
    /**
     * 封面
     */
    @Excel(name = "封面", width = 15)
    @ApiModelProperty(value = "封面")
    private String cover;
    /**
     * 视频大小
     */
    @Excel(name = "视频大小", width = 15)
    @ApiModelProperty(value = "视频大小")
    private String size;
    /**
     * 用来上传视频进行绑定的，这个时候还没有下面提审之后才有的剧目ID
     */
    @Excel(name = "绑定的剧目ID", width = 15)
    @ApiModelProperty(value = "绑定的剧目ID")
    private String foreignKey;
    /**
     * 同步状态，0-未同步，1-同步中，2-已同步，3-同步失败，4-同步异常
     */
    @ApiModelProperty(value = "同步状态，0-未同步，1-同步中，2-已同步，3-同步失败，4-同步异常")
    @Dict(dicCode = "upload_status")
    private String uploadStatus;
    @ApiModelProperty(value = "同步异常信息")
    private String errorMsg;
    @ApiModelProperty(value = "同步媒资成功时返回的媒资ID")
    private Integer mediaId;
    /**
     * 剧目id,
     * 为什么有两个剧目ID，是因为这个剧目ID是剧目提审之后才会有的，上面那个是本地关联的
     */
    @Excel(name = "剧目id", width = 15)
    @ApiModelProperty(value = "剧目id")
    private String filmDramaId;
    /**
     * 总集数
     */
    @Excel(name = "总集数", width = 15)
    @ApiModelProperty(value = "总集数")
    private Integer totalEpisodes;
    /**
     * 剧集集数
     */
    @Excel(name = "剧集集数", width = 15)
    @ApiModelProperty(value = "剧集集数")
    private String dramaSeries;
    /**
     * 价格
     */
    @Excel(name = "价格", width = 15)
    @ApiModelProperty(value = "价格")
    private java.math.BigDecimal price;
    /**
     * 视频地址
     */
    @Excel(name = "视频地址", width = 15)
    @ApiModelProperty(value = "视频地址")
    private String videoUrl;
    /**
     * 播放虚拟次数
     */
    @Excel(name = "播放虚拟次数", width = 15)
    @ApiModelProperty(value = "播放虚拟次数")
    private Integer playUnreal;
    /**
     * 短剧状态（1-上架,0-下架)
     */
    @Excel(name = "短剧状态", width = 15, dicCode = "drama_status")
    @ApiModelProperty(value = "短剧状态")
    @Dict(dicCode = "drama_status")
    private String dramaStatus;
    /**
     * 排序
     */
    @Excel(name = "排序", width = 15)
    @ApiModelProperty(value = "排序")
    private Integer sort;
    /**
     * 租户ID
     */
    @Excel(name = "租户ID", width = 15)
    @ApiModelProperty(value = "租户ID")
    private Integer tenantId;
    /**
     * 删除状态(0-正常,1-已删除)
     */
    @Excel(name = "删除状态", width = 15, dicCode = "del_flag")
    @ApiModelProperty(value = "删除状态")
    @TableLogic
    private Integer delFlag;
    /**
     * 备注
     */
    @Excel(name = "备注", width = 15)
    @ApiModelProperty(value = "备注")
    private String remarks;
    /**
     * 审核状态(0-未审核，1-审核中,2-审核通过，3-审核失败，4-审核异常)
     */
    @Excel(name = "审核状态", width = 15, dicCode = "auditing_status")
    @ApiModelProperty(value = "审核状态")
    @Dict(dicCode = "auditing_status")
    private String auditingStatus;
    /**
     * 部门编码
     */
    @Excel(name = "部门编码", width = 25)
    @ApiModelProperty(value = "部门编码")
    private java.lang.String sysOrgCode;
    /**
     * 点赞虚拟次数
     */
    @Excel(name = "点赞虚拟次数", width = 15)
    @ApiModelProperty(value = "点赞虚拟次数")
    private Integer likeUnreal;
    /**
     * 收藏虚拟次数
     */
    @Excel(name = "收藏虚拟次数", width = 15)
    @ApiModelProperty(value = "收藏虚拟次数")
    private Integer collectUnreal;
    /**
     * 转发虚拟次数
     */
    @Excel(name = "转发虚拟次数", width = 15)
    @ApiModelProperty(value = "转发虚拟次数")
    private Integer transmitUnreal;


    /**
     * 绑定的视频资源表ID
     */
    @Excel(name = "绑定的视频资源表ID", width = 15)
    @ApiModelProperty(value = "绑定的视频资源表ID")
    private String videoId;


    /**
     * 播放次数
     */
    @Excel(name = "播放次数", width = 15)
    @ApiModelProperty(value = "播放次数")
    @TableField(exist = false)
    private Integer playSecond;
    /**
     * 点赞次数
     */
    @Excel(name = "点赞次数", width = 15)
    @ApiModelProperty(value = "点赞次数")
    @TableField(exist = false)
    private Integer likeSecond;
    /**
     * 收藏次数
     */
    @Excel(name = "收藏次数", width = 15)
    @ApiModelProperty(value = "收藏次数")
    @TableField(exist = false)
    private Integer collectSecond;
    /*剧目名称*/
    @Excel(name = "剧目名称", width = 15)
    @ApiModelProperty(value = "剧目名称")
    @TableField(exist = false)
    private String dramaName;//剧目名称
    /*制片方名称*/
    @Excel(name = "制片方名称", width = 15)
    @ApiModelProperty(value = "制片方名称")
    @TableField(exist = false)
    private String producerName;

    //解锁模式(1-广告解锁,2-付费解锁)
    @ApiModelProperty(value = "解锁模式")
    @TableField(exist = false)
    @Dict(dicCode = "unlock_mode")
    private String unlockMode;
    //解锁集数
    @ApiModelProperty(value = "解锁集数")
    @TableField(exist = false)
    private Integer unlockNumber;
    /**
     * 解锁结束剧集
     */
    @ApiModelProperty(value = "解锁结束剧集")
    @TableField(exist = false)
    private Integer unlockFreeEnd;
    /**
     * 解锁状态（1.免费，2.广告解锁，3.付费解锁）
     */
    @ApiModelProperty(value = "解锁状态")
    @TableField(exist = false)
    private Integer unlockStatus;


    /**
     * 播放次数总
     */
    @TableField(exist = false)
    private String playTotal;
    /**
     * 点赞次数总
     */
    @TableField(exist = false)
    private String likeTotal;
    /**
     * 收藏次数总
     */
    @TableField(exist = false)
    private String collectTotal;

    @TableField(exist = false)
    private String seriesKmp;

}
