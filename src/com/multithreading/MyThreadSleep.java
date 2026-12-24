package com.multithreading;

class Thread1 extends Thread{
	@Override
	public void run() {
		for(int i=0;i<10;i++) {
			System.out.println(i);
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
			System.out.println("Interrupted Exception");
				e.printStackTrace();
			}
		}
	}
}

public class MyThreadSleep {

	public static void main(String[] args) {
		System.out.println("Main Method Started");
		Thread1 t1 = new Thread1();
		Thread1 t2 = new Thread1();
		t1.start();
		t2.start();
		
		System.out.println("Main Method Ended");

	}

}
