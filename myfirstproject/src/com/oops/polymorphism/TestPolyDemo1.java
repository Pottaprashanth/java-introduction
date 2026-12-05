package com.oops.polymorphism;

public class TestPolyDemo1 {
	void addition() {
		System.out.println("Addition Method call with no args");
	}

//	The variable argument type int of the method addition must be the last parameter
	void addition(String a, int... numbers) {
		int s = 0;
		for (int n : numbers) {
			s += n;
		}

		System.out.println("Addition Method call with 1 args: " + s);

	}
//
//	void addition(int i, int j) {
//		System.out.println("Addition Method call with 2args: " + (i + j));
//	}
//
//	private void addition(int i, int j, int k) {
//
//		System.out.println("Addition Method call with 3args: " + (i + j + k));
//	}
//	private void addition(int i, int j, int k,int l) {
//
//		System.out.println("Addition Method call with 4args: " + (i + j +k+l ));
//	}

	void main(String[] args) {
		addition();
		addition("A", 10);
		addition("A", 10, 20);
		addition("A", 10, 20, 30);
		addition("A", 10, 20, 30, 40);
		addition("A", 10, 20, 30, 40, 50);

	}

}
