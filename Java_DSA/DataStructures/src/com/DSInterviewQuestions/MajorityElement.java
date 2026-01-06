package com.DSInterviewQuestions;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

public class MajorityElement {
	/**
	 * Majority Element Given an interger array of size n, find all elements that
	 * appear more than [n/3] times 
	 * case 1: input = [1,3,2,5,1,3,1,5,1] output = [1]
	 * case 2: input = [1,2] output = [1,2]
	 * 
	 **/
	public static void main(String[] args) {
		var numbes =new ArrayList<Integer>(List.of(1,3,2,5,1,3,1,5,1));
		System.out.println(getMajorityElements(numbes));
		
		System.out.println(getMajorityElements(new ArrayList<>(List.of(1,2))));
		
		
	}
	
	public static ConcurrentHashMap<Integer,Integer> getMajorityElements(ArrayList<Integer> numbers){
		var frequencyMap = new HashMap<Integer,Integer>();
		for(Integer value : numbers) {
			if(Boolean.TRUE.equals(frequencyMap.containsKey(value))) {
				frequencyMap.put(value, frequencyMap.get(value)+1);
			} else {
				frequencyMap.put(value, 1);
			}
		}
		var concurrentMap = new ConcurrentHashMap<>(frequencyMap);
		for(var entry : concurrentMap.entrySet()) {
			if(Boolean.FALSE.equals(entry.getValue() > numbers.size()/3)) {
				concurrentMap.remove(entry.getKey());
			}
		}
		return concurrentMap;
	}

}
