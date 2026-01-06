package com.java8;

import java.util.Arrays;
import java.util.Comparator;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class InterviewQuestion2 {

	public static void main(String[] args) {
		int[] numbers = {5,2,8,3,1,1};
		//find Second largest element in array
		
		System.out.println(Arrays.stream(numbers).distinct().sorted().skip(1).findFirst().getAsInt());

		var arr = Arrays.asList(5,2,8,3,1,1);
		System.out.println(arr.stream().sorted((s1,s2)-> s2.compareTo(s1)).skip(1).limit(1).findFirst().get());
	}

}
