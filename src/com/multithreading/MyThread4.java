package com.multithreading;

public class MyThread4 extends Thread implements Runnable {

	public static void main(String[] args) {
		System.out.println("Main Method Started");
//		for (int i = 0; i <= 10; i++) {
//			System.out.println("Main : " + i);
//		}
		
		MyThread4 t = new MyThread4();
		MyThread4 t1 = new MyThread4();

		t.start();
		t1.start();

	}

	@Override
	public void run() {
		System.out.println(Thread.currentThread().getName());
		for (int i = 0; i < 10; i++) {
			
			System.out.println("Run : " + i);
			Thread.yield();
		}

	}

}
