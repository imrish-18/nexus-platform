package com.nexus.notify.mail;

import com.nexus.notify.service.EmailSenderPort;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SmtpEmailAdapter
        implements EmailSenderPort {

    private final JavaMailSender mailSender;

    @Override
    public void sendEmail(String to,
                          String subject,
                          String body) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(to);
        message.setSubject(subject);
        message.setText(body);

        mailSender.send(message);
    }
}
