package com.DSInterviewQuestions;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class UnionOf2Array {
	/**
	 * Union Of 2 Arrays arr1 = {7,3,9} arr2 = {6,3,9,2,9,4}
	 * output = {7,3,9,6,2,4}
	 */
	public static void main(String[] args) {
		var array1 = new ArrayList<Integer>(List.of(7,3,9));
		var array2 = new ArrayList<Integer>(List.of(6,3,9,2,9,4));
		
		
		array1.addAll(array2);
		var uniqueSet = new HashSet<Integer>(array1);
		System.out.println(uniqueSet);
	}

}
