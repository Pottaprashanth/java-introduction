package com.java8features;

import java.util.function.Predicate;

public class TestPFICheckPositiveNumber {

	public static void main(String[] args) {
		Predicate<Integer> p = n -> n > 0;
		if (p.test(-10)) {
			System.out.println("Positive");
		} else {
			System.out.println(" Not Positive");
		}
	}

}
