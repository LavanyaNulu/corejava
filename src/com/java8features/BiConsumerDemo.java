package com.java8features;

import java.util.function.BiConsumer;

public class BiConsumerDemo {

	public static void main(String[] args) {
		BiConsumer<Integer, Integer> c = (a,b) -> System.out.println(a*b);
		c.accept(5,6);

	}

}
