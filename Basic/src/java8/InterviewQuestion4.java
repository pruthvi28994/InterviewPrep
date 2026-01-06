package java8;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class InterviewQuestion4 {

	public static void main(String[] args) {
		//Get Most Repeated Value and its count
		List<Integer> list = Arrays.asList(1,2,2,2,null,5,5);
		
		//Method 1
		var mapObj = list.stream().filter(ele -> ele!=null).collect(Collectors.groupingBy(Function.identity(),Collectors.counting())).
				entrySet().stream().max((a,b) -> a.getValue().compareTo(b.getValue())).get();
		System.out.println(mapObj);

	}

}
