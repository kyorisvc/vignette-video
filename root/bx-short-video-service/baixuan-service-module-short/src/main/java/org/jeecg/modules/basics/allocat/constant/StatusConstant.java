package org.jeecg.modules.basics.allocat.constant;

public interface StatusConstant {


    /**
     * 支付开关
     */
    Integer PAY_STATUS_START = 1;//启动
    Integer PAY_STATUS_DISABLE = 2;//禁用

    //签到福利配置通用状态
    Integer SIGNIN_PUBLIC_STATUS_Y = 1;//启动
    Integer SIGNIN_PUBLIC_STATUS_N = 0;//禁用



    //抖音支付交易规则标签组
    String TAG_GROUP_ID = "tag_group_7272625659888041996";//交易规则标签组
    Integer TAG_GROUP_TYPE_VIP = 402;//交易商品类型（会员-402，虚拟币-403）
    Integer TAG_GROUP_TYPE_XLB = 403;//交易商品类型（会员-402，虚拟币-403）

    //快手支付商品类型

    Integer GROUP_TYPE_KWAI_VIP = 1273;//商品类型（娱乐会员：1273， ）

}
