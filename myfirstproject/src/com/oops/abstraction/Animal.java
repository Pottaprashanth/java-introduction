package com.oops.abstraction;

// By default interface is abstract whether we give or not
public abstract interface Animal {
	public final int a = 10;
	public static int b = 10;
	public static final int d = 10;
	int c = 10;
//	Animal(){
//		
//	}
//	Interfaces cannot have constructors

//	Abstract methods do not specify a body
//	void sound() {
//		
//	}

//	by default interface are public & abstract
	public abstract void eat();

	public abstract void sound();

	public abstract void walk();

	public static void breath() {
		System.out.println("Animals Can breath");
	}

	default void sleep() {
		System.out.println("Animal can Sleep");
	}

	private void hello() {

	}
//	public static void main(String[] args) {
//		System.out.println("Main method");
	//// Animal a=new Animal(); / Cannot instantiate the type Animal
//	}

}
