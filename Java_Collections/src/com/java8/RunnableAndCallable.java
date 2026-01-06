package com.java8;

import java.util.concurrent.Callable;
import java.util.stream.IntStream;

public class RunnableAndCallable {

	public static void main(String[] args) throws Exception {
		var runEx = new Thread(new runnableEx());
		var callEx = new CallableEx();
		runEx.start();
		runEx.run();

		System.out.println(callEx.call());
		
		var mutiThread = new MultithreadingDemo(1);
		var mutiThread2 = new MultithreadingDemo(2);
		var mutiThread3 = new MultithreadingDemo(3);
		var mutiThread4 = new MultithreadingDemo(4);
		var mutiThread5 = new MultithreadingDemo(5);
		var mutiThread6 = new MultithreadingDemo(6);
		mutiThread.start();
		mutiThread3.start();
		mutiThread6.start();
		mutiThread4.start();
		mutiThread5.start();
		mutiThread2.run();
	}

}

class runnableEx implements Runnable {

	@Override
	public void run() {
		System.out.println("Making using of Runnable " + Thread.currentThread().getId());
	}

}

class CallableEx implements Callable<Integer> {

	@Override
	public Integer call() throws Exception {
		System.out.println("Callable Example :" + Thread.currentThread().getId());
		return 2 * 2;
	}

}

//Java code for thread creation by extending
//the Thread class

class MultithreadingDemo extends Thread {
	Integer currentThread;
	
	public Integer getCurrentThread() {
		return currentThread;
	}

	public void setCurrentThread(Integer currentThread) {
		this.currentThread = currentThread;
	}

	public MultithreadingDemo(Integer currentThread) {
		super();
		this.currentThread = currentThread;
	}

	public void run() {
		try {
			// Displaying the thread that is running
			IntStream.range(0, 5).forEach(x-> {
			System.out.println("Thread "+this.currentThread +" ->" + Thread.currentThread().getId() + " is running");
			});
		} catch (Exception e) {
			// Throwing an exception
			System.out.println("Exception is caught");
		}
	}
}