package com.java8features;

import java.util.function.Function;

public class CubeOfNumber {

	public static void main(String[] args) {
		Function<Integer, Integer> f = n -> n * n * n;
		System.out.println("The Cube of the Number is:" + f.apply(5));

	}
}
