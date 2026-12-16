package com.multithreading;

class AudioThread extends Thread {
	@Override
	public void run() {
		System.out.println("Audio Thread Stared");
		for (int i = 0; i < 10; i++) {
			System.out.println("Audio :" + i);
		}
		System.out.println("Audio thread Ended");

	}

}

class VideoThread extends Thread {
	@Override
	public void run() {
		System.out.println("Video Thread Stared");
		for (int i = 0; i < 10; i++) {
			System.out.println("video :" + i);
		}

		System.out.println("Audio thread Ended");
	}
}

class TimerThread extends Thread {
	@Override
	public void run() {
		System.out.println("Timer Thread Stared");
		for (int i = 0; i < 10; i++) {
			System.out.println("Timer :" + i);
		}

		System.out.println("Audio thread Ended");

	}

}

public class TestDemo3 {

	public static void main(String[] args) {
		System.out.println("Main Method Started");
		
		AudioThread a = new AudioThread();
		VideoThread v = new VideoThread();
		TimerThread t = new TimerThread();
		System.out.println("Main Method Ended");

	}

}
