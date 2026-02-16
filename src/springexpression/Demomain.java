package com.springexpression;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.springstereocomponent.Student;

public class Demomain {
	public static void main(String args[]) {
	
	
	
	ApplicationContext context = new ClassPathXmlApplicationContext("com/springexpression/configuration.xml");
	
	Demo haji = context.getBean("demo", Demo.class);
	System.out.println(haji);
	
	
	}
}
