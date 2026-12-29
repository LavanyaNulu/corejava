package com.java8features;

import java.util.function.Consumer;

public class PrintNameUsingConsumer {

	public static void main(String[] args) {
		Consumer<String> c = name -> System.out.println(name);
		c.accept("Lavanya");
		c.accept("Sai");

	}

}
