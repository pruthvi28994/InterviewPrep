package com.DSInterviewQuestions;

import java.util.Arrays;
import java.util.List;
import java.util.Stack;

public class Brackets {

	/***
	 * Input String will only consist of {,},(,) as part of String Input
	 * 1. Function should be return true if String is balanced else return False
	 * In order to String to be Balanced String should satisify below condition
	 * 1. 
	 *      {}() => is Balanced
	 *      }{() => Not Balanced
	 *      {{()}} => is Balanced
	 * 		((}{)) => Not Balanced
	 * 
	 */
	
	/***
	 * 
	 * @param str
	 * @return
	 */
	public static Boolean isStringBalanced(String str) {
		Stack<String> trackBrackets = new Stack<String>();
		List<String> strArr = Arrays.asList(str.split(""));
		
		for (String brack : strArr) {
			if(trackBrackets.isEmpty()) {
				trackBrackets.add(brack);
			} else if(trackBrackets.peek().equals("{") && brack.equals("}")) {
				trackBrackets.pop();
			} else if(trackBrackets.peek().equals("(") && brack.equals(")")) {
				trackBrackets.pop();
			}
		}
		return trackBrackets.isEmpty();
	}
	
	public static void main(String[] args) {
		System.out.println(isStringBalanced("}{()"));
	}

}
