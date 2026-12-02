package com.oops;

public interface Animal {
	public abstract void eat();
	public abstract void sound();
	public  abstract void walk();
	default void sleep() {
		System.out.println("Animal can sleep");
	}

}
