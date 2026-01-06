package com.customImplementation;

import com.customDataStructure.Queue;

public class QueueImpl {

	public static void main(String[] args) {
		Queue queue = new Queue(4);
		
		for(var i=0;i<=5;i++) {
			try {
				queue.Enqueue(i);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		
		queue.display();
		
		System.out.println("Peek Element is "+queue.peek());
		
		System.out.println("Is stack full :"+queue.isFull());
		
		for(var i=0;i<=5;i++) {
			try {
				queue.Dequeue();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}

}
