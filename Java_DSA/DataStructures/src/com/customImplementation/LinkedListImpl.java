package com.customImplementation;

import com.customDataStructure.LinkedList;

public class LinkedListImpl {

	public static void main(String[] args) {
		LinkedList list = new LinkedList();
		
		list.insertRear(10);
		list.insertRear(20);
		list.insertFront(5);
		
		list.display();
		
		list.reverseList();
		list.display();
		
		list.insertAtloc(2, 15);
		list.display();
		
		
		list.deleteEle(15);
		list.display();
		
		System.gc();
	}
}
