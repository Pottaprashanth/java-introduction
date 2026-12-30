package com.java8features;

interface In5{
	void show();
//	void display();
}
public class TestJ8Demo05 {
//The target type of this expression must be a functional interface
	public static void main(String[] args) {
		In5 i=()-> System.out.println("Hello");
	}

}
