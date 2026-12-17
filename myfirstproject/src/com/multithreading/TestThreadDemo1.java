package com.multithreading;



public class TestThreadDemo1 extends Thread{

	void main(String[] args) {
		System.out.println(Thread.currentThread().getName());  //main
		System.out.println(Thread.currentThread());  //Thread[#3,main,5,main]
		TestThreadDemo1 t=new TestThreadDemo1();
		t.start();
		for (int i =1; i<=10;i++) {
			System.out.println("Main :"+i);
				
			}

	}
	
	@Override
	public void run() {
		System.out.println(Thread.currentThread());
		System.out.println("Hello ");
		for (int i =1; i<=10;i++) {
		System.out.println("Run :"+i);
			
		}
	}

}
