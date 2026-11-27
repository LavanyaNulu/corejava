package com.exeptionHandling;

import java.util.Scanner;

public class TestUnCh1 {

	public static void main(String[] args) {
		System.out.println("Main Method Started");

		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter first  value:");
		int a = sc.nextInt();

		System.out.println("Enter second value: ");
		int b = sc.nextInt();
		try {
			System.out.println(a/b);
			
		} catch (Exception e) {
			System.out.println("Catch Block");
			System.out.println(e);
			

		}

	}

}
