package com.autowire.annotation;

public class harddisk {
private String storage;
private String capacity;

public String getStorage() {
	return storage;
}
public void setStorage(String storage) {
	this.storage = storage;
}
public String getCapacity() {
	return capacity;
}
public void setCapacity(String capacity) {
	this.capacity = capacity;
}
@Override
public String toString() {
	return "harddisk [storage=" + storage + ", capacity=" + capacity + "]";
}


	
	
}
