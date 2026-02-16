package com.springstereocomponent;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("haji")
public class Student {
	@Value("riwan")
	private String name ;
	@Value("tadipatri")
	private String adress;
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAdress() {
		return adress;
	}
	public void setAdress(String adress) {
		this.adress = adress;
	}
	@Override
	public String toString() {
		return "Student [name=" + name + ", adress=" + adress + "]";
	}
	

}
