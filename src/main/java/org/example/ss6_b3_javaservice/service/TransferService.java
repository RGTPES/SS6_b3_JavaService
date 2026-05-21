package org.example.ss6_b3_javaservice.service;

import org.example.ss6_b3_javaservice.annotation.RequiresOTP;
import org.springframework.stereotype.Service;

@Service
public class TransferService {
    @RequiresOTP(failureMessage = "Rút tiền thất bại: Sai OTP")
    public String withdraw(double amount, String otp) {
        return "Rút tiền thành công";
    }

    @RequiresOTP(failureMessage = "Chuyển khoản thất bại: Sai OTP")
    public String transfer(String toUser, double amount, String otp) {
        return "Chuyển khoản thành công";
    }
}
