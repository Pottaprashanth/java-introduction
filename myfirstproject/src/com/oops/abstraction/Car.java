package com.oops.abstraction;

public class Car extends Vehicle {



	

	Car(){
		System.out.println("No arg constructor called from car");
	}


	@Override
	public void navigate(String location) {
		System.out.println("Navigating to:"+location);
		
	}

	
	@Override
	public void calculateDistance(String source, String destination) {
		System.out.println("Calculating distance from"+source+" to " + destination);
		
	}

	@Override
	public void findNearbyPlaces(String location) {
		System.out.println("Finding nearby places around:"+location);
		
	}

	@Override
	public void estimateArrivalTime(int distance) {
		
		System.out.println("Estimated arrival time:"+(distance/60.0)+"hours");
	}


}
