package com.java8features;
@FunctionalInterface
interface In6 {
	void welcome();
}
@FunctionalInterface
interface In7 extends In6 {

}

public class TestJ8Demo06 {

	public static void main(String[] args) {
		In7 i=()-> System.out.println("welcome");
		
		i.welcome();
	}

}
