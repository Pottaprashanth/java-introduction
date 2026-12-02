package com.exceptionhandling.vechileregistration;

import java.util.Scanner;

public class TestVechileRegistration {
	public static void main(String[] args) throws invalidLicenseNumberException, InvalidAgeForRegistrationException,
			DrivingTestNotQualifiedException, InsufficentAmountException {
		Scanner sc = new Scanner(System.in);
		try {
			System.out.println("Enter Age:");
			int a = sc.nextInt();
			if (a < 18) {
				throw new InvalidAgeForRegistrationException("Age must be 18 or Greater than 18");
			}
			System.out.println("Enter License Number:");
			String ln = sc.next();
			if (String.valueOf(ln).length() != 8) {
				throw new invalidLicenseNumberException("licenseNumber must 8 digits");
			}

			System.out.println("Enter Driving test is qulified or not:");
			boolean q = sc.nextBoolean();
			if (!q) {
				throw new DrivingTestNotQualifiedException("Driving test Must Qualify to register");

			}
			System.out.println("Enter Amount:");
			double am = sc.nextDouble();

			if (am < 1500) {
				throw new InsufficentAmountException("Amount must be 1500");
			}

			VechileRegistration v = new VechileRegistration(a, ln, q, am);

			v.register();
		} catch (InvalidAgeForRegistrationException | invalidLicenseNumberException | DrivingTestNotQualifiedException
				| InsufficentAmountException e) {
			e.printStackTrace();
		}

	}

}
