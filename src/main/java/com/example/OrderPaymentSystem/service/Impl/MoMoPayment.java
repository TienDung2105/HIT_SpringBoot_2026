package com.example.OrderPaymentSystem.service.Impl;

import com.example.OrderPaymentSystem.service.IPaymentMethod;
import org.springframework.stereotype.Component;

@Component("Momo")
public class MoMoPayment  implements IPaymentMethod {
    @Override
    public void pay(double amount) {
        System.out.println("Thanh toán thành công: "+amount);
    }

    @Override
    public String getMethodName() {
        return "Momo";
    }
}
