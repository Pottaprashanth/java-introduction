package com.java8features;

public class LargestofThreeNumbers {
	@FunctionalInterface
	interface Largest {
		int findLargest(int a, int b, int c);
	}

	public static void main(String[] args) {
//		Largest l = (a, b, c) -> {
//			if (a >= b && a >= c) {
//				return a;
//			} else if (b >=a && b >= c) {
//				return b;
//			} else {
//				return c;
//			}
//		};
		
		Largest l=(a,b,c)->a>=b ?( a>=c? a:c):(b>=c?b:c);
		
		int res = l.findLargest(50, 50, 30);
		System.out.println(res);
	}

}
