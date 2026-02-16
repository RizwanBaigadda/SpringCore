package com.constructoinjection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class constructormain {

	
	public static void main (String args[]) {
	ApplicationContext context = new ClassPathXmlApplicationContext("com/constructoinjection/configuration.xml");
	
	driver dr = (driver)context.getBean("superclass");
	
	System.out.println(dr);
	
	
	}
	
}
  