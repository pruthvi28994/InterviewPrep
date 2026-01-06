package com.java8;

import java.util.Iterator;

public class ThreadDemo {

	public static void main(String[] args) throws InterruptedException {
		var t1 = new Thread(new SampleRunnable());
		var t2 = new Thread(new SampleRunnable());
		var t3 = new Thread(new SampleRunnable());
		
		t1.setName("Pruthvi S");
		synchronized (t1) {
			t1.wait();
			System.out.println(t1.getName()+"=>"+t1.getState());
		}
		
		System.out.println(t1.getName()+"=>"+t1.getState());
		t2.start();
		t2.setName("Praveen ");
		System.out.println(t2.getName()+"=>"+t2.getState());
		System.out.println(t1.getName()+"=>"+t1.getState());
		t3.setName("Jayanth");
		System.out.println(t3.getName()+"=>"+t3.getState());
		
		
		
	}

}

class SampleRunnable implements Runnable {

	@Override
	public void run() {
		for(int i=0;i<2;i++) {
			System.out.println(" Calling Runnable Thread :"+Thread.currentThread());
		}
	}
	
}

class SampleThread extends Thread {
	
	public void run() {
		for(int i=0;i<5;i++) {
			System.out.println("Calling Thread Extended Class :"+Thread.currentThread());
		}
		
	}
}