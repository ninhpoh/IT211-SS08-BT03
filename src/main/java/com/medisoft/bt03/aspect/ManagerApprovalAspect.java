package com.medisoft.bt03.aspect;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
@RequiredArgsConstructor
public class ManagerApprovalAspect {

    private final HttpServletRequest request;

    @Before("@annotation(com.medisoft.bt03.annotation.RequireManagerApproval)")
    public void validateManagerRole() {
        String role = request.getHeader("X-Role");

        if (role == null || !role.equalsIgnoreCase("MANAGER")) {
            throw new SecurityException(
                    "Chỉ MANAGER mới có quyền thực hiện hoàn tiền");
        }
    }
}