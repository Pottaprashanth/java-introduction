package com.oops.abstraction;

public class Fan implements SmartDevice{

	@Override
	public void turnOn() {
		System.out.println("Fan Turn On");
		
	}

	@Override
	public void turnOff() {
		
		System.out.println("Fan Turn Off");
	}

}
