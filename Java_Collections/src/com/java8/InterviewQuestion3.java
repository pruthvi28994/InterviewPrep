package com.java8;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Set;
import java.util.TreeMap;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class InterviewQuestion3 {

	public static void main(String[] args) {
		// two arrays print common elements between them
		int[] arr1 = { 1, 2, 3, 4, 5 };
		int[] arr2 = { 4, 5, 6, 7, 8 };

		reverseArrayInPlace(arr1);

		Arrays.stream(arr1).filter(iF -> Arrays.stream(arr2).anyMatch(num2 -> num2 == iF)).boxed()
				.forEach(System.out::println);

		// find the length of longest string
		String[] strArr = { "Apple", "Banana", "Avocado", "Apricot", "Grapes" };
		findLengthOfLongString(strArr);
	}

	private static void findLengthOfLongString(String[] strArr) {
		var lengthStr = Arrays.stream(strArr).mapToInt(String::length).max();
		System.out.println("Length of Longest Str ::" + lengthStr);

		System.out.println(Arrays.stream(strArr).reduce((a,b)-> a.length() > b.length() ?  a +" - " + a.length() : b
		).get());
		
		System.out.println(Arrays.stream(strArr)
				.collect(Collectors.groupingBy(t -> t.length())));
	}

	private static void reverseArrayInPlace(int[] arr1) {
		IntStream.range(0, arr1.length / 2).forEach(i -> {
			int temp = arr1[i];
			arr1[i] = arr1[arr1.length - i - 1];
			arr1[arr1.length - i - 1] = temp;
		});

		System.out.println(Arrays.toString(arr1));
	}

}
