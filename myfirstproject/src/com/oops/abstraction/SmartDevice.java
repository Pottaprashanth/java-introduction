package com.oops.abstraction;

// By default interfaces is abstract whether we give or not
//interface tells what to do but not how to do.
//Interfaces cannot have constructors
//SmartDevice(){
//	
//}
//we cant create obj of interface .Cannot instantiate the type SmartDevice
//interface can have static and default methods
//public static void main(String[] args) {
//	SmartDevice sd=new SmartDevice();
//}
// by default interface methods are public & abstract
//Abstract methods do not specify a body
//void fan() {
//	
//}
public abstract interface SmartDevice {

	public abstract void turnOn();

	public abstract void turnOff();


}
