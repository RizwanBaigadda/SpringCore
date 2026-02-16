package com.lifecycle;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

public class phone implements InitializingBean , DisposableBean {
private int num ;
private String name;

public phone() {
	super();
	// TODO Auto-generated constructor stub
}

public phone(int num, String name) {
	super();
	this.num = num;
	this.name = name;
}

public int getNum() {
	return num;
}
public void setNum(int num) {
	this.num = num;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}

public void destroy() throws Exception {
	System.out.println("destroy method ");
	
}
public void afterPropertiesSet() throws Exception {
	System.out.println("int method");
	
	
}


@Override
public String toString() {
	return "phone [num=" + num + ", name=" + name + "]";
}


}
