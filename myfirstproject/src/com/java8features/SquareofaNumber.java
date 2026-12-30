package com.java8features;

@FunctionalInterface
interface Square {
	int findSquare(int i);
}

public class SquareofaNumber {

	public static void main(String[] args) {
		Square s = (i) -> i * i;
		int res=s.findSquare(5);
		System.out.println(res);
	}

}
