package com.oops.abstraction;

public class TestSmartDevice {

	public static void main(String[] args) {
		Fan f = new Fan();
		f.turnOff();
		f.turnOn();
		Light l = new Light();
		l.turnOff();
		l.turnOn();
		Ac a=new Ac();
		a.turnOff();
		a.turnOn();
	}

}
