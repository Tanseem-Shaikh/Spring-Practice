package com.food;

import org.springframework.stereotype.Component;

@Component("cash")
public class CashPayment implements PaymentService {

	@Override
	public void pay() {
		System.out.println("Payment done using Cash...");
		
	}

}
