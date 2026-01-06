package com.java8;

import java.util.stream.IntStream;

public class isPrime {

	public static void main(String[] args) {
		
		System.out.println(isPrime(6));
		
	}
	
	public static Boolean isPrime(Integer number){
		return IntStream.range(2, number).noneMatch(ele -> number%ele==0);
	}

}
