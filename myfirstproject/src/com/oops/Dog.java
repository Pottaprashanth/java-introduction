package com.oops;

public class Dog implements Animal {
 
	public void sound() {
		System.out.println("Bow Bow");
		
	}
	public void eat() {
		System.out.println("Dogs eat Non-veg");
	}
	public void walk() {
		System.out.println("Dog walking");
	}
	@Override
	public void sleep() {
		System.out.println("Dog sleep");
		
	}
}
