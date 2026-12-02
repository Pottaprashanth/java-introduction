package com.exceptionhandling;

public class VoterRegistration {
	int VoterId;
	String VoterName;
	int Age;
	public VoterRegistration(int voterId, String voterName, int age) {
		super();
		VoterId = voterId;
		VoterName = voterName;
		Age = age;
	}
	
	void register() throws InvalidVoterIdException, MinimumAgeException {
		if (VoterName==null) {
			throw new NullPointerException("Name cannot be Null");
			
		}
		if(String.valueOf(VoterId).length()!=6) {
			throw new InvalidVoterIdException("Voter ID must contain 6 digits");
		}
		if(Age<18) {
			throw new MinimumAgeException("Age must be 18 or above");
		}
		System.out.println("Vote Registration Successful");
		System.out.println("Voter Id:"+VoterId);
		System.out.println("VoterName:"+VoterName);
		System.out.println("Age:"+Age);
	}

}
