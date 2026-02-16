package com.collectionspring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Employeemain {
	
	public static void main (String args[]) {
		
		  ApplicationContext context = new ClassPathXmlApplicationContext("com/collectionspring/configuration.xml");
		  
		  Employee e1 = (Employee) context.getBean("rizwan");
		  
		  System.out.println(e1);
		  
		
	}

}
