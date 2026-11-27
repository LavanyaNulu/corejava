package com.gutPractice;

import java.util.Scanner;

public class TargetValue {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size the array:");
		int n = sc.nextInt();
		int[] arr = new int[n];
		System.out.println("Enter the Array Elements:");
		
		for(int i=0;i<arr.length;i++) {
			arr[i] = sc.nextInt();
		}
		int low= 0;
		int high = arr.length-1;
		int result =-1;
		System.out.println("Enter the target value:");
		int target = sc.nextInt();
		while(low <= high) {
//			int mid = low + (high-low)/2;
			int mid = (low+high)/2;
			if(arr[mid] == target) {
				result = mid;
				break;
			} else if(arr[mid]< target) {
				low= mid+1;
			} else {
				high = mid-1;
			}
			
		}
		if(result !=-1) {
			System.out.println("Element found at index :"+result);
		}
		else {
			System.out.println("Element Not found");
		}
	
		

	}

}
