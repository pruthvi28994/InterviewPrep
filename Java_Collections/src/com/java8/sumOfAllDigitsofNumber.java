package com.java8;

import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class sumOfAllDigitsofNumber {

	public static void main(String[] args) {
		Integer num = 123;

		var sum = Stream.of(String.valueOf(num.toString()).split("")).mapToInt(Integer::valueOf).reduce(0,
				(a, b) -> a + b);
		System.out.println("Sum of all Numbers :::" + sum);

		var sum1 = Stream.of(String.valueOf(num).split("")).mapToInt(Integer::parseInt).summaryStatistics();

		System.out.println("Sum 1 of all Numbers :::" + sum1);

		String str = "1,2,3";

		System.out.println(
				"Sum of all Numbers in String ::" + Stream.of(str.split(",")).mapToInt(Integer::parseInt).sum());

		
		System.out.println("Numbers In Str :::"+Stream.iterate(2, i->i+2).limit(20).map(String::valueOf).collect(Collectors.joining(",", "[", "]")));
		
		System.out.println(IntStream.range(2, 5).filter(x -> x>10).findAny().orElseGet(() -> -1));
	}

}
