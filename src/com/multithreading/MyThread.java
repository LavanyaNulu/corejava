package com.multithreading;

public class MyThread extends Thread implements Runnable{
	
	@Override
	public void run() {
		System.out.println("run method started");
		for (int i = 0; i < 10; i++) {
			System.out.println("run:" + i);
		}
		System.out.println("run method ended");
	}

	public static void main(String[] args) {
		System.out.println("Main Method Started");
		MyThread t = new MyThread();
//		t.run();
		t.start();

		for (int i = 0; i < 10; i++) {
			System.out.println("main:" + i);
		}

		System.out.println("Main method ended");

	}

}
