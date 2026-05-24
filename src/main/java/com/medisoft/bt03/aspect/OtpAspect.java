package com.medisoft.bt03.aspect;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
@RequiredArgsConstructor
public class OtpAspect {

    private static final String VALID_OTP = "123456";

    private final HttpServletRequest request;

    @Before("@annotation(com.medisoft.bt03.annotation.RequireOtp)")
    public void validateOtp() {
        String otp = request.getHeader("X-OTP");

        if (otp == null || !otp.equals(VALID_OTP)) {
            throw new SecurityException(
                    "OTP không hợp lệ hoặc không được cung cấp");
        }
    }
}