package com.collections;

import java.util.ArrayList;
import java.util.List;

public class TestListDemo1 {

	public static void main(String[] args) {
		List<Integer> n = new ArrayList<Integer>();
		n.add(1);// 0
		n.add(3);// 2
		n.add(4);
		n.add(5);// 4
		n.add(6);// 5
		n.add(7);// 6
		n.add(1, 20); // 1
		n.set(3, 30);// 3
		n.remove(n.indexOf(6));
		System.out.println(n.remove(1));

//		[1, 20, 3, 4, 5, 6, 7]
//		 0   1  2  3  4  5  6
//		[1, 20, 3, 30, 5, 6, 7]

		System.out.println(n);
	}

}
