package org.example.ss6_b3_javaservice.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface RequiresOTP {
    String otpParameter() default "otp";

    String failureMessage() default "Giao dịch thất bại: Sai OTP";
}
