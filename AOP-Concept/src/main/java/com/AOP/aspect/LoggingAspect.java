package com.AOP.aspect;

import com.AOP.entity.Student;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {
   @Before("execution(* com.AOP.service.StudentService.getAllStudent())")
   public void logBeforeMethod(){
       System.out.println("Method Intercepted");
   }
   @Before("execution(com.AOP.entity.Student com.AOP.service.StudentService.createStudent(..))")
   public void logBeforeMethod2(){
       System.out.println("Method Intercepted");
   }

}
