package com.multithreading;

public class MyThreadDemo1 extends Thread {

	public static void main(String[] args) {
	System.out.println("Main Method Started");
	System.out.println(Thread.currentThread());

	MyThreadDemo1 t=new MyThreadDemo1();
	t.setDaemon(true);
	t.start();
	
//	t.start();
	for(int i=0;i<=100;i++) {
		System.out.println("Main :"+i);
	}

	}
//	@Override
//	public void start() {
//		System.out.println("start method called");
//	}
	public void run() {
//		Thread.currentThread().setPriority();
		Thread.currentThread().setName("Thread-11");
		System.out.println(Thread.currentThread());
		for(int i=0;i<=100;i++) {
			System.out.println("run :"+i);
		}
	}

}
