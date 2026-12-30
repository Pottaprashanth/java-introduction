package com.codingproblems;

public class ReverseOfaString {
	public static void main(String[] args) {
		String name = "prashanth";
		String rev = "";
		for (int i = name.length() - 1; i >= 0; i--) {
			rev = rev + name.charAt(i);

		}
		System.out.println(rev);
	}
}
