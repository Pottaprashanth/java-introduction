package com.java8features;

class Test1 {
	void method1() {
		System.out.println("Method 1 called");
	}
}

interface In9 {
	void show();

}

public class TestJ8Demo08 {

	public static void main(String[] args) {
		Test1 t1 = new Test1() {
			@Override
			void method1() {
				System.out.println("Override Method 1 called");
			}
		};
		In9 i = new In9() {
			@Override
			public void show() {
				System.out.println("Show method called");
			}
		};

		In9 i1 = () -> System.out.println("Show method called");
		i1.show();
		Test1 t = new Test1();
		t.method1();
		t1.method1();
	}

}
