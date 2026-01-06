package com.customImplementation;

import com.customDataStructure.BinarySearchTree;

public class BSTImpl {

	public static void main(String[] args) {
		BinarySearchTree tree = new BinarySearchTree();
		tree.insertValue(13);
		tree.insertValue(7);
		tree.insertValue(6);
		tree.insertValue(11);
		tree.insertValue(9);
		tree.insertValue(10);
		tree.insertValue(12);
		tree.insertValue(15);
		tree.insertValue(14);
		tree.insertValue(16);
		
		
		System.out.println("preOrder :");tree.traversalDFS(1);
		System.out.println("postOrder :");tree.traversalDFS(2);
		System.out.println("InOrder :");tree.traversalDFS(3);
		
		System.out.println("Search an Ele 8=>"+tree.searchEle(8));
		System.out.println("Search an Ele 20=>"+tree.searchEle(20));
		
		
		System.out.println("Smallest value in a tree :: "+tree.findSmallestValue());
		
		System.out.println("Level order Traversal ::");tree.levelOrderTraversal();
		
		System.out.println("Count of Nodes ::"+tree.countOfNodes());
		
		System.out.println("Sum of All Nodes ::"+tree.sumOfAllNodes());
		
		System.out.println("Find Height of Tree ::"+tree.heightOfTree());
		
		System.out.println("Delete 9 from Tree::");tree.deleteEle(7);
		tree.traversalDFS(3);
		
		
		System.out.println("Print in range 9 , 15 ::" );tree.printInRange(9, 15);
		
		
		System.out.println("\nPrint root to leaf all paths");tree.printRoot2Leaf();
		
	}
	

}
