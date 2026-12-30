package com.java8features;

import java.util.function.Consumer;

public class TestJ8Demo11 {

	public static void main(String[] args) {
		Consumer<String> c1 = (s) -> System.out.println(s);
		c1.accept("Java is simple");
        
		Consumer<Integer> c2=(i)-> {
			int a=100;
			System.out.println(a*i);
		};
		c2.accept(5);
	}

}
