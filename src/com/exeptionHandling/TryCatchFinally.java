package com.exeptionHandling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class TryCatchFinally {

	public static void main(String[] args) {
		try {
			System.out.println("In try");
			try {
				int[] arr = { 10, 20, 30 };
				int sum = 0;
				try {
					System.out.println(arr[5]);
				} catch (ArrayIndexOutOfBoundsException e) {
					System.out.println(e.getMessage());
				}

				for (int i = 0; i < arr.length; i++) {
					sum = sum + arr[i];
				}
				int avg = sum / 0;

			} catch (ArithmeticException e) {
				System.out.println(e);

			}
			try {

				String s = null;
				System.out.println(s.equals(0));

			} catch (NullPointerException a) {
				System.out.println(a);
			}

			try {
				String l = "Hello";
				System.out.println(l.charAt(5));
			} catch (Exception c) {
				System.out.println(c);
			}

			try {
				String o = "one";
				int i = Integer.parseInt(o);
			} catch (NumberFormatException e) {
				System.out.println(e);
			}
			try {
				Scanner sc = new Scanner(System.in);
				System.out.println("Enter a value:");
				int val = sc.nextInt();

			}catch(InputMismatchException im) {
				System.out.println(im);
			}
		} catch (Exception ex) {
			System.out.println(ex);
		}

//		try {
		// System.out.println(0.0/0.0);NaN / System.out.println(10/0.0);Infinity / Any
		// thing by 0. will prints infinity.. / System.out.println(10.0/10.0);1.0
//		System.out.println(0.0/10.0);
//		System.out.println(5/0.0);
		//		System.out.println(0/0.0);NaN
//	} catch(Exception e) {
//		System.out.println(e);
//	}

	}
	
}
