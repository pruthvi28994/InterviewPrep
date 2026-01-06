package java8;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class InterviewQuestion6 {

	public static void main(String[] args) {
		String var = "infinite";
		// i=> 3 . n =2 , f=1 , e =1
		System.out.println(Stream.of(var.split("")).collect(Collectors.groupingBy(Function.identity(),Collectors.counting())));
		
		Map<String,Integer> countStr = new HashMap<String,Integer>();
		for(String s : var.split("")) {
			if(countStr.isEmpty() || countStr.get(s)==null) {
				countStr.put(s, 1);
			} else {
				countStr.put(s, countStr.get(s)+1);
			}
		}
		
		System.out.println(countStr);
		
		
		//Scenario 2 : Fetch Second Highest Element from Array
		List<Integer> numberCount = Arrays.asList(1,3,5,6,2,4);
		var secondHighest =  numberCount.stream().sorted((a,b)->b.compareTo(a)).limit(2).collect(Collectors.toList());
		///secondHighest.stream().limit(1).peek(null).collect(Collectors.toList())
		System.out.println(secondHighest.stream().skip(1).collect(Collectors.toList()));
		
		
		//Employee Registration
		
		
		
		
		
		
		
	}
}
