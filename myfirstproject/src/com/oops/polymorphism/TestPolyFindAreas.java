package com.oops.polymorphism;

public class TestPolyFindAreas {
	
double findArea(double base,double height) {
	return 0.5*base*height;
}
double findArea(double side) {
	return side*side;
}
double findArea(double l,float b) {
	return l*b;
}
double findArea(float r) {
	return Math.PI*r*r;
}
 void main(String[] args) {
		System.out.println("Area of triangle:"+findArea(10.5,6.9));
		System.out.println("Area of square:"+findArea(10.0));
		System.out.println("Area of rectangle:"+findArea(10.5,2.5f ));
		System.out.println("Area of circle:"+findArea(5.0f));
	}

}
