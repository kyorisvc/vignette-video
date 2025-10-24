package org.jeecg.modules.basics.common.vo;

import lombok.Data;

/**
 * 剧目演员信息
 */
@Data
public class MeiziDramaActorVo {

    /**
     * 演员姓名
     */
    private String name;

    /**
     * 演员照片临时素材ID
     */
    private String photoMaterialId;
    /**
     * 饰演角色，格式要求：可填写30个字符，支持输入中文、英文及，。；”“？、—《》！（）-·
     */
    private String role;

    /**
     * 演员简介，填写内容可参考：生日、星座、籍贯、身高、毕业院校、历史/代表作品、获奖信息、成就等(以上要素需至少满足3项或涵盖任一要素且不少于20字）。
     * 格式要求：可填写100个字符，支持输入中文、英文、阿拉伯数字及，。：；“”？、—《》！（）-·
     */
    private String profile;
}
