package com.springstereocomponent;

import org.springframework.context.ApplicationContext;


import org.springframework.context.support.ClassPathXmlApplicationContext;

public class studentmain {
	public static void main(String args[]) {
		
		ApplicationContext context = new ClassPathXmlApplicationContext("com/springstereocomponent/configuration.xml");
		
		Student haji = context.getBean("haji", Student.class);
		System.out.println(haji);
		
		
	}

}
