package com.autowire;

public class laptop { 
	
	private harddisk disk1;

	public harddisk getDisk1() {
		return disk1;
	}

	public void setDisk1(harddisk disk1) {
		this.disk1 = disk1;
	}

	public laptop(harddisk disk1) {
		super();
		this.disk1 = disk1;
		System.out.println("construtor calling");
	}

	public laptop() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "laptop [disk1=" + disk1 + "]";
	}


	
}
