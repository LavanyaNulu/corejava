package com.collections;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SearchAnElement {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		List<Integer> al = new ArrayList<>();
		al.add(5);
		al.add(6);
		al.add(7);
		al.add(8);
		al.add(9);
		al.add(3);
		al.add(4);
		System.out.println(al);
		System.out.println("Enter the Search Element:");
		int search = sc.nextInt();
		
		boolean found=false;
		for(int i=0;i<al.size();i++) {
			if(al.get(i) == search) {
				System.out.println("Element Found at: "+i);
				found=true;
				break;
			} 
		}
		if(found == false) {
			System.out.println("Element Not Found at any Index");
		}
		

	}

}
