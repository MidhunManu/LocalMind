package com.LocalMind.LocalMind.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Profile ("dev")
public class LoggingAspect {
	@After ("execution(* com.LocalMind.LocalMind.Service.*.*(..))")
	public void logBefore(JoinPoint joinPoint) {
		System.out.println("after executing : " + joinPoint.getSignature().getName());
	}

	@AfterReturning (pointcut = "execution(* com.LocalMind.LocalMind.Service.*.*(..))", returning = "result")
	public void logAfterReturn(JoinPoint joinPoint, Object result) {
		System.out.println("after return : " + joinPoint.getSignature().getName());
		System.out.println("result : " + result);
	}

	@AfterThrowing (pointcut = "execution(* com.LocalMind.LocalMind.Service.*.*(..))", throwing = "exp")
	public void logAfterThrowing(JoinPoint joinPoint, Exception exp) {
		System.out.println("after throwing " + joinPoint.getSignature().getName());
		System.out.println("exception : " + exp);
	}

	@Around ("execution(* com.LocalMind.LocalMind.Service.*.*(..))")
	public Object logAround(ProceedingJoinPoint joinPoint) throws Throwable {
		long start = System.currentTimeMillis();
		try {
			return joinPoint.proceed();
		} catch (Throwable exp) {
			throw exp;
		} 
		finally {
			long end = System.currentTimeMillis();
			System.out.println(end - start);
		}

	}
}