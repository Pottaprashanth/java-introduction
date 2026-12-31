package com.java8features;

public class PracticeProgram1 {
	@FunctionalInterface
	interface Message {
		void show();

		default void display() {
			System.out.println("Welcome to Java 8");
		}

		static void print() {
			System.out.println("Learning Static Methods");
		}
	}

	public static void main(String[] args) {

		Message m = () -> System.out.println("Hello Prashanth");
		m.show();
		m.display();
		Message.print();

	}

}
