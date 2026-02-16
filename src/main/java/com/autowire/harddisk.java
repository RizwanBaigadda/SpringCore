package com.autowire;

public class harddisk {
private String storage;
private String company;

public String getStorage() {
	return storage;
}
public void setStorage(String storage) {
	this.storage = storage;
}
public String getCompany() {
	return company;
}
public void setCompany(String capacity) {
	this.company = capacity;
}
@Override
public String toString() {
	return "harddisk [storage=" + storage + ", capacity=" + company + "]";
}


	
	
}
