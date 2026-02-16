package com.constructoinjection;

import java.util.List;

public class driver {
	private int id ;
	private String name ;
	private Bus bs;
	private List<String> list;
	
	public driver(int id, String name, Bus bs, List<String> list) {
		this.id = id;
		this.name = name;
		this.bs = bs;
		this.list = list;
	}

	
	@Override
	public String toString() {
		return this.id + ":" + this.name + ":" + this.bs.busname +":"+ this.list;	
	}
	

}
