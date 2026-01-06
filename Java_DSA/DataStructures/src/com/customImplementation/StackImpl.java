package com.customImplementation;

import com.customDataStructure.Stack;

public class StackImpl {

	public static void main(String[] args) {
		Stack stack = new Stack(5);
		
		stack.push(5);
		stack.display();
		System.out.println(stack.pop());
		System.out.println(stack.pop());
	}

}
