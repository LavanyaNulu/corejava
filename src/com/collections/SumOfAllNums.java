package com.collections;

import java.util.ArrayList;

public class SumOfAllNums {

	public static void main(String[] args) {
		ArrayList<Integer> al = new ArrayList<>();
		al.add(20);
		al.add(40);
		al.add(60);
		al.add(80);
		al.add(100);
		al.add(120);
		al.add(140);
		System.out.println(al);
		int sum = 0;
		for (int i = 0; i < al.size(); i++) {
			sum = sum + al.get(i);
		}
		System.out.println("Sum of the Objects is:"+sum);

	}
	

}
