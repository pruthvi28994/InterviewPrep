package com.customDataStructure;

import java.util.List;

/**
 * @author pruthvi
 */
public class Heap {

	public static List<Integer> BuildMaxHeap(List<Integer> arr) {
		Integer nonLeafStart = getFirstNonLeafNode(arr.size());
		for (var currentNode = nonLeafStart; currentNode >= 0; currentNode--) {
			MAX_HEAPIFY(arr, arr.size(), currentNode);
		}
		return arr;
	}

	public static List<Integer> BuildMinHeap(List<Integer> arr) {
		Integer nonLeafStart = getFirstNonLeafNode(arr.size());
		for (var currentNode = nonLeafStart; currentNode >= 0; currentNode--) {
			Min_HEAPIFY(arr, arr.size(), currentNode);
		}
		return arr;
	}

	private static List<Integer> MAX_HEAPIFY(List<Integer> arr, Integer size, Integer currentNode) {
		var leftChildIndex = getLeftNodeIndex(currentNode);
		var rightChildIndex = getRightNodeIndex(currentNode);
		Integer largest = currentNode;
		if (leftChildIndex < size && arr.get(leftChildIndex) > arr.get(largest)) {
			largest = leftChildIndex;
		}
		if (rightChildIndex < size && arr.get(rightChildIndex) > arr.get(largest)) {
			largest = rightChildIndex;
		}
		if (largest != currentNode) {
			swapValue(arr, currentNode, largest);
			MAX_HEAPIFY(arr, size, largest);
		}
		return arr;
	}

	private static List<Integer> Min_HEAPIFY(List<Integer> arr, Integer size, Integer currentNode) {
		var leftChildIndex = getLeftNodeIndex(currentNode);
		var rightChildIndex = getRightNodeIndex(currentNode);
		Integer smallest = currentNode;
		if (leftChildIndex < size && arr.get(leftChildIndex) < arr.get(smallest)) {
			smallest = leftChildIndex;
		}
		if (rightChildIndex < size && arr.get(rightChildIndex) < arr.get(smallest)) {
			smallest = rightChildIndex;
		}
		if (smallest != currentNode) {
			swapValue(arr, currentNode, smallest);
			Min_HEAPIFY(arr, size, smallest);
		}
		return arr;
	}

	public static List<Integer> HeapSort(List<Integer> arr) {
		for (var i = arr.size() - 1; i >= 0; i--) {
			swapValue(arr, 0, i);
			MAX_HEAPIFY(arr, i,0);
		}
		return arr;
	}

	private static List<Integer> swapValue(List<Integer> arr, Integer currentIndex, Integer swapIndex) {
		var temp = arr.get(currentIndex);
		arr.set(currentIndex, arr.get(swapIndex));
		arr.set(swapIndex, temp);
		return arr;
	}

	private static Integer getRightNodeIndex(Integer currentNode) {
		return 2 * currentNode + 2;
	}

	private static Integer getLeftNodeIndex(Integer currentNode) {
		return 2 * currentNode + 1;
	}

	private static Integer getFirstNonLeafNode(Integer size) {
		return Math.floorDiv(size, 2) - 1;
	}
}
