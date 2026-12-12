package com.example.notification_service.Consumer;

import com.example.notification_service.Service.EmailService;
import com.example.notification_service.Service.SmsService;

import com.example.notification_service.dto.NotificationEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.KafkaHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class NotificationConsumer {

    private final EmailService emailService;
    private final SmsService smsService;

    @KafkaListener(topics = "Notification-topic", groupId = "notification-group")
    public void consume(NotificationEvent event) {
        if ("EMAIL".equals(event.getType())) {
            emailService.sendMail(event.getEmail(), event.getSubject(), event.getMessage());
        }
        if ("SMS".equals(event.getType())) {
            smsService.sendSms(event.getMobile(), event.getMessage());
        }
    }
}
