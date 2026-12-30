package com.java8features;

import java.util.function.Predicate;

public class TestJ8Demo09 {

	public static void main(String[] args) {
	Predicate<Integer> p1=(i)->i%2==0;
	System.out.println(p1.test(10));
	
	Predicate<String>p2=(s)->s.length()>15;
	System.out.println(p2.test("Prashanth"));

	Predicate<Double> p3=(d)->d>50000.0;
	System.out.println(p3.test(60000.0));
	}
	

}
