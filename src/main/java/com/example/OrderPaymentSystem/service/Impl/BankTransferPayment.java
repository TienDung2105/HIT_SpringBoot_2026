package com.example.OrderPaymentSystem.service.Impl;

import com.example.OrderPaymentSystem.service.IPaymentMethod;
import org.springframework.stereotype.Component;

@Component("bankTransferPayment")
public class BankTransferPayment implements IPaymentMethod {

    @Override
    public void pay(double amount) {
        System.out.println("Thanh toán tiền mặt: "+amount+"VND");
    }

    @Override
    public String getMethodName() {
        return "Chuyển khoản";
    }
}
