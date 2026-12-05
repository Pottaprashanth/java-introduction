package com.oops.inheritance;

class Address1 {
	String city;

	public Address1(String city) {
		super();
		this.city = city;
	}

	public Address1(Address1 address) {
		this.city=address.city;
	}

}

class Customer {
	int eid;
	String ename;
	Address1 address;

	public Customer(int eid, String ename, Address1 address) {
		super();
		this.eid = eid;
		this.ename = ename;
		this.address = address;
	}

	public Customer(Customer c) {
		this.eid = c.eid;
		this.ename = c.ename;
		this.address = new Address1(c.address);
	}

}

public class TestDeepcopy {
	public static void main(String[] args) {
		Address1 add = new Address1("hyderabad");
		Customer c = new Customer(1, "prashnath", add);
		Customer c1 = new Customer(c);
		System.out.println(c.address.city);
		System.out.println(c1.address.city);
		System.out.println("--------------------------");
		c1.address.city = "pune";
		System.out.println(c.address.city);
		System.out.println(c1.address.city);

	}

}
