package com.oops.polymorphism;

public class TestMethodoverloading {

	 void main(String[] args) {
		 hello("java");
		// The method hello(Object) is ambiguous for the type TestMethodoverloading
		// hello(null);
		

	}
void hello(Object o) {
	System.out.println("Hello method with object");
}

void hello(Integer s) {
	System.out.println("Hello method with Interger");
}
void hello(String s) {
	System.out.println("Hello method with String");
}
}
