package com.lifecycle;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

public class tab {
	private String model;

	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	public tab() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	@PostConstruct
	public void init() {
		System.out.println("int method calling");
		
	}
	@PreDestroy
	public void destroy() {
		System.out.println("destroy method calling");
		
	}

	@Override
	public String toString() {
		return "tab [model=" + model + "]";
	}

}
