package com.food;

import org.springframework.stereotype.Component;

@Component("nonveg")
public class NonVegRestaurant implements Restaurant {

	@Override
	public void prepareFood() {
		System.out.println("Praparing NonVeg Food.....");
	}

}
