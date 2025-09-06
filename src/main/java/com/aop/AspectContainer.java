package com.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class AspectContainer {
     
//	@Before("execution(* com.entity.Transaction.TR())")
//	public void CR() {
//		System.out.println("Cash credited in your account.....");
//	}
//	
//	@After("execution(* com.entity.Transaction.TR())")
//	public void DT() {
//		System.out.println("Cash debited in your account......");
//	}
	
	@Around("execution(* com.entity.Transaction.Trans(..))")
	public void Trans(ProceedingJoinPoint P) {
		System.out.println("Cash credited in your Account...");
		
		
		try {
			P.proceed();
			System.out.println("Cash debited in your Account....");
		} catch (Throwable e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	
	}
	
}
