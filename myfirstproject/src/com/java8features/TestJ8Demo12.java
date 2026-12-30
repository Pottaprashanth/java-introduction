package com.java8features;

import java.sql.Date;
import java.util.function.Supplier;

public class TestJ8Demo12 {

	public static void main(String[] args) {
		System.out.println((int) (Math.random() * 10));
		Supplier<java.util.Date> sp2 = () -> {
			java.util.Date d = new java.util.Date();
			return d;
		};
		System.out.println(sp2.get());

		Supplier<String> sp1 = () -> {
			String otp = "";
			for (int i = 1; i <= 6; i++) {
				otp = otp + (int) (Math.random() * 10);
			}
			return otp;
		};
		System.out.println(sp1.get());

		Supplier<String> sp = () -> {
			String s1 = "java";
			String s2 = " Very simple";
			return s1 + s2;
		};
		System.out.println(sp.get());
	}

}
