package org.jeecg.modules.system.rule;

import java.util.Arrays;
import java.util.List;

/**
 * 当组织节点父节点被修改时，业务表中的标识都得变，这个类就记录了哪些表需要跟着变
 */
public class DepartParentChangeRule {

    public static final List<String> TABLE_LIST = Arrays.asList(
            "bx_allocat_function",
            "bx_allocat_member",
            "bx_allocat_program",
            "bx_allocat_protocol",
            "bx_allocat_recharge",
            "bx_allocat_recharge_package",
            "bx_allocat_storage",
            "bx_allocat_system",
            "bx_allocat_vip_equity",
            "bx_allocat_vip_package",
            "bx_allocat_virtual_payment",
            "bx_allocat_wx_payment",
            "bx_film_classify",
            "bx_film_drama",
            "bx_film_drama_series",
            "bx_film_drama_series_second",
            "bx_film_drama_member",
            "bx_order_account_recharge",
            "bx_order_pay_recharge",
            "bx_order_vip_recharge",
            "bx_film_like_collect",
            "bx_film_view_history",
            "bx_publicize_task",
            "bx_publicize_record",
            "bx_publicize_divide",
            "bx_publicize_withdraw",
            "bx_publicize_data",
            "bx_publicize_data_record",
            "bx_allocat_official_account",
            "bx_publicize_illustrate",
            "bx_allocat_tiktok",
            "bx_allocat_dy_payment",
            "bx_allocat_kwai",
            "bx_allocat_kwai_payment",
            "bx_allocat_signin_welfare",
            "bx_signin_manage",
            "bx_signin_task",
            "bx_signin_goods",
            "bx_signin_welfare",
            "bx_signin_goods_exchange",
            "bx_signin_currency_exchange",
            "bx_signin_member_infor",
            "bx_douyin_drama_series_second",
            "bx_douyin_like_collect",
            "bx_douyin_view_history"
    );

}
