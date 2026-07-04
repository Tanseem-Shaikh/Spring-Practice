package com.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.entity.Employee;

public class MainClass {
	public static void main(String[] args) {

		ApplicationContext context = new ClassPathXmlApplicationContext("springbeans.xml");
		Employee e = context.getBean("e", Employee.class);

//		e.setId(1);
//		e.setName("Piya");
//		e.setCity("Goa");
//		e.setEmail("piya@gmail.com");
		
		System.out.println(e);
//
//		Employee e1 = context.getBean("e", Employee.class);
//		e1.setId(1);
//		e1.setName("Piya");
//		e1.setCity("Goa");
//		e1.setEmail("piya@gmail.com");
//		System.out.println(e1);
//
//		System.out.println("------------------------");
//		System.out.println(e.hashCode());
//		System.out.println(e1.hashCode());
//		System.out.println(e == e1);

	}
}
