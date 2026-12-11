package com.oops.abstraction;

public abstract class Vehicle implements Gps {

	@Override
	public void navigate(String location) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void getCurrentLocation() {
		// TODO Auto-generated method stub
		
	}
	
	Vehicle(){
		System.out.println("No arg constructor called from vehicle");
	}

	public Vehicle(String brand) {
	System.out.println("1 arg constructor called");
	}
	
	void move() {
		System.out.println("Move Method Called");
	}

	static void welcome() {
		System.out.println("Welcome Method Called");
	}
	@Override
	public void calculateDistance(String source, String destination) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void findNearbyPlaces(String location) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void estimateArrivalTime(int distance) {
		// TODO Auto-generated method stub
		
	}

}
