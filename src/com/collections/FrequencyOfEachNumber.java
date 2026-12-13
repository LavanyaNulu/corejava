package com.collections;

import java.util.ArrayList;
import java.util.List;

  public class FrequencyOfEachNumber {

	public static void main(String[] args) {
		List<Integer> li = new ArrayList<>();
		li.add(10);
		li.add(20);
		li.add(30);
		li.add(40);
		li.add(10);
		li.add(20);
		li.add(40);

		for (int i = 0; i < li.size(); i++) {
			int n = li.get(i);
			int count = 0;
			if (li.indexOf(n) == i) {
				for (int j = 0; j < li.size(); j++) {
					if (n == li.get(j)) {
						count++;
					}
				}
				System.out.println(n + ":" + count);

			}
		}

	}

}
