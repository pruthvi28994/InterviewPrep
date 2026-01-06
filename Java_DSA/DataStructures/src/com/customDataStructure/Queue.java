package com.customDataStructure;

public class Queue {

	private static int rear,front,capacity;
	
	private int queue[];
	
	public Queue(int size) {
		front = rear = 0;
		capacity = size;
		queue = new int[capacity];
	}

	public Boolean Enqueue(Integer ele) throws Exception {
		if(rear == capacity) {
			throw new Exception("Queue is full");
		}
		System.out.println(rear);
		queue[rear++]=ele;
		return true;
	}
	
	public Boolean Dequeue() throws Exception {
		if(front==rear) {
			throw new Exception("Queue is empty");
		}
		for(var i = 1;i<capacity;i++) {
			queue[i-1]=queue[i];
		}
		rear--;
		return true;
	}
	
	public Integer peek() {
		return queue[rear-1];
	}
	
	public Boolean isFull() {
		return rear==capacity;
	}
	
	public void display() {
		for(var i=0;i<rear;i++) {
			System.out.println(queue[i]);
		}
	}
}
