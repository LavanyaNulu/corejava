package com.Abstraction;

public interface Payment {
	
	abstract void makePayment();
	default void displayMessage() {
		System.out.println("Hello Welcome to Our Bank:");
		
	}

}
