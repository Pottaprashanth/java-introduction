package com.oops.abstraction;

public interface Gps {

	void navigate(String location);
	
	void getCurrentLocation();

	void calculateDistance(String source, String destination);

	void findNearbyPlaces(String location);

	void estimateArrivalTime(int distance);
}
