package com.ubaid.emailSend.email;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmailController {
    @Autowired
    private EmailService emailService;

    @GetMapping("/send-mail")
    public ResponseEntity<String> sendMail(@RequestBody Email email){
        return ResponseEntity.ok(emailService.sendEmail(email));
    }
//    public String sendMail() {
//        emailService.sendEmail(
//                "ubaidrza2005@gmail.com",      // Receiver (will only work with Mailtrap inbox in Demo mode)
//                 "Hello Spring Boot",
//                "This is a test email sent using  SMTP!"
//        );
//
//        return "Email sent successfully!";
//    }
}
