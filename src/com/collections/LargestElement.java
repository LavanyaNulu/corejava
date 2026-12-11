package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class LargestElement {

	public static void main(String[] args) {
		Collection<Integer> c = new ArrayList<>();
		c.add(20);
		c.add(30);
		c.add(90);
		c.add(50);
		c.add(70);
		c.add(80);
		c.add(10);

		int max = Integer.MIN_VALUE;

		for (int num : c) {
			if (num > max) {
				max = num;
			}

		}
		System.out.println("The Largest Number is:" + max);

	}

}
