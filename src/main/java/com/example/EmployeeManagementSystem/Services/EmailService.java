package com.example.EmployeeManagementSystem.Services;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.example.EmployeeManagementSystem.Model.Email;
import com.example.EmployeeManagementSystem.Repository.EmailRepository;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Autowired
    private EmailRepository emailRepository;

    private void sendEmail(String to, String subject,String body) {
        Email e = new Email();
        e.setReciepent(to);
        e.setSubject(subject);
        e.setMessage(body);
        e.setSentAt(LocalDateTime.now());

        try { 
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(to);
            message.setSubject(subject);
            message.setText(body);

            mailSender.send(message);
            e.setStatus("SUCCESS");
        }
        catch(Exception ex) {
            e.setStatus("FAILURE");
            System.out.println(ex.getMessage()); 
        }
        emailRepository.save(e);
    }

    public void sendResetLink(String toEmail, String resetLink){
        String subject = "Password Reset Request link";

        String body = "Hello \n\n Click the below reset link to reset your password:\n"+ resetLink + "\n\n if you didn't request this, please ignore this email.";
        sendEmail(toEmail, subject, body);
    }


}
