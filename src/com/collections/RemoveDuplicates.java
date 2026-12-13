package com.collections;

import java.util.ArrayList;
import java.util.List;

public class RemoveDuplicates {

	public static void main(String[] args) {
		List<Integer> li = new ArrayList<>();

		li.add(10);
		li.add(20);
		li.add(30);
		li.add(10);
		li.add(30);
		li.add(40);
		System.out.println(li);

		for (int i = 0; i < li.size(); i++) {
			for (int j = i + 1; j < li.size(); j++) {
				if (li.get(i).equals(li.get(j))) {
					int removed = li.remove(j);
					System.out.println("Removed Duplicaes:"+removed);
					j--;
			
				}

			}
		}
		System.out.println(li);

	}

}
