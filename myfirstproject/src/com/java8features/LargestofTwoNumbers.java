package com.java8features;

public class LargestofTwoNumbers {
	@FunctionalInterface
	interface Largest {
		int findLargest(int a, int b);
	}

	public static void main(String[] args) {

//		Largest l = (a, b) -> {
//			if (a > b) {
//				return a;
//			} else {
//				return b;
//			}
//
//		};

		Largest l=(a,b)->a>b?a:b;
		int res = l.findLargest(10, 20);
		System.out.println(res);

	}

}
