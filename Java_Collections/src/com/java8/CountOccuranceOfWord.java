package com.java8;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class CountOccuranceOfWord {

	public static void main(String[] args) {
		String str = "welcome to program welcome to program you";
	
		List<String> strArr = Arrays.asList(str.split(" "));
		
		Map<String,Long> uniqueEle = new HashMap<String,Long>();
		
		uniqueEle = strArr.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
	
		System.out.println("Return Values :::"+uniqueEle);
		
		
		String wrd = "apple";
		
		strArr = Arrays.asList(wrd.split(""));
		uniqueEle = strArr.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		
		System.out.println("Return Values :::"+uniqueEle);
		
	}

}
