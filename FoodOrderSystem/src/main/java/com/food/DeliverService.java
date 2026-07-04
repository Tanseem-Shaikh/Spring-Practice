package com.food;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class DeliverService {
	private Restaurant restaurant;
		
	public void deliverFood() {
System.out.println("Food Delivered Successfully!");
	}

}
