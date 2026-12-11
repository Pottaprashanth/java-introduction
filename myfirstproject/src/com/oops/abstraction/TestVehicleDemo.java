package com.oops.abstraction;

public class TestVehicleDemo {

	public static void main(String[] args) {
//		Cannot instantiate the type Vehicle
//		Vehicle v1=new Vehicle();
//    child obj child ref we can execute both parent and child
		Vehicle c = new Car();
		c.calculateDistance("Hyd", "VJD");
		c.move();
		c.findNearbyPlaces(null);
		Vehicle b = new Bike();
		b.calculateDistance("kphp", "hi-tect city");

	}

}
