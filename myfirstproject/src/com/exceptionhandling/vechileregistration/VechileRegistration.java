package com.exceptionhandling.vechileregistration;

public class VechileRegistration {
	int customerAge;
	String licenseNumber;
	boolean isDriveTestQualified ;
	double amount;
	public VechileRegistration(int customerAge, String licenseNumber, boolean isDriveTestQualified, double amount) {
		super();
		this.customerAge = customerAge;
		this.licenseNumber = licenseNumber;
		this.isDriveTestQualified = isDriveTestQualified;
		this.amount = amount;
	}
	
	void register()  {
		
		System.out.println("Vechile Registration Successful");
		System.out.println("licenseNumber:"+licenseNumber);
		System.out.println("Age:"+customerAge);
		System.out.println("Drive Test Qualified:"+isDriveTestQualified);
		System.out.println("Amount:"+amount);
	}

}
