package com.oops.abstraction;

public class Dog implements Animal {

	@Override
	public void eat() {
		System.out.println("Dog Eats");

	}

	@Override
	public void sound() {

		System.out.println("Dog Sound");
	}

	@Override
	public void walk() {
		System.out.println("Dog walk");

	}

	@Override
	public void sleep() {
		System.out.println("Dogs can sleep");

	}
}
