package com.example.OrderPaymentSystem;

import com.example.OrderPaymentSystem.service.OrderService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class OrderPaymentSystemApplication {

	public static void main(String[] args) {

		ApplicationContext hihi = SpringApplication.run(OrderPaymentSystemApplication.class, args);

		OrderService orderOne = hihi.getBean(OrderService.class);
		OrderService orderTwo = hihi.getBean(OrderService.class);
		OrderService orderThree = hihi.getBean(OrderService.class);

		orderOne.processOrder("Dũng", "Car", 2000000);
		orderOne.processOrder("Đạt", "HeadPhone", 1000000);
		orderOne.processOrder("Bảo", "MacBook", 400000);
	}

}
