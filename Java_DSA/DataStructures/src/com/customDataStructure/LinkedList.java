package com.customDataStructure;

public class LinkedList {

	Node head;

	static class Node {
		int ele;
		Node next = null;

		public Node(int ele) {
			this.ele = ele;
		}
	}

	private Node createNewNode(int ele) {
		return new Node(ele);
	}

	/**
	 * Insert at rear position
	 * @param ele
	 */
	public void insertRear(int ele) {
		if (head == null) {
			head = createNewNode(ele);
			return;
		}

		var cur = head;
		while (cur.next != null) {
			cur = cur.next;
		}
		cur.next = createNewNode(ele);
	}
	
	/**
	 * Insert at front Position
	 * @param ele
	 */
	public void insertFront(int ele) {
		if (head == null) {
			head = createNewNode(ele);
			return;
		}
		
		var cur = head;
		head = createNewNode(ele);
		head.next = cur;
	}

	/**
	 * List all elements in LinkedList
	 */
	public void display() {
		var cur = head;
		if (head == null) {
			System.out.println("List is empty");
		}
		while (cur != null) {
			System.out.print(cur.ele+"=>");
			cur = cur.next;
			if(cur==null) {
				System.out.print("END");
			}
		}
		System.out.println();
	}
	
	public void reverseList() {
		Node cur = head;
		Node previous = null;
		Node next = null;
		while(cur!=null) {
			next = cur.next;
			cur.next = previous;
			previous = cur;
			cur = next;
		}
		head = previous;
	}
	
	public void insertAtloc(int position,int ele) {
		Node prev = null;
		var cur = head;
		int curPos = 0;
		while(curPos+1 !=position) {
			prev = cur;
			if(cur== null) {
				System.out.println("\nEnter valid Position");
				return;
			}
			cur = cur.next;
			curPos++;
		}
		var newNode = createNewNode(ele);
		newNode.next = cur;
		prev.next = newNode;
	}
	
	public void deleteEle(int ele) {
		var cur = head;
		Node prev = null;
		while(cur.ele!=ele) {
			prev = cur;
			if(cur.next==null) {
				System.out.println("\nElement Not Found");
				return;
			}
			cur = cur.next;
		}
		
		prev.next = cur.next;
		cur = null;
	}
}
