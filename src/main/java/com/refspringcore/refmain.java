package com.refspringcore;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class refmain {
	
	public static void main (String args []) {
		
		ApplicationContext context = new ClassPathXmlApplicationContext("com/refspringcore/configuration.xml");
		
		A a = (A)context.getBean("refa");
		
		System.out.println(a.getX());
		System.out.println(a.getOb().getO());
		
	}

}
