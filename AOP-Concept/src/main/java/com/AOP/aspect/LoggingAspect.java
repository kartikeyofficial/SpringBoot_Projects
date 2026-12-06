package com.AOP.aspect;

import com.AOP.entity.Student;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {
//   @Before("execution(* com.AOP.service.StudentService.getAllStudent())")
//   public void logBeforeMethod(){
//       System.out.println("Method Intercepted");
//   }
//   @Before("execution(* com.AOP.service.*.*(..))")
//   public void logBeforeMethod2(){
//       System.out.println("Method Intercepted");
//   }
//    @Before("bean(studentService)")
//    public void logBeforeMethod2(){
//        System.out.println("Method Intercepted");
//    }
//    @Before("within(com.AOP.service..*)")
//    public void logBeforeMethod3(){
//        System.out.println("Method Intercepted");
//    }
    @Before("within(com.AOP.service..*)")
    public void logBeforeMethod4(){

    }
    @After("logBeforeMethod4()")
    public void logBeforeMethod5(){
        System.out.println("Method Intercepted");
    }


}
