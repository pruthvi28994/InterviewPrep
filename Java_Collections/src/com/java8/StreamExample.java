package com.java8;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class StreamExample {

	public static void main(String[] args) {

		
		ArrayList<Integer> tempArr = new ArrayList<>(List.of(15, 7, 11, 10, 4, 22));

		Predicate<Integer> checkForEven = x -> x % 2 == 0;
		
		Consumer<String> consumerExample = x -> System.out.println(x);

		tempArr.stream().filter(checkForEven).collect(Collectors.toList()).forEach(x -> System.out.println(x));

		System.out.println("iS Even Present :" + tempArr.stream().anyMatch(checkForEven));

		System.out.println("Min Value :" + tempArr.stream().min((min1, min2) -> min2.compareTo(min1)).get());

		System.out.print("Sort Element in Dec :");
		tempArr.stream().sorted((s1, s2) -> s2.compareTo(s1)).forEach(x -> System.out.println(x));

		// Count
		System.out.println("Count of Element > 20 :" + tempArr.stream().filter(i -> i > 20).count());

		System.out.println(tempArr.stream().map(ele ->{
			System.out.println(Thread.currentThread()+" :: "+ele);
			return ele;
		}).reduce(0,(a,b)->a+b));
		
		
		// mAP
		System.out.println(tempArr.parallelStream().map(mapOBj->{
			System.out.println(Thread.currentThread()+" :: "+mapOBj);
			return mapOBj;
		}).reduce(0,(a,b)->a+b));
		
		
		//Limit
		System.out.println("Print Using Limit :::");
		tempArr.stream().limit(3).forEach(System.out::println);
		

		//Skip
		System.out.println("Skip Using Skip() till 3 position :::");
		tempArr.stream().skip(3).forEach(System.out::println);
		
		//Consumer Example 
		consumerExample.accept("Hello Consumer");
		
		
		//String "APPLE" count occurance of each alphabet
		String str = "APPLE";
		System.out.println(" \"APPLE\" count occurance of each alphabet "+Arrays.stream(str.split("")).collect(Collectors.groupingBy(Function.identity(),Collectors.counting())));
	}
}
