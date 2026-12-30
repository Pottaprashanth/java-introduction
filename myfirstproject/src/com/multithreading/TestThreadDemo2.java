package com.multithreading;

public class TestThreadDemo2 implements Runnable {

	public static void main(String[] args) {
		
		TestThreadDemo2 m=new TestThreadDemo2()	;
		Thread t=new Thread(m);
		t.start();
		for(int i=0;i<=10;i++) {
			System.out.println("Main :"+i);
		}
	}
	
		@Override
	public void run() {
	
		for(int i=0;i<=10;i++) {
			System.out.println("run :"+i);
		}
	}

}
