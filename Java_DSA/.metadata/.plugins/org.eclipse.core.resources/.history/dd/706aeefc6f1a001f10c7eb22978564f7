package com.DSInterviewQuestions;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

public class IntersectionOf2Array {
	/**
	 * Intersection Of 2 Arrays arr1 = {7,3,9} arr2 = {6,3,9,2,9,4}
	 * output = 2{3,9}
	 */
	public static void main(String[] args) {
		
		usingCollection(new ArrayList<Integer>(List.of(7,3,9)), new ArrayList<Integer>(List.of(6,3,9,2,9,4)));
		usingHashSet(new ArrayList<Integer>(List.of(7,3,9)), new ArrayList<Integer>(List.of(6,3,9,2,9,4)));
	}
	
	public static void usingCollection(ArrayList<Integer> array1,ArrayList<Integer> array2) {
		
		var setValues = new HashSet<>(array1);
		array2.stream().filter(ele->!setValues.add(ele)).collect(Collectors.toSet()).forEach(x->System.out.println(x));
	}
	
	public static void usingHashSet(ArrayList<Integer> array1,ArrayList<Integer> array2) {
		var setValue = new HashSet<>(array1);
		var count = 0;
		for(var value : array2) {
			if(setValue.contains(value)) {
				count++;
				setValue.remove(value);
				System.out.print(value+" ");
			}
		}
		System.out.println("Total Count of Values ::"+count);
	}

}
