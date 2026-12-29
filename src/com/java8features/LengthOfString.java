package com.java8features;

import java.util.function.Function;

public class LengthOfString {

	public static void main(String[] args) {
		Function<String,Integer> f = str -> str.length();
		System.out.println(f.apply("Welcome to Java"));

	}

}
