package com.nexus.notify.service;

public interface EmailSenderPort {

    void sendEmail(String to,
                   String subject,
                   String body);
}
