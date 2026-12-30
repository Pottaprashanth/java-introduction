package com.java8features;

public class CheckPrimeNumber {
	@FunctionalInterface
	interface PrimeNumber {
		boolean isPrime(int n);
	}

	public static void main(String[] args) {
		PrimeNumber p = (n) -> {
			if (n <= 1) {
				return false;
			}
			for (int i = 2; i <= n / 2; i++) {
				if (n % i == 0) {
					return false;
				}
			}
			return true;
		};
		boolean res = p.isPrime(17);
		if (res) {
			System.out.println("Prime");
		} else {
			System.out.println("Not Prime");
		}
	}

}
