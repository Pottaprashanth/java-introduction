package com.java8features;

public class BankApplication {
	@FunctionalInterface
	interface Bank{
		double CalculateIntrest(double amount);
		
		default double totalAmount(double amount) {
			double intrest =CalculateIntrest(amount);
			double total=amount+intrest;
			return total;
		}
		
		   static boolean isValidAmount(double amount) {
		       return amount>0;
		    }
		
	}

	public static void main(String[] args) {
		
		Bank sbi=(amount)->(amount*5)/100;
		
		Bank hdfc=(amount)->(amount*7)/100;
		Bank icici=(amount)->(amount*6)/100;
		double principal=10000;
		if(Bank.isValidAmount(principal)) {
			System.out.println("SBI");
            System.out.println("Interest = " + sbi.CalculateIntrest(principal));
            System.out.println("Total = " + sbi.totalAmount(principal));

            System.out.println("HDFC");
            System.out.println("Interest = " + hdfc.CalculateIntrest(principal));
            System.out.println("Total = " + hdfc.totalAmount(principal));

            System.out.println("ICICI");
            System.out.println("Interest = " + icici.CalculateIntrest(principal));
            System.out.println("Total = " + icici.totalAmount(principal));

        } else {

            System.out.println("Invalid Amount");
        }
	}

}
