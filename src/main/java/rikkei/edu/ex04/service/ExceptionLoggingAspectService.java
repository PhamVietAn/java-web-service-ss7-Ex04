package rikkei.edu.ex04.service;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ExceptionLoggingAspectService {

    private static final Logger logger =
            LoggerFactory.getLogger(ExceptionLoggingAspectService.class);

    @AfterThrowing(
            pointcut = "execution(* rikkei.edu.ex04..*(..))",
            throwing = "ex"
    )
    public void logServiceException(JoinPoint joinPoint, Exception ex) {

        String className = joinPoint.getSignature().getDeclaringTypeName();
        String methodName = joinPoint.getSignature().getName();

        logger.error("Exception tại Service: {}.{}()", className, methodName);
        logger.error("Loại lỗi: {}", ex.getClass().getName());
        logger.error("Thông báo lỗi: {}", ex.getMessage());
        logger.error("StackTrace chi tiết:", ex);
    }
}
