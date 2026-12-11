package com.Arrays;

import java.util.Scanner;

public class TwoSum {

	public static void main(String[] args) {
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter the size of the array:");
//		int n = sc.nextInt();
//		System.out.println("Enter array elements:");
//		sc.next();
//		int arr[] = new int[n];
//		
//		System.out.println("Enter target value:");
//		int t = sc.nextInt();
//		
		int[] arr = {10,20,30,40,50};
		int target=60;
		for(int i=0;i<arr.length;i++) {
//			arr[i]=sc.nextInt();
			for(int j=i+1;j<arr.length;j++) {
				int sum = arr[i]+arr[j];
				if(sum == target) {
					System.out.println("[" +arr[i]+"," + " "+arr[j] +"]");
				}
			}
		}

	}

}
