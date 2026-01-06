package com.java8;

import java.util.function.BiFunction;
import java.util.function.Function;

public class MultiplyUsringTwoInputs {

	public static void main(String[] args) {
		Function<Integer, Integer> multiplySingleInput = x -> x*10;
		
		System.out.println("Mulitply with Single Input :::"+multiplySingleInput.apply(10));
		
		
		BiFunction<Integer, Integer, Integer> twoInputs = (a,b) -> a*b;
		System.out.println("Mulitply with Two BI Function :::"+twoInputs.apply(10, 5));
		
		
		
	}

}
