package com.multithreading;

public class TestStudent extends Thread {
	String studentName;
	int percentage;
	
	TestStudent (String studentName,int percentage ){
		this.studentName = studentName;
		this.percentage = percentage;
		Thread t = new Thread(this,"TestStudent");
	}
	
	@Override
	public void run() {
		System.out.println("Student Name:"+ studentName);
		System.out.println("percentage :"+percentage);
		
		
	}

	public static void main(String[] args) {
		TestStudent s1 = new TestStudent("Lavanya",95);
		TestStudent s2 = new TestStudent("Sai",93);
		TestStudent s3 = new TestStudent("Manusri",100);
		s1.start();
		s2.start();
		s3.start();
		

	}

}
