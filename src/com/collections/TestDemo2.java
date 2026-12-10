package com.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

public class TestDemo2 {

	public static void main(String[] args) {
		Collection<Integer> c = Arrays.asList(10,25,20,25,30,35);
//		c.add(10);
//		c.add(15);
//		c.add(20);
//		c.add(25);
//		c.add(30);
//		c.add(35);
		Iterator<Integer> itr = c.iterator();
//		while (itr.hasNext()) {
//			Integer i = itr.next();
//			if(i%2 == 0) {
//				System.out.println(i);
//			} if(i % 5 == 0) {
//				itr.remove();
//			
//			}
//		}
		System.out.println(c);

	}

}
