package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class TestCollectionDemo2 {

	public static void main(String[] args) {
		Collection<String> boys = new ArrayList<String>();
		boys.add("Prashanth");
		boys.add("Surya");
		boys.add("Shivadeep");
		boys.add("Tanzeel");
		boys.add("Teja");
		boys.add("Teja");
		boys.add("Teja");
		boys.add("Vamshi");
		boys.add("Sai");
		boys.add(null);
		boys.add(null);
		boys.add(null);
		System.out.println(boys);

		Collection<String> sirs = new ArrayList<String>();
		sirs.add("Srikanth");
		sirs.add("vishwanath");
		sirs.add("sasi");
		sirs.add("Jeeven");
		sirs.add("Kishore");
		sirs.add("Vamshi");
		sirs.add("yashwanth");
//		sirs.add("abhi");
		System.out.println(sirs);

		Collection<String> sch = new ArrayList<String>();
		sch.addAll(boys);
		sch.addAll(sirs);
		System.out.println(sch);
		boys.clear();
		System.out.println(sch);
		System.out.println(boys);
		System.out.println(sch.contains("Prashanth"));
		System.out.println(sch.containsAll(boys));
		Collection<String> kids = new ArrayList<String>();
		kids.add("abhi");
		System.out.println(sch.containsAll(kids));

	}

}
