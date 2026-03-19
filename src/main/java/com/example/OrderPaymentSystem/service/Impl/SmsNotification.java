package com.example.OrderPaymentSystem.service.Impl;

import com.example.OrderPaymentSystem.service.INotificationService;
import org.springframework.stereotype.Component;

@Component("SMS")
public class SmsNotification implements INotificationService {
    @Override
    public void sendNotification(String to, String message) {
        System.out.println("Đã gửi tin nhắn tới"+message);
    }
}
