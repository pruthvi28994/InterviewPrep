package com.java8;

import java.util.Comparator;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class checkAnagram {

	public static void main(String[] args) {
		String s1 = "A decimal point";
		String s2 = "Im a dot in place";
		
		s1 = Stream.of(s1.split("")).map(String::toUpperCase).sorted().collect(Collectors.joining());
		
		s2 = Stream.of(s2.split("")).map(String::toUpperCase).sorted().collect(Collectors.joining());
		
		System.out.println(s1);
		System.out.println(s2);
		if(s1.trim().equals(s2.trim())) {
			System.out.println(true);
		}
		
		
		String palindrone = "nayan";
		System.out.println(Stream.of(palindrone.split("")).collect(Collectors.joining()).equals(palindrone));
	}

}
