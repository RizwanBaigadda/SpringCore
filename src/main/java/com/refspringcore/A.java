package com.refspringcore;

public class A {
	private int x;
	private int y ;
	private B ob;
	
	public int getX() {
		return x;
	}
	public void setX(int x) {
		this.x = x;
	}
	public int getY() {
		return y;
	}
	public void setY(int y) {
		this.y = y;
	}
	public B getOb() {
		return ob;
	}
	public void setOb(B ob) {
		this.ob = ob;
	}
	
	public A(int x, int y, B ob) {
		super();
		this.x = x;
		this.y = y;
		this.ob = ob;
	}
	
	public A() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	@Override
	public String toString() {
		return "A [x=" + x + ", y=" + y + ", ob=" + ob + "]";
	}
	
	

}
