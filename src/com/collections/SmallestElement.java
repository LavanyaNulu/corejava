package com.collections;

import java.util.ArrayList;

public class SmallestElement {

	public static void main(String[] args) {
		ArrayList<Integer> ai = new ArrayList<>();
		ai.add(150);
		ai.add(120);
		ai.add(300);
		ai.add(100);
		ai.add(95);
		System.out.println(ai);

		int min = ai.get(0);
		for (int i = 1; i < ai.size(); i++) {
			if (ai.get(i) < min) {
				min = ai.get(i);
			}
		}
		System.out.println("The smallest Element is:" + min);

	}

}
