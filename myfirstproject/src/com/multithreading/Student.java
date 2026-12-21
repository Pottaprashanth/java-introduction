package com.multithreading;

public class Student extends Thread{
	String name;
	Double attendance;
	public Student(String name, Double attendance) {
		super();
		this.name = name;
		this.attendance = attendance;
	}
	@Override
	public void run() {
		System.out.println("Student Info");
		System.out.println("Name:"+name);
		System.out.println("Attendance:"+attendance);
	}
	
	
public static void main(String[] args) {
	Student s1=new Student("Prashanth", 100.0);
	Student s2=new Student("Dinesh", 90.0);
	Student s3=new Student("Tharun", 80.0);
	s1.start();
	s2.start();
	s3.start();
}
}

