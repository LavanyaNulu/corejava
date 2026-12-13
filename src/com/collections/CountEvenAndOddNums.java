package com.collections;

import java.util.ArrayList;

public class CountEvenAndOddNums {

	public static void main(String[] args) {
		ArrayList<Integer> al = new ArrayList<>();
		al.add(12);
		al.add(13);
		al.add(22);
		al.add(23);
		al.add(32);
		al.add(33);
		al.add(42);
		al.add(43);
		System.out.println(al);
		
		int even=0;
		int odd=0;
		for(int i=0;i<al.size();i++) {
			int n= al.get(i);
			if(n % 2 == 0) {
				even++;
			} else {
				odd++;
			}
		}
		System.out.println("Even Numbers Count is:"+even);
		System.out.println("Odd numbers count is:"+odd);

	}

}
