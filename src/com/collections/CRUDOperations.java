package com.collections;

import java.util.HashMap;
import java.util.Map;

public class CRUDOperations {

	public static void main(String[] args) {
		Map<Integer,String> student = new HashMap<>();
		
		student.put(101, "Lavanya");
		student.put(102, "Supraja");
		student.put(103, "Pujitha");
		
		student.put(102, "Kumari Supraja");//it Overwrites the below Value of 102
		System.out.println(student);
		
		System.out.println("103:"+student.get(103));
//		Returns the value to which the specified key is mapped, or defaultValue if this map contains no mapping for the key.
		System.out.println("105:"+student.getOrDefault(105, "Student with this number is not Found"));
		
		student.remove(103);
		System.out.println(student);
		}

}
