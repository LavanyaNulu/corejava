package com.java8features;

import java.util.function.Predicate;

public class EvenOdd {

	public static void main(String[] args) {
		Predicate<Integer> p = n -> n % 2 == 0;
		System.out.println(p.test(20));
		System.out.println(p.test(7));
		
	}

}
