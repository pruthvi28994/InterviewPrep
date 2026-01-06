package com.customImplementation;

import com.customDataStructure.DoubleLinkedList;

public class DoubleLinkedListImpl {

	public static void main(String[] args) {
		DoubleLinkedList list = new DoubleLinkedList();
		
		list.insertFront(10);
		list.insertFront(0);
		list.insertFront(-10);
		list.insertFront(-20);
		
		list.insertRear(20);
		list.insertRear(30);
		
		list.display();
		
		list.reverseList();
		list.display();
		
		list.deleteAtLoc(4);
		list.display();
		
		list.insertAtLoc(1, 5);
		list.display();
		System.gc();
	}

}
