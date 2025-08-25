package com.ubaid.emailSend.email;

public interface EmailService {

    //
    String sendEmail(Email email);

    //
    void sendEmailWithHtml();

    //
    void sendEmailWithAttachment();


}
