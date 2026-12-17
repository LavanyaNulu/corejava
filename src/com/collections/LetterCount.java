package com.collections;

import java.util.HashMap;
import java.util.Map;

public class LetterCount {

	public static void main(String[] args) {
//		String str = "Hello";
//		Map<Character, Integer> m = new HashMap<>();
//		for (int i = 0; i < str.length(); i++) {
//			char ch = str.charAt(i);
//			if (m.containsKey(ch)) {
//				m.put(ch, m.get(ch) + 1);
//			} else {
//				m.put(ch, 1);
//			}
//
//		}
////		System.out.println(m);
//		for (char key : m.keySet()) {
//			System.out.println(key + " = " + m.get(key));
//		}
		
		
		
		
		String str = "Lavanya";
		Map<Character,Integer> m = new HashMap<>();
		for(int i=0;i<str.length();i++) {
			char ch = str.charAt(i);
			if(m.containsKey(ch)) {
				m.put(ch, m.get(ch)+1);
			} else {
				m.put(ch, 1);
			}
		}
		System.out.println(m);

	}

}
