package com.multithreading;


class Resource {
	int i = 0;
boolean status=false;
	public synchronized void put(int i) throws InterruptedException {
		while(status) {
			wait();
		}
		this.i = i;
		System.out.println("PUT :" + i);
		status =true;
		notify();
		
		
		
	}

	public synchronized void get() throws InterruptedException {
		while(!status) {
			wait();
		}
		System.out.println("GET :" + i);
		status=false;
		notify();
	}

}

class Produrce implements Runnable {
	Resource r;

	Produrce(Resource r) {
		this.r = r;
		Thread t = new Thread(this, "Produrce");
		t.start();

	}

	@Override
	public void run() {
		int i = 0;
		while (true) {
			
			try {
				r.put(i++);
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}

	}

}

class consumer implements Runnable {
Resource r;
consumer(Resource r){
	this.r=r;
	Thread t=new Thread(this,"consumer");
	t.start();
}
	@Override
	public void run() {
		while (true) {
			
			try {
				r.get();
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}

}

public class Proscons {

	public static void main(String[] args) {
Resource r=new Resource();
Produrce p=new Produrce(r);
consumer c=new consumer(r);
	}

}
