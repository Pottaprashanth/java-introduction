package com.oops.inheritance;

public class TestStudent {

	public static void main(String[] args) throws CloneNotSupportedException {
		Address add=new Address("Hyderabad");
		StudentShallowCopy s1=new StudentShallowCopy(101, "Prashanth", add);
		System.out.println(s1.sid);
		System.out.println(s1.sname);
		System.out.println(s1.address.city);
		System.out.println("----------------------------");
		StudentShallowCopy s2=(StudentShallowCopy) s1.clone();
		System.out.println(s2.sid);
		System.out.println(s2.sname);
		System.out.println(s2.address.city);
		System.out.println("----------------------------");
		s2.sid=102;
		s2.sname="chanti";
		s2.address.city="pune";
		System.out.println(s2.sid);
		System.out.println(s2.sname);
		System.out.println(s2.address.city);
		System.out.println("----------------------------");
		System.out.println(s1.sid);
		System.out.println(s1.sname);
		System.out.println(s1.address.city);
		System.out.println("----------------------------");
	}

}
