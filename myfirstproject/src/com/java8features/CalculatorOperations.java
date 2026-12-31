package com.java8features;

public class CalculatorOperations {
	@FunctionalInterface
	interface Calculator {
		int calculate(int a, int b);

		default int doubleResult(int a, int b) {
		
			return calculate(a, b) * 2;
		}

		static int square(int n) {
			return n * n;
		}
	}

	public static void main(String[] args) {
		Calculator add = (a, b) -> a + b;
		Calculator mul = (a, b) -> a * b;

		int res = add.calculate(10, 5);
		System.out.println(res);
		int dres = add.doubleResult(10, 5);
		System.out.println(dres);

		int mres = mul.calculate(10, 5);
		System.out.println(mres);
		int dmres = mul.doubleResult(10, 5);
		System.out.println(dmres);
		int s = Calculator.square(5);
		System.out.println(s);

	}

}
