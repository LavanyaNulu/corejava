package com.java8features;

import java.util.function.Predicate;

public class PositiveNegitive {

	public static void main(String[] args) {
		Predicate<Integer> i = n -> n > 0;
		 
		System.out.println(i.test(10) ? "Positive" : "Negitive");
		System.out.println(i.test(-8) ? "+ve" : "-ve");

	}

}
