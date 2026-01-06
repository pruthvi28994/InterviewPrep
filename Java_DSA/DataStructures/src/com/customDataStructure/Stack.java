package com.customDataStructure;

public class Stack {
	private static int top,capacity;
	
	private static int stack[];
	
	public Stack(int size){
		top=-1;
		capacity = size;
		stack = new int[size];
	}
	
	public Boolean push(int ele) {
		if(top == capacity) {
			return false;
		}
		stack[++top]=ele;
		return true;
	}
	
	
	public Boolean pop() {
		if(top == -1) {
			return false;
		}
		--top;
		return true;
	}
	
	public void display() {
		if(top == -1) {
			System.out.println("Stack is empty");
		}
		for(var i=0;i<=top;i++) {
			System.out.println(stack[i]);
		}
	}
	
}
