package tn.esprit.tpfoyer.config;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j

public class PerformanceAspect {
    @Around("execution(* tn.esprit.tpfoyer.Service.*.*(..))")
    public Object measurePerformance(ProceedingJoinPoint pjp) throws Throwable {

        // ⏱️ Début du chronomètre
        long start = System.currentTimeMillis();

        String methodName = pjp.getSignature().getName();
        String className = pjp.getTarget().getClass().getSimpleName();

        log.info(">>> Début de l'exécution : {}.{}()", className, methodName);

        // ✅ Exécution de la méthode réelle
        Object result = pjp.proceed();

        // ⏱️ Fin du chronomètre
        long elapsedTime = System.currentTimeMillis() - start;

        log.info("<<< Fin de l'exécution : {}.{}() - Durée : {} ms",
                className, methodName, elapsedTime);

        return result;
    }
}
