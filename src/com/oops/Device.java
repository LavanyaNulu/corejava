package com.oops;

class Vcube {
	private String brand;
	private double price;
	
	public void setbrand(String brand) {
		this.setBrand(brand);
	}
	public String getbrand() {
		return getBrand();
	}
	
	public void setPrice(double price) {
		this.price = price;
	}
	public double getPrice() {
		return price;
	}
	
	void displayDetails() {
		System.out.println("The Brand is:"+getBrand());
		System.out.println("Price is:"+price);
	}
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	
}

class Laptop extends Vcube{
	int ram;
	String processor;
	
	public void cunIde() {
		System.out.println("cunIde method Called");
	}
	void complierCode() {
		System.out.println("compileCode Method Called");
	}
	
	
	
	@Override
	void displayDetails() {
		System.out.println("The Brand is:"+getBrand());
		System.out.println("Price is:"+getPrice());
		System.out.println("The ram is:"+ram);
		System.out.println("The Processor is:"+processor);
	}
	
}


class Mobile  extends Vcube {
	String camera;
	int battery;
	
	void makeCall() {
		System.out.println(" MakeCall Method Called");
	}
	
	void takephoto() {
		System.out.println("TakePhoto Mrthod Called");
	}
	@Override
	void displayDetails() {
		System.out.println("The Brand is:"+getBrand());
		System.out.println("Price is:"+getPrice());
		System.out.println("The ram is:"+camera);
		System.out.println("The Processor is:"+battery);
	}
	
}

 public class Device{
	public static void main(String[] args) {
		Vcube l1 = new Laptop();
		Vcube m = new Mobile();
		Laptop l = new Laptop();
		
		l1.setbrand("Sumsung");
		l1.setPrice(99.00);
		System.out.println(l1.getbrand());
		System.out.println(l1.getPrice());
		l.cunIde();
		l.complierCode();
		m.setbrand("Sumsung");
		m.setPrice(999.0);
		System.out.println(m.getbrand());
		System.out.println(m.getPrice());
		l1.displayDetails();
		m.displayDetails();
		
	}
}
