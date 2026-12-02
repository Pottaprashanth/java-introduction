package com.oops;

public class TestAnimal {

	public static void main(String[] args) {
		System.out.println("Cat information");
		Animal c = new Cat();
		c.eat();
		c.walk();
		c.sound();
		c.sleep();
		
		System.out.println("Dog information");
		Animal d = new Dog();
		d.eat();
		d.walk();
		d.sound();
		d.sleep();
	}

}
