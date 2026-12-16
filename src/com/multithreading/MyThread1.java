package com.multithreading;

public class MyThread1 extends Thread {
	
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
		
		MyThread1 m =new MyThread1();
		m.start();

		for (int i = 0; i < 10; i++) {
			System.out.println("Main");
		}
		System.out.println("Main Method ended");

	}

}
