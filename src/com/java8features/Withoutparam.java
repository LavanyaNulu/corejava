package com.java8features;

@FunctionalInterface
interface Message {
	void display();
}

public class Withoutparam {

	public static void main(String[] args) {
		Message m = () -> System.out.println("Welcome to Java ");

		m.display();
	}
	
	

}
