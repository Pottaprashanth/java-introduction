package com.java8features;

public class NamePrint {
@FunctionalInterface
interface Name{
	void namePrint();
}
	public static void main(String[] args) {
		
		Name n=()->System.out.println("prashanth");
		
		n.namePrint();
	}

}
