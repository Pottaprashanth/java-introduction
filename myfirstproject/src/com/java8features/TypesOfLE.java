package com.java8features;

@FunctionalInterface
interface Demo {
//	Without parameters and without return value
//	void display();

//	With a single parameter
//	void display(String s);

//	With multiple parameters
//	void add(int a, int b);

//	With a return value
//	int add(int a, int b);

//	Without parameters but with a return value
//	String getName();

//	With multiple statements
	int calculate(int a, int b);

}

public class TypesOfLE {

	public static void main(String[] args) {
//		Demo d = () -> System.out.println("hello");
//		d.display();

//		Demo d = (s) -> System.out.println("hello  " + s);
//		d.display("Prashanth");

//		Demo d = (a, b) -> System.out.println("Addition is  " + (a + b));
//		d.add(10, 20);

//		Demo d = (a, b) -> a + b;
//		int sum = d.add(10, 20);
//		System.out.println("Addition is  " + sum);
//		d.add(10, 20);
//		
//		Demo d=()->"Prashanth";
//		System.out.println(d.getName());

		Demo d = (a, b) -> {
			int sum = a + b;
			int square = sum + sum;

			return square;
		};
		System.out.println(d.calculate(10, 20));
	}

}
