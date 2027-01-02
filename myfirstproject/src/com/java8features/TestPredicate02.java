package com.java8features;

import java.util.function.Predicate;

public class TestPredicate02 {

	public static void main(String[] args) {
		Predicate<String> p=s->s.length()>10;
		System.out.println(p.test("Prashanth"));
		
		Predicate<Double> p1=d->d>50000.00;
		System.out.println(p1.test(60000.00));
		
		
		
		
	}

}
