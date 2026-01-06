package com.java8;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class PrintDuplicate {

	public static void main(String[] args) {
		var tempArr = Arrays.asList(12,11,10,11,12,13,16,15);
		// Print Duplicate Element in List
		Set<Integer> uniqueEle = new HashSet<>();
		tempArr.stream().filter(ele -> !uniqueEle.add(ele)).collect(Collectors.toSet()).forEach(System.out::println);
		
	}

}
