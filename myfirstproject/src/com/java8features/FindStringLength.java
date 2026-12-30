package com.java8features;

public class FindStringLength {
	@FunctionalInterface
	interface StringLength {
		int findLength(String s);
	}

	public static void main(String[] args) {
		StringLength sl = (s) -> s.length();
		int res = sl.findLength("Prashanth");
		System.out.println(res);
	}

}
