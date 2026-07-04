package com.food;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class OrderService {

	@Autowired
	@Qualifier("veg")
	private Restaurant restaurant;

	@Autowired
	@Qualifier("upi")
	private PaymentService paymentService;

	@Autowired
	private DeliverService deliveryService;

	public void placeOrder() {
		restaurant.prepareFood();
		paymentService.pay();
		deliveryService.deliverFood();
	}
}