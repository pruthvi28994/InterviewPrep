package com.java8;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.DoubleStream;
import java.util.stream.Stream;

public class squareOfTenPrime {

	public static void main(String[] args) {

		Stream.iterate(1, i -> i + 1).filter(isPrime::isPrime).map(Math::sqrt).limit(10).collect(Collectors.toList())
				.forEach(System.out::println);
	}

}
