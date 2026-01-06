package com.customImplementation;

import java.util.Arrays;

import com.customDataStructure.Heap;

public class HeapImpl {

	public static void main(String[] args) {
		var inputArr = Arrays.asList(12, 13, 2, 20, 5, 6, 10);
		System.out.println("Array before Heapify ::"+inputArr.toString());
		Heap.BuildMaxHeap(inputArr);
		System.out.println("Array After Heapify  ::"+inputArr.toString());
		
		Heap.HeapSort(inputArr);
		System.out.println("Array After Heap Sort ::"+inputArr.toString());
		
	}

}
