package com.oops.inheritance;
class Address{
	String city;

	public Address(String city) {
		super();
		this.city = city;
	}
	
}
public class StudentShallowCopy implements Cloneable {
	int sid;
	String sname;
	Address address;
	
 public StudentShallowCopy(int sid, String sname, Address address) {
		super();
		this.sid = sid;
		this.sname = sname;
		this.address = address;
	}

 @Override
	protected Object clone() throws CloneNotSupportedException{
	 return super.clone();
 }
}
