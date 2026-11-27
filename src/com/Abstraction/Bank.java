package com.Abstraction;

public class Bank {

	public static void main(String[] args) {
	
		Payment c = new CreditCardPayment();
		Payment u = new UPIPayment();
		c.displayMessage();
		c.makePayment();
		
		u.makePayment();

	}

}
