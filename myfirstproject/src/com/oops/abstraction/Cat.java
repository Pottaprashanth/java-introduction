package com.oops.abstraction;

public class Cat implements Animal{

	@Override
	public void eat() {
		
		System.out.println("Cat can eat rat");
	}

	@Override
	public void sound() {
		System.out.println("Cat can sounds like Meow Meow");
	}

	@Override
	public void walk() {
		System.out.println("cat can walk like a cat walk");
		
	}

}
