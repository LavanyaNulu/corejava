package com.java8features;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class MaxElement {

	public static void main(String[] args) {
		List<Integer> li = Arrays.asList(1, 2, 3, 4, 5, 6);

		List<Integer> l = li.stream()
				.map(n -> n)
//				.sorted(Comparator.reverseOrder())
				.sorted((a,b) -> b.compareTo(a))
				.limit(1)
				.toList();
		

		System.out.println(l);
		

	}

}
