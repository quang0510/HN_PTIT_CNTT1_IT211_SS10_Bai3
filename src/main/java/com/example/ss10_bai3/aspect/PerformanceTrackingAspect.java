package com.example.ss10_bai3.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.*;
import org.aspectj.lang.annotation.*;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class PerformanceTrackingAspect {

    @Around("""
            execution(* com.example.ss10_bai3.service.InventoryService.*(..))
            """)
    public Object trackPerformance(ProceedingJoinPoint joinPoint) throws Throwable {

        long startTime = System.currentTimeMillis();

        try {
            Object result = joinPoint.proceed();

            long executionTime = System.currentTimeMillis() - startTime;

            log.info("Hàm {} chạy mất {} ms", joinPoint.getSignature().getName(), executionTime);

            if (executionTime > 500) {

                log.warn(
                        "[Performance Alert] Hàm {} quá chậm ({} ms)",
                        joinPoint.getSignature().getName(), executionTime
                );
            }

            return result;

        } catch (IllegalArgumentException ex) {

            log.warn("Lỗi nghiệp vụ tại hàm {} : {}", joinPoint.getSignature().getName(), ex.getMessage());

            throw ex;

        } catch (DataAccessException ex) {

            log.error("Lỗi Database tại hàm {}", joinPoint.getSignature().getName(), ex);

            throw ex;
        }
    }
}