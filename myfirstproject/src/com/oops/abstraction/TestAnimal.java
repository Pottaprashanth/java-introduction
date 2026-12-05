package com.oops.abstraction;

public class TestAnimal {

	public static void main(String[] args) {
		System.out.println("welcome to Animal Park");
		System.out.println("Cat information");
//		upcasting is the process of Abstraction
		Animal c = new Cat();

		c.eat();
		c.walk();
		c.sound();
		c.sleep();
		Animal.breath();

		System.out.println("Dog information");

		Animal d = new Dog();

		d.eat();
		d.walk();
		d.sound();
		d.sleep();

		System.out.println("Dog information");
		Animal m = new Monkey();

		m.eat();
		m.walk();
		m.sound();
		m.sleep();
	}

}
