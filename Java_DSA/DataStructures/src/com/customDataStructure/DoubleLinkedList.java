package com.customDataStructure;

public class DoubleLinkedList {

	Node head;
	static class Node {
		int ele;
		Node prev;
		Node next;
		
		public Node(int ele) {
			this.ele = ele;
		}
	}
	
	private Node createNewNode(int ele) {
		return new Node(ele);
	}
	
	public void display() {
		if(head==null) {
			System.out.println("List is empty");
			return;
		}
		var cur = head;
		System.out.print("HEAD=>");
		while(cur!=null) {
			System.out.print(cur.ele+"<=>");
			cur = cur.next;
			if(cur==null) {
				System.out.print("END");
			}
		}
		System.out.println();
	}
	
	public void insertRear(int ele) {
		if(head==null) {
			head = createNewNode(ele);
			return;
		}
		
		var newNode = createNewNode(ele);
		var cur = head;
		while(cur.next!=null) {
			cur = cur.next;
		}
		cur.next = newNode;
		newNode.prev = cur;
	}
	
	public void insertFront(int ele) {
		if(head==null) {
			head = createNewNode(ele);
			return;
		}
		
		var newNode = createNewNode(ele);
		head.prev = newNode;
		newNode.next = head;
		head = newNode;
	}
	
	public void reverseList() {
		var cur = head;
		Node nextNode= null;
		Node prevNode= null;
		while(cur!=null) {
			nextNode = cur.next;
			cur.next = prevNode;
			prevNode = cur;
			cur = nextNode;
		}
		head = prevNode;
	}
	
	public void insertAtLoc(int pos,int ele) {
		var cur = head;
		var curPosition = 0;
		Node previousNode = null;
		if(pos==1) {
			var newNode = createNewNode(ele);
			newNode.next = head;
			head = newNode;
			return;
		}
		
		while(curPosition+1 != pos) {
			previousNode = cur;
			if(cur==null) {
				System.out.println("Enter valid Position....");
				return;
			}
			cur = cur.next;
			curPosition++;
		}
		var newNode = createNewNode(ele);
		previousNode.next = newNode;
		newNode.prev = previousNode;
		newNode.next = cur;
		
	}
	
	public void deleteAtLoc(int pos) {
		var cur = head;
		var curPosition = 0;
		Node previousNode = null;
		while(curPosition+1 !=pos) { 
			previousNode = cur;
			if(cur==null) {
				System.out.println("Element not found..");
				return;
			}
			cur = cur.next;
			curPosition++;
		}
		previousNode.next = cur.next;
		cur = null;
	}
}
