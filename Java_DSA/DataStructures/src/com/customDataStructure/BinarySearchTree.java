package com.customDataStructure;

import java.util.ArrayList;
import java.util.Queue;

public class BinarySearchTree {

	Node root;

	static class Node {
		int ele;
		Node left;
		Node right;

		public Node(int ele) {
			this.ele = ele;
		}
	}

	public Node createNewNode(int ele) {
		return new Node(ele);
	}

	/**
	 * Insert element to tree
	 * @param ele
	 */
	public void insertValue(int ele) {
		root = buildTree(root, ele);
	}
	
	public Node buildTree(Node root, int ele) {
		if (root == null) {
			root = createNewNode(ele);
		} else if (ele <= root.ele) {
			root.left = buildTree(root.left, ele);
		} else {
			root.right = buildTree(root.right, ele);
		}
		return root;
	}
	
	public void deleteEle(int ele) {
		 deleteEle(root,ele);
	}

	private Node deleteEle(Node root, int ele) {
		if(root==null) {
			return null;
		}
		if(ele < root.ele) {
			root.left =  deleteEle(root.left,ele);
		} else if(ele > root.ele) {
			root.right = deleteEle(root.right, ele);
		} else {
			//case 1 : No Child
			if(root.left==null && root.right==null) {
				return null;
			}
			//case 2 : When have single Child
			if(root.left==null) {
				return root.right;
			}
			else if(root.right==null) {
				return root.left;
			}
			
//			case 3 : When have both Childs
			Node IS = inorderSuccessor(root.right);
			root.ele = IS.ele;
			//Now Delete found Successor Element
			root.right = deleteEle(root.right, IS.ele);
		}
		return root;
	}

	private Node inorderSuccessor(Node root) {
		while(root.left!=null) {
			root = root.left;
		}
		return root;
	}

	/**
	 * Traversal
	 */
	public void traversalDFS(int choice) {
		if(choice ==1) {
			preOrder(root);
			System.out.print("END\n");
		} else if(choice ==2) {
			postOrder(root);
			System.out.print("END\n");
		} else if(choice ==3) {
			inOrder(root);
			System.out.print("END\n");
		}
	}
	public void preOrder(Node root) {
		if(root==null) {
			return;
		}
		System.out.print(root.ele + "=>");
		preOrder(root.left);
		preOrder(root.right);
	}
	
	public void inOrder(Node root) {
		if(root==null) {
			return;
		}
		inOrder(root.left);
		System.out.print(root.ele + "=>");
		inOrder(root.right);
	}
	
	public void postOrder(Node root) {
		if(root==null) {
			return;
		}
		inOrder(root.left);
		inOrder(root.right);
		System.out.print(root.ele + "=>");
	}
	
	/**
	 * Search an Element 
	 */
	public Boolean searchEle(int ele) {
		return searchEle(root,ele);
	}

	private Boolean searchEle(Node root, int ele) {
		if(root == null) {
			return false;
		}
		if(ele < root.ele) {
			return searchEle(root.left,ele);
		} else if(ele > root.ele) {
		    return searchEle(root.right, ele);
		} else if(ele == root.ele) {
			return true;
		}
		return false;
	}
	
	public int findSmallestValue() {
		return findSmallestValue(root);
	}

	private int findSmallestValue(Node root2) {
		return root2.left == null ? root2.ele : findSmallestValue(root2.left);
	}
	
	
	/**
	 * Level Order Traversal
	 */
	public void levelOrderTraversal() {
		
		Queue<Node> nodes = new java.util.LinkedList<>();
		nodes.add(root);
		while(!nodes.isEmpty()) {
			var curNode = nodes.remove();
			System.out.print(curNode.ele+"=>");
			if(curNode.left!=null) {
				nodes.add(curNode.left);
			}
			if(curNode.right!=null) {
				nodes.add(curNode.right);
			}
		}
		System.out.print("END\n");
	}
	
	
	/**
	 * Count of Nodes
	 * 
	 */
	public int countOfNodes() {
		return countOfNodes(root);
	}

	private int countOfNodes(Node root) {
		if(root==null) {
			return 0;
		}
		int leftNodeCount = countOfNodes(root.left);
		int rightNodeCount = countOfNodes(root.right);
		return leftNodeCount+rightNodeCount+1;
	}
	
	
	/**
	 * Sum of all Nodes
	 */
	public int sumOfAllNodes() {
		return sumOfAllNodes(root);
	}

	private int sumOfAllNodes(Node root) {
		if(root==null) {
			return 0;
		} 
		int ele = root.ele;
		int leftNodeSum = sumOfAllNodes(root.left);
		int rightNodeSum = sumOfAllNodes(root.right);
		return leftNodeSum+rightNodeSum + ele;
	}
	
	/**
	 * Find Height of tree
	 * @return
	 */
	public int heightOfTree() {
		return heightOfTree(root);
		
	}

	private int heightOfTree(Node root2) {
		if(root2==null) {
			return 0;
		}
		return Math.max(heightOfTree(root2.left), heightOfTree(root2.right))+1;
	}
	
	/**
	 * Print in Range
	 */
	public void printInRange(int x , int y) {
		printInRange(root,x, y);
	}
	
	private void printInRange(Node root, int x, int y) {
		if(root==null) {
			return;
		}
		if(root.ele >= x && root.ele <=y) {
			printInRange(root.left,x ,y);
			System.out.print(root.ele+"=>");
			printInRange(root.right,x ,y);
		} else if(root.ele <= x) {
			printInRange(root.right,x ,y);
		} else if(root.ele >= y) {
			printInRange(root.left,x ,y);
		}
	}
	
	/**
	 * Print root to Leaf paths
	 */
	public void printRoot2Leaf() {
		printRoot2Leaf(root,new ArrayList<>());
	}

	private void printRoot2Leaf(Node root, ArrayList<Integer> arrayList) {
		if(root==null) {
			return;
		}
		arrayList.add(root.ele);
		if(root.left==null & root.right==null) {
			System.out.println(arrayList.toString());
		} else {
			printRoot2Leaf(root.left, arrayList);
			printRoot2Leaf(root.right, arrayList);
		}
		arrayList.remove(arrayList.size()-1);
	}

	/**
	 * Diameter of Tree with touching root
	 * @return
	 */
	public int diameterOfTreeWithRoot() {
		return diameterOfTreeWithRoot(root);
	}

	private int diameterOfTreeWithRoot(Node root2) {
		return 0;
	}
}
