package com.lifecycle;

public class laptop {
    private int price;
    private String company;

    public laptop() {
        // Default constructor
        System.out.println("Default constructor called");
    }

    public laptop(int price, String company) {
		super();
		this.price = price;
		this.company = company;
	}

 

	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	public String getCompany() {
		return company;
	}
	public void setCompany(String company) {
		this.company = company;
	}

	
 
	@Override
    public String toString() {
        return "[price=" + price + ", company=" + company + "]";
    }

    public void init() {
        System.out.println("init method");
    }

    public void destroy() {
        System.out.println("destroy method");
    }
}
