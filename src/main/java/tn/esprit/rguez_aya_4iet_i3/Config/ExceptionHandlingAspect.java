package tn.esprit.rguez_aya_4iet_i3.Config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Component
@Aspect
@Slf4j
public class ExceptionHandlingAspect {
    @Pointcut("execution(* tn.esprit.rguez_aya_4iet_i3.Services.Impls.*Service.*(..))")
    public void coucheService() {
    }

    @AfterThrowing(pointcut = "coucheService()", throwing = "exception")
    public void logException(JoinPoint joinPoint, Throwable exception) {
        String methodName = joinPoint.getSignature().getName();

        log.error("Exception levée dans la méthode {} : {}",
                methodName,
                exception.getMessage());
    }
}