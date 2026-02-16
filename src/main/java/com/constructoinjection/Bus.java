package com.constructoinjection;

public class Bus {
	
	 String busname;
	
	public Bus( String busname) {	
		this.busname = busname;
	}

	@Override
	public String toString() {
		return  this.busname;
	}
	
	
}
