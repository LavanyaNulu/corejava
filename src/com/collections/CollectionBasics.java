package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class CollectionBasics {

	public static void main(String[] args) {
		Collection<Integer> c = new ArrayList<>();
		c.add(10);
		c.add(20);
		c.add(30);
		c.add(40);
		c.add(50);
		c.add(60);
		System.out.println(c);
		Collection<Integer> c1 = new ArrayList<>();
		c1.add(10);
		c1.add(40);
		System.out.println("The Size of the colllection is:"+c.size());
		if(c.isEmpty()) {
			System.out.println("true");
		}else {
			System.out.println("false");
		}
		System.out.println(c.contains(50));
		System.out.println(c.remove(20));
		System.out.println(c);
//		c.clear();
//		System.out.println(c);
		c.addAll(c1);
		System.out.println(c);
		System.out.println(c.containsAll(c1));
		System.out.println(c.retainAll(c1));
		System.out.println(c);

	}

}
