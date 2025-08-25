package com.ubaid.emailSend;

import com.ubaid.emailSend.email.EmailService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class EmailSendApplicationTests {

	@Test
	void contextLoads() {
	}
	@Autowired
	private EmailService service;

//	@Test
//	void sendEmailTest() {
//		service.sendEmail(
//				"ubaidrza2005@gmail.com",
//				"Just testing email service",
//				"this is email project working on email service");
//
//	}

}
