package com.exceptionhandling;

public class TestVoter {

	public static void main(String[] args) {
//		Scanner sc=new Scanner(System.in);
//		System.out.println("Enter Voter ID:");
//		int vid=sc.nextInt();
//		System.out.println("Enter Voter Name:");
//		String vn=sc.next();
//		System.out.println("Enter Voter Age:");
//		int va=sc.nextInt();

		try {
			VoterRegistration v = new VoterRegistration(123456, "chanti", 11);
			v.register();
		} catch (InvalidVoterIdException e) {

			e.printStackTrace();
		} catch (MinimumAgeException e) {

			e.printStackTrace();
		} catch (NullPointerException e) {
			e.printStackTrace();
		} finally {
			System.out.println("Thank you");
		}
	}

}
