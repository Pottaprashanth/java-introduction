package com.oops.abstraction;

public class Monkey implements Animal {

	@Override
	public void eat() {
		System.out.println("Monkey Eats");
		
	}

	@Override
	public void sound() {
		System.out.println("Monkey Sounds");
		
	}

	@Override
	public void walk() {
		System.out.println("Monkey Walks");
		
	}

}
