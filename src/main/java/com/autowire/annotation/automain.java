package com.autowire.annotation;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class automain {
	public static void main(String args[]) {
		
		 ApplicationContext context = new ClassPathXmlApplicationContext("com/autowire/annotation/configuration.xml");
		
		 
		 laptop l1 = context.getBean("laptop", laptop.class);
		 System.out.println(l1);
		 
	}
	

}
