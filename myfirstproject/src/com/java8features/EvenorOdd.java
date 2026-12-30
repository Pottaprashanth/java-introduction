package com.java8features;

public class EvenorOdd {
	@FunctionalInterface
	interface EvenOdd {
		boolean isEven(int i);
	}

	public static void main(String[] args) {
		EvenOdd e = (i) -> i % 2 == 0;
		boolean res = e.isEven(-7);
		if (res) {
			System.out.println("Even");
		} else

			System.out.println("Odd");
	}

}
