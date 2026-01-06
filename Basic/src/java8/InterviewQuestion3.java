package java8;

import java.util.Collections;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class InterviewQuestion3 {

	public static void main(String[] args) {
		String input = "HHBBCCDD";//HUBEHCDF
		
		System.out.println(makeStringSteady("HUBEHDCC"));
	}
	
	public static Integer makeStringSteady(String input) {
		
		Integer steadySize = input.length()/4;
		Integer steadyDifference = 0;
		String replacedString = "";
		Integer trackLength = 0;
		
		Map<String,Long> mapAlphabets = Stream.of(input.split("")).collect(Collectors.groupingBy(c->c,Collectors.counting()));
		System.out.println(mapAlphabets);
		for(String s : input.split("")) {
			if(!mapAlphabets.get(s).equals(steadySize.longValue())
					&& trackLength<input.length()) {
				steadyDifference = steadySize - mapAlphabets.get(s).intValue();
				replacedString = replacedString + String.join("", Collections.nCopies(steadyDifference, String.valueOf(s)));
			} 
			trackLength+= steadySize;
		}
		
		
		
		System.out.println(replacedString);
		return replacedString.length();
	}

}
