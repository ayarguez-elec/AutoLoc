package tn.esprit.rguez_aya_4iet_i3.Config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
@Aspect
@Slf4j
public class LoggingAspect {
    @Pointcut("execution(* tn.esprit.rguez_aya_4iet_i3.Services.Impls.*Service.*(..))")
    public void coucheService() {
    }

    @Before("coucheService()")
    public void logEntree(JoinPoint joinPoint) {
        log.info(">> Appel de {}.{}() avec arguments = {}",
                joinPoint.getSignature().getDeclaringTypeName(),
                joinPoint.getSignature().getName(),
                Arrays.toString(joinPoint.getArgs()));
    }

    @AfterReturning(pointcut = "coucheService()", returning = "result")
    public void logSortie(JoinPoint joinPoint, Object result) {
        log.info("<< Sortie de {}.{}() avec résultat = {}",
                joinPoint.getSignature().getDeclaringTypeName(),
                joinPoint.getSignature().getName(),
                result);
    }
}
