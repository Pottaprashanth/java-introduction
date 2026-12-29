package com.java8features;

@FunctionalInterface
interface In2 {
	int add(int i, int j);
}

public class TestJ8Demo02 {

	public static void main(String[] args) {

		In2 s = (i, j) -> {
			int sum = i + j;
			return sum;

		};
		int sum = s.add(100, 100);
		System.out.println("Sum of two numbers :" + sum);
	}

}
