package com.refspringcore;

public class B {
	private int o;
	private int p;
	
	
	
	public int getO() {
		return o;
	}
	public void setO(int o) {
		this.o = o;
	}
	public int getP() {
		return p;
	}
	public void setP(int p) {
		this.p = p;
	}
	public B(int o, int p) {
		super();
		this.o = o;
		this.p = p;
	}
	public B() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "B [o=" + o + ", p=" + p + "]";
	}
	
	

}
