package com.oops;

public class Cat implements Animal {

	@Override
	public void eat() {
		System.out.println("Cat eats Rat");
		
	}

	@Override
	public void sound() {
System.out.println("Miow Miow");		
	}

	@Override
	public void walk() {
		System.out.println("Cat walk like cat walk");
		
	}

}
