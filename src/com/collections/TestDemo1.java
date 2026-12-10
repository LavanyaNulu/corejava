package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class TestDemo1 {

	public static void main(String[] args) {
		System.out.println("Main Method Started");
		Collection<Object> c = new ArrayList<>();
//		c.add(10);
//		c.add(20);
		System.out.println(c);
		Collection<Integer> c1 = new ArrayList<>();
		c1.add(30);
		c1.add(40);
		System.out.println(c1);

		Collection<String> c2 = new ArrayList<>();
		c2.add("Lavanya");
		c2.add("Durga Bhavani");
		System.out.println(c2);
		c.addAll(c2);
		c.addAll(c1);
		System.out.println(c);
//		c.remove(30);
		System.out.println(c.removeAll(c2));

		System.out.println("main Method Ended");

	}

}
