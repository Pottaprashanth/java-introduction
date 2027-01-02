package com.java8features;

import java.util.function.Predicate;

public class TestPredicate01 {
	public static void main(String[] args) {

		Predicate<Integer> e = (n) -> n % 2 == 0;
		System.out.println(e.test(13));

	}

}
