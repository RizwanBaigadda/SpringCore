package com.springstandalone;

import org.springframework.context.ApplicationContext;


import org.springframework.context.support.ClassPathXmlApplicationContext;

public class personmain {
	public static void main (String args[]) {
		
		
		ApplicationContext context = new ClassPathXmlApplicationContext("com/springstandalone/configuration.xml");
		
		person bean = context.getBean("person1", person.class);
		
	    System.out.println(bean);
	    
	    
	    
		
	}

}
