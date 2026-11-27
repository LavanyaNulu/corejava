package com.Abstraction;

public class CreditCardPayment implements Payment{

	@Override
	public void makePayment() {
		System.out.println("This Method is related Credit Card Details");
	}

}
