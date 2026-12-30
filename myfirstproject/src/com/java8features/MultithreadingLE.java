package com.java8features;

public class MultithreadingLE {

	public static void main(String[] args) {
		Runnable r = () -> {
			for (int i = 2; i <= 10; i += 2) {
				System.out.println(Thread.currentThread().getName() + " : " + i);
			}
		};
		Runnable r1 = () -> {
			for (int i = 1; i <= 10; i += 2) {
				System.out.println(Thread.currentThread().getName() + " : " + i);
			}
		};

		Thread EvenThread = new Thread(r, "EvenThread");
		EvenThread.start();
		Thread oddThread = new Thread(r1, "oddThread");

		oddThread.start();

	}

}
