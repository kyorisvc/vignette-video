package org.jeecg.modules.basics.order.util;


import cn.hutool.core.util.ObjectUtil;
import org.apache.commons.lang3.time.DateFormatUtils;
import org.jeecg.modules.basics.order.constant.OrderConstant;

import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class OrderUtils {

    /**
     * @description: 生成订单编码
     * @author hy
     * @date 2024/5/17 17:52
     */
    public static String orderCode(String prefix, Integer tenantId){
        String sources = "0123456789"; //0123456789中随机区4位
        Random rand = new Random();
        StringBuilder flag = new StringBuilder();
        for (int j = 0; j < 4; j++)
        {
            flag.append(sources.charAt(rand.nextInt(9)));
        }
        String d = DateFormatUtils.format(new Date(), "yyyyMMddHHmmss");
        return tenantId + "-" + prefix + "-" + d + flag;
    }

    /**
     * @description: 套餐时长转换
     * packageType 套餐模式
     * packageDuration 套餐时长
     * @author hy
     * @date 2024/5/17 17:52
     */
    public static String packageDurationTo(String packageType, Integer packageDuration){
        String s = null;
        if (OrderConstant.PACKAGE_TYPE_1.equals(packageType)) {
            s = packageDuration + "天";
        } else if (OrderConstant.PACKAGE_TYPE_2.equals(packageType)) {
            s = packageDuration + "周";
        } else if (OrderConstant.PACKAGE_TYPE_3.equals(packageType)) {
            s = packageDuration + "个月";
        } else if (OrderConstant.PACKAGE_TYPE_4.equals(packageType)) {
            s = packageDuration + "年";
        }
        return s ;
    }

    /**
     * @description: 获取会员到期时间
     * packageType 套餐模式
     * packageDuration 套餐时长
     * @author hy
     * @date 2024/5/17 17:52
     */
    public static Date getExpireTime(String packageType, Integer packageDuration, Date expireTime){
        Calendar calendar = Calendar.getInstance();
        Date time = new Date();
        if (ObjectUtil.isNotNull(expireTime) && expireTime.compareTo(time) > 0) {
            time = expireTime;
        }
        calendar.setTime(time);
        calendar.add(Calendar.DAY_OF_MONTH, packageDuration);
        return calendar.getTime();
    }

}
