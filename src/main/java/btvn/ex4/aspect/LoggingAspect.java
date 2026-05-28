package btvn.ex4.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;

import org.aspectj.lang.annotation.*;

import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

    // BEFORE
    @Before(
            "execution(* btvn.ex4.controller.*.*(..))"
    )
    public void logBefore(
            JoinPoint joinPoint
    ) {

        System.out.println(
                "========== BEFORE =========="
        );

        System.out.println(
                "Method: "
                        + joinPoint
                        .getSignature()
                        .getName()
        );

        System.out.println(
                "Args: "
                        + Arrays.toString(
                        joinPoint.getArgs()
                )
        );
    }

    // AFTER THROWING
    @AfterThrowing(
            pointcut =
                    "execution(* btvn.ex4.service.*.*(..))",
            throwing = "ex"
    )
    public void logAfterThrowing(
            Exception ex
    ) {

        System.out.println(
                "====== AFTER THROWING ======"
        );

        System.out.println(
                "Exception Message: "
                        + ex.getMessage()
        );
    }

    // AROUND
    @Around(
            "execution(* btvn.ex4.controller.*.*(..))"
    )
    public Object measureExecutionTime(
            ProceedingJoinPoint joinPoint
    ) throws Throwable {

        long start =
                System.currentTimeMillis();

        Object result =
                joinPoint.proceed();

        long end =
                System.currentTimeMillis();

        System.out.println(
                "========== AROUND =========="
        );

        System.out.println(
                joinPoint.getSignature().getName()
                        + " executed in "
                        + (end - start)
                        + " ms"
        );

        return result;
    }
}