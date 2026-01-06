package com.java8;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class SteamCustom {

	public static void main(String[] args) {
		Stream.iterate(1, i -> i * 2).limit(10).forEach(System.out::println);

		// Group By
		List<Integer> arrList =new ArrayList<Integer>(List.of(11, 11, 10, 10, 12, 14, 13, 10));

		System.out.println("Group By Example :::"
				+ arrList.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting())));
		
		//Sets
		arrList.stream().collect(Collectors.toSet()).forEach(System.out::println);
		
		
		
		System.out.println("Countting ::"+arrList.stream().collect(Collectors.counting()));
		
		System.out.println("Average :: "+IntStream.range(2, 10).average().getAsDouble());
		System.out.println("Average :: "+IntStream.range(2, 10).sum());
		
		
		System.out.println("Separate by Odd / Even ::"+arrList.stream().distinct().collect(Collectors.partitioningBy(i->i%2==0)));
	
		System.out.println("Max :::"+arrList.stream().distinct().max(Comparator.naturalOrder()));
		System.out.println("Min :::"+arrList.stream().distinct().min(Comparator.naturalOrder()));
		
		List<String> listOfStrings = Arrays.asList("Facebook", "Twitter", "YouTube", "WhatsApp", "LinkedIn");
        
		//Add Prefix '[' and delimeter ',' ,']'
		System.out.println(" String after ::"+listOfStrings.stream().collect(Collectors.joining(",", "[", "]")));
		
		List<Integer>  newArr = new ArrayList<Integer>(List.of(22,89,78));
		
		arrList.addAll(newArr);
		
		arrList.stream().distinct().sorted(Comparator.reverseOrder()).collect(Collectors.toList()).forEach(System.out::println);
		
		
		
	}

}
