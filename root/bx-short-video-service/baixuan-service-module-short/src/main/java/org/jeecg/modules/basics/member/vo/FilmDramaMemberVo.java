package org.jeecg.modules.basics.member.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;
import org.jeecg.modules.basics.member.entity.FilmDramaMember;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
public class FilmDramaMemberVo extends FilmDramaMember {

    /**会员背景*/
    @TableField(exist = false)
    private String backgRound;
    /**会员图标*/
    @TableField(exist = false)
    private String backgLogo;
    /**引导描述*/
    @TableField(exist = false)
    private String remarks;
    /**是否开通会员*/
    @TableField(exist = false)
    private String activate;
    /**传值币名*/
    @TableField(exist = false)
    private String currencyName;
    /**会员头像*/
    @TableField(exist = false)
    private String themeLogo;
    /**头像背景*/
    @TableField(exist = false)
    private String avatarLogo;
    /**是否开放会员充值*/
    @TableField(exist = false)
    private Boolean rechargeVal;

}
