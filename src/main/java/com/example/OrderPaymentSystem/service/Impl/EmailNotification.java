package com.example.OrderPaymentSystem.service.Impl;

import com.example.OrderPaymentSystem.service.INotificationService;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("email")
@Primary
public class EmailNotification implements INotificationService {
    @Override
    public void sendNotification(String to, String message) {
        System.out.println("Đã gửi email tới "+message);

    }
}
