package com.java8;

import java.util.Arrays;
import java.util.stream.Collectors;

public class InterviewQuestion5 {

	public static void main(String[] args) {
		var phoneNumbers = Arrays.asList("+91989123243","+10989123243","+81989123243","+11989123243","+91989123243");
	
		phoneNumbers.stream().filter(nF -> nF.startsWith("+91")).forEach(System.out::println);
		
		//List of String -> merge to one single single String
		var strArry = Arrays.asList("India","Is","My","Country","Pruthvi","Sagar");
		System.out.println(strArry.stream().collect(Collectors.joining(" ")));
		
	}

}
