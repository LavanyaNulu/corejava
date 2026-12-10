package com.exeptionHandling;

import java.util.Scanner;

class InvaliAgeException extends Exception {
	InvaliAgeException(String msg) {
		super(msg);
	}
}

	public class CustamisedException {
		String voterId;
		String name;
		int age;

		public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			int age = sc.nextInt();
			try {
				if (age < 18) {
					throw new InvaliAgeException("Age Must be GreaterThan 18");
				}

			} catch (InvaliAgeException e) {
				System.out.println(e.getMessage());
			}
		}

	}

