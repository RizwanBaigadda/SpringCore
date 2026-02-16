package com.springcore;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Revision" );
        
        ApplicationContext context = new ClassPathXmlApplicationContext("com/springcore/configuration.xml");
        
           Student st1 = context.getBean("mukesh" , Student.class);
           
           System.out.println(st1);
           
           
          

    }			
}
