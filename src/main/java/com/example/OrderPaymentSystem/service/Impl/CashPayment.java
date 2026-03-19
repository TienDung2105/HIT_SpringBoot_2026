package com.example.OrderPaymentSystem.service.Impl;

import com.example.OrderPaymentSystem.service.IPaymentMethod;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;


@Component("Cash")
@Primary
public class CashPayment implements IPaymentMethod {
    @Override
    public void pay(double amount) {
        System.out.println("Thanh toán thành công: "+ amount+"VND");
    }

    @Override
    public String getMethodName() {
        return "Tiền mặt";
    }
}
