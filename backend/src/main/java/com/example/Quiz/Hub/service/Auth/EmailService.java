package com.example.Quiz.Hub.service.Auth;

import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import com.sendgrid.Request;
import com.sendgrid.Response;
import com.sendgrid.SendGrid;
import com.sendgrid.helpers.mail.Mail;
import com.sendgrid.helpers.mail.objects.Email;
import com.sendgrid.helpers.mail.objects.Personalization;

@Service
public class EmailService {
    @Value("${spring.sendgrid.api-key}")
    private String sendGridApiKey;
    @Value("${app.email.from}")
    private String fromEmail;
    @Value("${app.email.template.verification}")
    private String templateIdVerification;

    public boolean sendVerificationEmail(String to, String Name, String code) {
       try {
        Email from = new Email(fromEmail);
        Email toEmail = new Email(to);
        String subject = "Email Verification";

        Map<String , String> dynamicTemplateData = new java.util.HashMap<>();
        dynamicTemplateData.put("name", Name);
        dynamicTemplateData.put("code", code);

        Mail mail = new com.sendgrid.helpers.mail.Mail();
        mail.setFrom(from);
        mail.setSubject(subject);
        mail.setTemplateId(templateIdVerification);

        Personalization personalization = new Personalization();
        personalization.addTo(toEmail);
        dynamicTemplateData.forEach(personalization::addDynamicTemplateData);
        mail.addPersonalization(personalization);

        Request request = new Request();
        request.setMethod(com.sendgrid.Method.POST);
        request.setEndpoint("mail/send");
        request.setBody(mail.build());

        SendGrid sg = new SendGrid(sendGridApiKey);
        Response response = sg.api(request);
        return response.getStatusCode() >= 200 && response.getStatusCode() < 300;
         } catch (Exception e) {
        e.printStackTrace();
        return false;
       }
       
    }
}
