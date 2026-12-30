package com.java8features;

public class FactorialofaNumber {
@FunctionalInterface
	interface Factorial{
	long findFactorial(int n);
	
}
	public static void main(String[] args) {
		Factorial f=(n)->{
			long fact=1;
			for(int i=1;i<=n;i++) {
				fact=fact*i;
			}
		   return fact;
		};
		long  res=f.findFactorial(5);
		System.out.println(res);

	}

}
