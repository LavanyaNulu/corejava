package com.java8features;

@FunctionalInterface
interface Addition {
	int sum(int a, int b);
}

public class AdditionOfNums {

	public static void main(String[] args) {
		Addition a1 = (a, b) -> a + b;
		System.out.println("addition of numbers :" + a1.sum(10, 20));

	};

}
