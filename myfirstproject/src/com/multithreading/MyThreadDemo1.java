package com.multithreading;

public class MyThreadDemo1 extends Thread {

	public static void main(String[] args) {
	System.out.println("Main Method Started");
	MyThreadDemo1 t=new MyThreadDemo1();
	t.start();
	
	for(int i=0;i<=10;i++) {
		System.out.println("Main :"+i);
	}

	}
	public void run() {
		for(int i=0;i<=10;i++) {
			System.out.println("run :"+i);
		}
	}

}
