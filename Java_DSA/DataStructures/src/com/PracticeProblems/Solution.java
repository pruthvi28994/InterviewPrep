package com.PracticeProblems;
import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;



public class Solution {
    public static void main(String args[] ) throws Exception {
    	System.out.println(check());
    	
    	switch(2) {
    	case 1: System.out.println(1);break;
    	case 2: System.out.println(2);
    	case 3: System.out.println(3);break;
    	case 4: System.out.println(4);break;
    	}
    	
    	var arrList = Arrays.asList(9,1,1,2,10,5,3,5,9);
    	
    	Set<Integer> tempArr = new HashSet<>(arrList);
    	System.out.println(tempArr);
    }
    
    
    public static int check() {
    	try {
    		int a = 10/0;
    		return a;
    	}
    	catch(Exception e) {
    		return -1;
    	}
    }
}