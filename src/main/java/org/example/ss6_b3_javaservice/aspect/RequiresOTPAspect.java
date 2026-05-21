package org.example.ss6_b3_javaservice.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.example.ss6_b3_javaservice.annotation.RequiresOTP;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

@Aspect
@Component
public class RequiresOTPAspect {
    private final String expectedOtp;

    public RequiresOTPAspect(@Value("${security.otp.expected:123456}") String expectedOtp) {
        this.expectedOtp = expectedOtp;
    }

    @Around("@annotation(requiresOTP)")
    public Object checkOtp(ProceedingJoinPoint joinPoint, RequiresOTP requiresOTP) throws Throwable {
        String otp = findOtp(joinPoint, requiresOTP.otpParameter());

        if (!isValidOtp(otp)) {
            return requiresOTP.failureMessage();
        }

        return joinPoint.proceed();
    }

    private String findOtp(ProceedingJoinPoint joinPoint, String otpParameter) {
        Object[] args = joinPoint.getArgs();
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        String[] parameterNames = signature.getParameterNames();

        if (parameterNames != null) {
            for (int i = 0; i < parameterNames.length; i++) {
                if (otpParameter.equalsIgnoreCase(parameterNames[i])) {
                    return asString(args[i]);
                }
            }
        }

        for (int i = args.length - 1; i >= 0; i--) {
            if (args[i] instanceof String value) {
                return value;
            }
        }

        return null;
    }

    private String asString(Object value) {
        return value instanceof String text ? text : null;
    }

    private boolean isValidOtp(String otp) {
        return StringUtils.hasText(otp) && otp.trim().equals(expectedOtp);
    }
}
