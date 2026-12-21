package com.multithreading;

public class Demo1  implements Runnable{

	
	
	public static void main(String[] args) {
		Demo1 d=new Demo1();
		Thread t=new Thread(d);
		t.start();
		for(int i=1;i<=10;i++) {
			System.out.println("java is simple main :"+i);
			
		}
	}

	@Override
	public void run() {
		for(int i=1;i<=10;i++) {
			System.out.println("java is simple :"+i);
			
		}
		
	}

}
