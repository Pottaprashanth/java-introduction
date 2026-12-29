package com.java8features;

@FunctionalInterface
interface In1 {
	public abstract void hello();

}

public class TestJ8Demo01 {

	public static void main(String[] args) {
		In1 i = () -> System.out.println("Hello,I am prashanth");

		i.hello();

	}

}
