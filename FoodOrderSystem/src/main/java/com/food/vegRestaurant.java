package com.food;

import org.springframework.stereotype.Component;

@Component("veg")
public class vegRestaurant implements Restaurant {

	@Override
	public void prepareFood() {
		System.out.println("Praparing Veg Food....");
	}

}
