package com.java8features;

interface Demo{
	void show();
}

public class TestDemo {

	public static void main(String[] args) {
		Demo d = ()-> {
			System.out.println("Hello Welcome to Java 8 Features");
		};
		d.show();
		

	}

}
