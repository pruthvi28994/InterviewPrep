package java8;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class InterviewQuestion5 {
	public static void main(String[] args) {
		//Reverse a String without using String in built function\
		String str = "PRUTHVI";
		
		//1. Method Using Collections.reverse
		List<String> lstStr = Arrays.asList(str.split(""));
		Collections.reverse(lstStr);
		System.out.println(lstStr.stream().collect(Collectors.joining("")));
		
		//2. Use Sorted
		System.out.println(str);
		List<String> method2 = Arrays.asList(str.split(""));
		method2.stream().collect(Collectors.toCollection(ArrayDeque::new)).descendingIterator().forEachRemaining(System.out::print);
		
		
		//Longest Word in String
		String name ="I'm Pruthvi Sagar S";
		System.out.println();
		List<String> words = Arrays.asList(name.split(" "));
		System.out.println(words.stream().max(Comparator.comparingInt(String::length)).get());
	}
}
