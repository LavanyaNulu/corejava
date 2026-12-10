package com.exeptionHandling;

import java.util.Scanner;

class InvalidLicenseNumberException extends Exception {
	InvalidLicenseNumberException(String msg) {
		super(msg);
	}
}

class InvalidAgeForRegistrationException extends Exception {
	InvalidAgeForRegistrationException(String msg) {
		super(msg);
	}
}

class DrivingTestNotQualifiedException extends Exception{
	DrivingTestNotQualifiedException (String msg){
		super(msg);
	}
}

class InsufficientAmountException extends Exception{
	InsufficientAmountException (String msg){
		super(msg);
	}
}

public class RegistrationForm {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Welcome to Registration form");

		System.out.println("Enter age:");
		int age = sc.nextInt();
		try {

			if (age < 18) {
				throw new InvalidAgeForRegistrationException("Your age must be Greaerthan 18");
			}
		} catch (Exception e) {
			System.out.println(e);
		}

		System.out.println("Enter the License Number:");
		String licenseNum = sc.next();
		sc.nextLine();
		try {

			if (licenseNum.length() < 8) {
				throw new InvalidLicenseNumberException("License Number Must be Greater Than 8");
			}
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

		System.out.println("Enter Drive Qualifed in the form of (true/false)");
		boolean istestQualified = sc.nextBoolean();
		sc.nextLine();
		try {
			if(!istestQualified)
			throw new DrivingTestNotQualifiedException ("plaese check the Qualified requirements");
		}catch(Exception e) {
			System.out.println(e);
		}

		System.out.println("Enter the Amount:");
		double amount = sc.nextDouble();
		sc.nextLine();
		try {
			if(amount < 1500) 
				throw new InsufficientAmountException ("Amount must be Greaterthan 1500");
		} catch(Exception e) {
			System.out.println(e);
		}
		
		System.out.println("Thank You");

	}
	
	

}
