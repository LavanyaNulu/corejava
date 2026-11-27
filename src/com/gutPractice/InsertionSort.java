package com.gutPractice;

import java.util.Arrays;

public class InsertionSort {

	public static void main(String[] args) {
		int[] arr = {12,11,13,5,6};
		for(int i=0;i<arr.length;i++) {
			int found = arr[i];
			int j=i-1;
				while(j>=0 && arr[j]> found) {
					arr[j+1]=arr[j];
					j--;
				}
				arr[j+1] = found;
			}
		
		System.out.println(Arrays.toString(arr));

	}

}
