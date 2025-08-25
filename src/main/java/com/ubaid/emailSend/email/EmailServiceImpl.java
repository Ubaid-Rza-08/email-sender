package com.ubaid.emailSend.email;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailServiceImpl implements EmailService {

    @Autowired
    private JavaMailSender eMailSender;

//    @Value("${spring.mail.properties.domain}")
//    private String domain;

    public String sendEmail(Email email) {

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo("ubaidrza2005@gmail.com");
        message.setSubject("I have to apply for a card");
        message.setText(email.getName() + " " + email.getMessage());
        message.setFrom("rzamoubaid@gmail.com");
        eMailSender.send(message);
        return "Email sent successfully!";
//scm@demomailtrap.co
    }

    @Override
    public void sendEmailWithHtml() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'sendEmailWithHtml'");
    }

    @Override
    public void sendEmailWithAttachment() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'sendEmailWithAttachment'");
    }

}
