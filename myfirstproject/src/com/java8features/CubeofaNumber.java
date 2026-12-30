package com.java8features;

@FunctionalInterface
interface Cube {
	int findCube(int n);
}

public class CubeofaNumber {

	public static void main(String[] args) {
		Cube c = (n) -> {
			return n * n * n;
		};
		int result = c.findCube(2);
		System.out.println(result);
	}

}
