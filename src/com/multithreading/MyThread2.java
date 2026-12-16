package com.multithreading;

public class MyThread2 implements Runnable {
	@Override
	public void run() {
		System.out.println("Run Method Started");
		for(int i=0;i<10;i++) {
			System.out.println("Run");
		}
		System.out.println("Run Method Ended");
	}


	public static void main(String[] args) {
System.out.println("Main Method Started");
		
		MyThread2 m1 =new MyThread2();
		Thread t = new Thread(m1);
//		only main because there is functionalities 
//		in thread class run method
		t.start();
		
//		m1.start();

		for (int i = 0; i < 10; i++) {
			System.out.println("Main");
		}
		System.out.println("Main Method ended");
		

	}

}
