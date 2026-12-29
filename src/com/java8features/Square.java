package com.java8features;

import java.util.function.Function;

public class Square {

	public static void main(String[] args) {
		
		///Function
		Function<Integer,Integer> f = n-> n*n;
		System.out.println(f.apply(5));
		
	

	}

}
