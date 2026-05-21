package org.example.ss6_b3_javaservice;

import org.example.ss6_b3_javaservice.service.TransferService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class Ss6B3JavaServiceApplicationTests {
	@Autowired
	private TransferService transferService;

	@Test
	void contextLoads() {
	}

	@Test
	void withdrawRejectsBlankOtp() {
		assertEquals("Rút tiền thất bại: Sai OTP", transferService.withdraw(100_000, " "));
	}

	@Test
	void transferRejectsInvalidOtp() {
		assertEquals("Chuyển khoản thất bại: Sai OTP", transferService.transfer("user-a", 200_000, "000000"));
	}

	@Test
	void transferAcceptsValidOtp() {
		assertEquals("Chuyển khoản thành công", transferService.transfer("user-a", 200_000, "123456"));
	}

}
