package tn.esprit.rguez_aya_4iet_i3.Config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Component
@Aspect
@Slf4j
public class PerformanceAspect {
    @Pointcut("execution(* tn.esprit.rguez_aya_4iet_i3.Services.Impls.*Service.*(..))")
    public void coucheService() {
    }

    @Around("coucheService()")
    public Object measureExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long end = System.currentTimeMillis();
        long duration = end - start;

        String methodName = joinPoint.getSignature().getName();

        log.info("Temps d'exécution de la méthode {} : {} ms", methodName, duration);

        if (duration > 1000) {
            log.warn("Attention : La méthode {} a dépassé les 1000 ms ({} ms)", methodName, duration);
        }
        return result;
    }
}