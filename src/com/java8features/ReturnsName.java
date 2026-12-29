package com.java8features;

import java.util.function.Supplier;

public class ReturnsName {

	public static void main(String[] args) {
		Supplier<String> s =() -> "VCube software Solutions";
		System.out.println(s.get());

	}

}
