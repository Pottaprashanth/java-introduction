package com.multithreading;

class Resource {
	int i = 0;
	boolean status = false;

	public synchronized void put(int i) throws InterruptedException {

		while (status) {
			wait();
		}
		System.out.println("PUT :" + i);
		this.i = i;

		status = true;
		notify();
	}

	public synchronized void get() throws InterruptedException {

		while (!status) {
			wait();
		}
		System.out.println("GET :" + i);
		status = false;
		notify();
	}

}

class Procedure implements Runnable {
	Resource r;

	public Procedure(Resource r) {
		this.r = r;
		Thread t = new Thread(this, "Produre");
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

				e.printStackTrace();
			}
		}
	}

}

class Consumer implements Runnable {
	Resource r;

	public Consumer(Resource r) {
		this.r = r;
		Thread t = new Thread(this, "Consumer");
		t.start();
	}

	@Override
	public void run() {
		for (int i = 0; i < 10; i++) {
			while (true) {
				try {
					r.get();
					Thread.sleep(1000);
				} catch (InterruptedException e) {

					e.printStackTrace();
				}

			}

		}
	}
}

public class Proscons {

	public static void main(String[] args) {
		Resource r = new Resource();
		Procedure p = new Procedure(r);
		Consumer c = new Consumer(r);

	}

}
