package com.oops;

import java.util.Scanner;

class ParentPayment{
	String custName;
	int amount;
	
	Scanner sc = new Scanner(System.in);
	public ParentPayment(String custName, int amount) {
		super();
		this.custName = custName;
		this.amount = amount;
	}


	void makePayment() {
		System.out.println("Payment Method ");
	
	}
}

class UPIPayment extends ParentPayment{
	


private String upi;

public UPIPayment(String custName, int amount, String upi) {
		super(custName, amount);
		this.upi = upi;
	}
@Override
void makePayment() {
	System.out.println("Payment Method ");
	System.out.println("Enter the Customer Name:"+custName);
	System.out.println("Enter the Amount:"+amount);
	System.out.println("Enter the UPI ID:");
	String upi = sc.nextLine();
	if(upi.matches("^[a-zA-Z0-9._-]+@[a-zA-Z0-9]+$")) {
		System.out.println("Valid UPI ");
	}
	else {
		System.out.println("Invalid UPI Id");
	}
}

class CardPayment extends ParentPayment{

	private long cardNum;
	private int cvv;

	public CardPayment(String custName, int amount,long cardNum,int cvv) {
		super(custName, amount);
		this.cardNum = cardNum;
		this.cvv = cvv;
	}
		
		@Override
		void makePayment() {
			System.out.println("Payment Method ");
			System.out.println("Enter the Customer Name:"+custName);
			System.out.println("Enter the Amount:"+amount);
			System.out.println("Enter the Card Number: ");
			int cNum = sc.nextInt();
			
				
			
		
	
	
	
	
}

class CashPayment extends ParentPayment{

	public CashPayment(String custName, int amount) {
		super(custName, amount);
		// TODO Auto-generated constructor stub
	}
	
	
}

public class Payment {
	Scanner sc = new Scanner(System.in);
	
	
	

	public static void main(String[] args) {
		

	}
	
}
}
}

