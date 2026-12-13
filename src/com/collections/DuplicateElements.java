package com.collections;

import java.util.ArrayList;
import java.util.List;

public class DuplicateElements {

	public static void main(String[] args) {
		List<Integer> li = new ArrayList<>();
		li.add(10);
		li.add(20);
		li.add(30);
		li.add(10);
		li.add(30);
		System.out.println(li);
		
		for(int i=0;i<li.size()-1;i++) {
			for(int j=i+1;j<li.size();j++) {
			if(li.get(j) == li.get(i)) {
				System.out.println(li.get(i));
			}
			}
		}

	}

}
