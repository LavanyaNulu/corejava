package com.collections;

import java.util.ArrayList;
import java.util.List;

public class SecondLargest {

	public static void main(String[] args) {
		  List<Integer> li = new ArrayList<>();
		  li.add(10);
		  li.add(20);
		  li.add(30);
		  li.add(70);
		  li.add(90);
		  li.add(120);
		  int largest =0;
		  int secondlargest=0;
		  for(int i=0;i<li.size();i++) {
			  if(li.get(i) > largest) {
				  secondlargest = largest;
				  largest=li.get(i);
			  } else if(li.get(i)> secondlargest && li.get(i)!= largest){
				 secondlargest = li.get(i);
			  }
		  }
		  System.out.println("Second Largest Number is:"+secondlargest);


	}

}
