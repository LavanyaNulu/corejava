package com.multithreading;

class Resource {
	int i = 0;
//	boolean status = false;

	public void put(int i) {
		this.i = i;
		System.out.println("PUT :" + i);
	}

	public void get() {
		System.out.println("GET :" + i);
	}
}

class Producer implements Runnable {

	Resource r;

	Producer(Resource r) {
		this.r = r;
		Thread t = new Thread(this, "Producer");
		t.start();
	}

	@Override
	public void run() {
		int i = 0;
		while (true) {
			try {
				r.put(i++);
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}

	}

}

class Consumer implements Runnable {
	Resource r;

	Consumer(Resource r) {
		this.r = r;
		Thread t = new Thread(this, "Consumer");
		t.start();

	}

	@Override
	public void run() {
		int i = 0;
		while (true) {
			try {
				r.get();
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}

	}

}

public class TestSimulationDemo {

	public static void main(String[] args) {
		System.out.println("Main Method Started");
		Resource r = new Resource();
		Producer p = new Producer(r);
		Consumer c = new Consumer(r);

	}

}
