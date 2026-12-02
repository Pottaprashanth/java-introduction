package com.exceptionhandling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class OnlineShoppingApplication {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String[] products = { "Milk", "Chips", "Bread" };
		try {
			System.out.println("Select your Product:");
			System.out.println("0.Milk");
			System.out.println("1.Chips");
			System.out.println("2.Bread");
			int p = sc.nextInt();
			String pro = products[p];

			System.out.println("Product:" + pro);

		} catch (ArrayIndexOutOfBoundsException a) {
			System.err.println("Invaild Product Index");
			return;
		} catch (InputMismatchException e) {
			System.err.println("Please enter a valid integer index");
			return;
		}

		try {
			System.out.println("Enter Quantity:");
			int q = sc.nextInt();
			if (q < 0) {
				throw new IllegalArgumentException("Quantity must Positive");
			}
			System.out.println("Quantity is:" + q);
		}

		catch (IllegalArgumentException e) {
			System.err.println("Quantity Error:" + e.getMessage());
			return;
		} catch (InputMismatchException e) {
			System.out.println("Please enter a valid quantity!");
			return;
		}

		try {
			System.out.println("Enter Product Price:");
			String Price = sc.next();
			double pri = Double.parseDouble(Price);
			System.out.println("Price:" + pri);

		} catch (NumberFormatException i) {
			System.err.println("Invalid product price format!");
			return;
		} finally {
			sc.close();
		}

	}
}
