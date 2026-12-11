package com.collections;

import java.util.ArrayList;
import java.util.List;

public class MissingNumberInColection {

	public static void main(String[] args) {
		List<Integer> li = new ArrayList<>();
		li.add(1);
		li.add(2);
		li.add(4);
		li.add(5);
		li.add(6);
		li.add(7);
		System.out.println(li);
		
//		for(int i=1;i <= li.size()+1;i++) {
//			if(!li.contains(i)) {
//				System.out.println(i);
//				
//			}
//		}
		
//		for(int i=0;i<li.size()-1;i++) {
//			if(li.get(i+1)-li.get(i) != 1) {
//				System.out.println("Missing number is:" +(li.get(i)+1));
//			}
//		}
		
		
	}

}
