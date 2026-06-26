package com.bank.publicinfo.aop;

import com.bank.publicinfo.service.AuditService;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class AuditAspect {

    private final AuditService auditService;

    public AuditAspect (AuditService auditService) {
        this.auditService = auditService;
    }

    // Pointcut для всех сервисов в пакете service
    @Pointcut("execution(* com.bank.publicinfo.service.*.*(..))")
    public void serviceMethods() {}

    // Перехватываем методы с именами create или update
    @Pointcut("execution(* com.bank.publicinfo.service.*.create(..)) || execution(* com.bank.publicinfo.service.*.update(..))")
    public void createOrUpdateMethods() {}

    @AfterReturning(pointcut = "createOrUpdateMethods()", returning = "result")
    public void auditCreateOrUpdate(JoinPoint joinPoint, Object result) {
        // Определяем тип операции по имени метода
        String methodName = joinPoint.getSignature().getName();
        String operationType = methodName.startsWith("create") ? "CREATE" : "UPDATE";

        // Определяем тип сущности по имени класса сервиса (убираем "ServiceImpl")
        String serviceClassName = joinPoint.getTarget().getClass().getSimpleName();
        String entityType = serviceClassName.replace("ServiceImpl", "");

        // Получаем текущего пользователя из контекста безопасности
        String username = getCurrentUsername();

        // Логируем аудит
        auditService.logAudit(entityType, operationType, result, username);
    }

    private String getCurrentUsername() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.isAuthenticated()) {
            return authentication.getName();
        }
        return "system"; // fallback, если пользователь не аутентифицирован
    }
}
