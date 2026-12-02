package com.exceptionhandling;

import java.util.Scanner;

public class BusBooking {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
	try {
		System.out.println("Enter age");
		int age=sc.nextInt();
		if(age<=0) 
		throw new AgeException("InvalidAgeException");
		
	}catch(Exception e) {
		System.err.println(e);
	}
	try {
		System.out.println("Enter amount ");
		int amount=sc.nextInt();
		if(amount<0) {
			throw new AmountException("Invalid Amount Exception");
		}
		
	}catch(AmountException e) {
		System.err.println(e);
	}

}
}
