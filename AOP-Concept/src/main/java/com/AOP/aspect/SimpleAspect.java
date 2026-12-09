package com.AOP.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class SimpleAspect {
    @Around("@annotation(com.AOP.annotation.TrackExecutionTime)")
    public Object measureExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
         long startTime = System.currentTimeMillis();
         try {
             return joinPoint.proceed();
         }
         finally {
             long endTime = System.currentTimeMillis();
             long duration = endTime-startTime;
             String methodName = joinPoint.getSignature().getName();
             System.out.println("Time Taken By: "+methodName +" : "+duration);
         }

    }
}
