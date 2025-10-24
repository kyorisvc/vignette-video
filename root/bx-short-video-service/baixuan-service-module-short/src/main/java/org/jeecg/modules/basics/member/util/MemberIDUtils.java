package org.jeecg.modules.basics.member.util;

import java.math.BigInteger;
import java.util.UUID;

public class MemberIDUtils {
    private static final Integer s = 1000000000;//取绝对值后的9位数字

    public static synchronized int getMemberID(){
        // 生成一个UUID
        String uuid = UUID.randomUUID().toString();
        // 将UUID的hashCode转换为BigInteger
        BigInteger hash = new BigInteger(uuid.getBytes());
        // 将BigInteger转换为int，取绝对值后的9位数字
        return Math.abs(hash.intValue() % s);
    }

    public static String getMemberName(int memberID){
        return "剧友-" + memberID;
    }

}
