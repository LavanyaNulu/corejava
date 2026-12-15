package com.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MergeList {

	public static void main(String[] args) {
		List<Integer> li = new ArrayList<>();
		li.add(1);
		li.add(3);
		li.add(5);
		System.out.println("First Lis:" + li);
		List<Integer> l = new ArrayList<>();
		l.add(2);
		l.add(4);
		l.add(6);
		System.out.println("Second List:" + l);
		li.addAll(l);
//		System.out.println("Merged List is:" +li);
//		Collections.sort(li);
//		System.out.println("Sorted List Is:"+ li);

		for (int i = 0; i < li.size(); i++) {
			for (int j = 1; j < li.size() - 1 - i; j++) {
				if (li.get(j) > li.get(j + 1)) {
					int temp = li.get(j);
					li.set(j, li.get(j + 1));
					li.set(j + 1, temp);

				}
			}
		}
		System.out.println(li);
	}

}
