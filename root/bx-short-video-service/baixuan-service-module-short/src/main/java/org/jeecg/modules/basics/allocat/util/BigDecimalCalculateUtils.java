package org.jeecg.modules.basics.allocat.util;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class BigDecimalCalculateUtils {

    /*
    * 金额加法计算
    * */
    public static BigDecimal add(BigDecimal v1, BigDecimal v2){
        return v1.add(v2);
    }

    /*
     * 金额减法计算
     * v1为大的值
     * v2为小的值
     * */
    public static BigDecimal subtract(BigDecimal v1, BigDecimal v2){
        return v1.subtract(v2);
    }

    /*
     * 金额乘法计算
     * */
    public static BigDecimal multiply(BigDecimal v1, BigDecimal v2){
        return v1.multiply(v2);
    }

    /*
     * 金额除法计算
     * scale 取几位小数
     * */
    public static BigDecimal divide(BigDecimal v1, BigDecimal v2, int scale){
        return v1.divide(v2,scale, RoundingMode.HALF_UP);
    }

    /*
     * 金额比较计算
     * 负数 v1小于v2
     * 0 v1等于v2
     * 正数 v1大于v2
     * */
    public static int compareTo(BigDecimal v1, BigDecimal v2){
        return v1.compareTo(v2);
    }

}
