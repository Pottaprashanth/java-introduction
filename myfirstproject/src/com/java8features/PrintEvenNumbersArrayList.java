package com.java8features;

import java.util.Arrays;
import java.util.List;



public class PrintEvenNumbersArrayList {

	public static void main(String[] args) {
	List<Integer> l=Arrays.asList(10, 15, 20, 25, 30, 35, 40, 45, 50);
	
	l.forEach(i->{
		if(i%2==0) {
			System.out.println(i);
		}
	});

	}

}
