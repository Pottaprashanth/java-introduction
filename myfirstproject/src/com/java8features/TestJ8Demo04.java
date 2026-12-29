package com.java8features;

interface In4{
	int sqrt(int i);
}
public class TestJ8Demo04 {

	public static void main(String[] args) {
		In4 i=(a)->a*a;
		System.out.println(i.sqrt(10));
	}

}
