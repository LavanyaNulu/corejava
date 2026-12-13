package com.collections;

import java.util.ArrayList;
import java.util.List;

public class ElementsInReverseOrder {
	
	public static void main(String[] args) {
		List<Integer> li = new ArrayList<>();
		li.add(90);
		li.add(100);
		li.add(110);
		li.add(120);
		li.add(130);
		li.add(140);
		System.out.println(li);
//		System.out.println("Reverse of the list is:"+li.reversed());
		
		for(int i=li.size()-1;i>=0;i--) {
			System.out.println(li.get(i));
		}
	}

}
