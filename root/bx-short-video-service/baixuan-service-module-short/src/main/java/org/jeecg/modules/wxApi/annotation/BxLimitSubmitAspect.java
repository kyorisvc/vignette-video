package org.jeecg.modules.wxApi.annotation;

import cn.hutool.core.util.ObjectUtil;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.jeecg.common.exception.JeecgBootException;
import org.jeecg.common.util.RedisUtil;
import org.jeecg.modules.basics.vo.WxDramaSeriesSecondVo;
import org.springframework.aop.aspectj.MethodInvocationProceedingJoinPoint;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;

@Component
@Aspect
@Slf4j
public class BxLimitSubmitAspect {

    //封装了redis操作各种方法
    @Autowired
    private RedisUtil redisUtil;
    @Pointcut("@annotation(org.jeecg.modules.wxApi.annotation.BxLimitSubmit)")
    private void pointcut() {}

    @Around("pointcut()")
    public Object handleSubmit(ProceedingJoinPoint joinPoint) throws Throwable {
        Object[] args = ((MethodInvocationProceedingJoinPoint) joinPoint).getArgs();
        WxDramaSeriesSecondVo vo = (WxDramaSeriesSecondVo) args.clone()[0];
        Method method = ((MethodSignature) joinPoint.getSignature()).getMethod();
        //获取注解信息
        BxLimitSubmit bxLimitSubmit = method.getAnnotation(BxLimitSubmit.class);
        int submitTimeLimiter = bxLimitSubmit.limit();
        String redisKey = vo.getMemberId() + vo.getTenantId() + vo.getSysOrgCode() + vo.getDramaId();
        if (ObjectUtil.isNotNull(vo.getDramaSeries())) {
            redisKey = redisKey + vo.getDramaSeries();
        }
        boolean needAllWait = bxLimitSubmit.needAllWait();
        Object result = redisUtil.get(redisKey);
        if (ObjectUtil.isNull(result)) {
            redisUtil.set(redisKey, submitTimeLimiter);
        } else {
            throw new JeecgBootException("请勿重复访问！");
        }
        try {
            return joinPoint.proceed();
        } catch (Throwable e) {
            log.error("Exception in {}.{}() with cause = '{}' and exception = '{}'", joinPoint.getSignature().getDeclaringTypeName(),
                    joinPoint.getSignature().getName(), e.getCause() != null? e.getCause() : "NULL", e.getMessage(), e);
            throw e;
        }finally {
            if(needAllWait) {
                redisUtil.del(redisKey);
            }
        }
    }
}
