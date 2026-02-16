 	package com.autowire.annotation;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.beans.factory.annotation.Qualifier;

public class laptop {
	
	private harddisk disk1;

	public harddisk getDisk1() {
		return disk1;
	}

	@Autowired
	@Qualifier("disk1")
	public void setDisk1(harddisk disk1) {
		this.disk1 = disk1;
		System.out.println("setter method used");
	}

	public laptop(harddisk disk1) {
		super();
		this.disk1 = disk1;
		System.out.println("cons calling");
	}

	public laptop() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "laptop [disk1=" + disk1 + "]";
	}

	/*
	 * if we use autowired then we need obj of disk1 here so autowire helps as ioc
	 * search is there any bean in the config with the name of disk1 if found then
	 * take all property values of that beans and make obj then insert in the disk1
	 * (This all process can be done through setter/constuctor )
	 */
	
}
