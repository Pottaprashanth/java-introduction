package com.oops.abstraction;

interface In1 {
void method1();
void method2();
default void method4() {
	System.out.println("default method called interface 1");
}
}

interface In2 {

void method2();
void method3();
default void method4() {
	System.out.println("default method called interface 2");
}
}

interface In3 extends In1,In2 {

	@Override
	default void method4() {
		// TODO Auto-generated method stub
		In1.super.method4();
	}

}
class TestIn3Impl implements In3{

	@Override
	public void method1() {
		System.out.println("Method 1 called");
		
	}

	@Override
	public void method2() {
		System.out.println("Method 2 called");
		
	}

	@Override
	public void method3() {
		System.out.println("Method 3 called");
		
	}
	
}

public class TestDemoInterface {

	public static void main(String[] args) {
		TestIn3Impl tl=new TestIn3Impl();
		tl.method1();
		tl.method2();
		tl.method3();
		tl.method4();
	}

}
