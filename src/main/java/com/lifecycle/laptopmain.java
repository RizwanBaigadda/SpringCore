package com.lifecycle;

import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class laptopmain {

	public static void main(String[] args) {
		
		AbstractApplicationContext  context = new ClassPathXmlApplicationContext("com/lifecycle/configuration.xml");
		context.registerShutdownHook();		
//		laptop l1 = (laptop) context.getBean("hp");
//		
//		System.out.println(l1);
//		
//		phone p1 = (phone) context.getBean("p1");
		
		tab t1 = (tab)context.getBean("tab1");
		System.out.println(t1);
		
	}

}

