package com.example.OrderPaymentSystem.service;

public interface IPaymentMethod {
    void pay(double amount);
    String getMethodName();
}
