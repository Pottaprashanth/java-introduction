package com.java8features;

public class EmployeeSalaryIncrement {
	@FunctionalInterface
	interface SalaryIncrement {
		double calculateSalary(double salary, double percentage);
	}

	public static void main(String[] args) {
//		SalaryIncrement si=(s,p)->{
//			double inc=(s*p)/100;
//			double usal=s+inc;
//			return usal;
//		};
		double inc = 0;
		SalaryIncrement si = (s, p) -> s + (s * p) / 100;

		double res = si.calculateSalary(30000, 15);
		System.out.println(res);

	}

}
