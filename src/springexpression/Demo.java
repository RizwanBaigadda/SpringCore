package com.springexpression;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component 
public class Demo {

	@Value("#{20}")
	private int id;
	
	@Value("#{'rizwan'}")
	private String name;
	
	@Value("#{T(java.lang.Math).sqrt(25)}")
	private double value;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getValue() {
		return value;
	}

	public void setValue(double value) {
		this.value = value;
	}

	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", value=" + value + "]";
	}

}
