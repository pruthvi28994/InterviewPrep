package java8;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class InterviewQuestion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		var arrInt = Arrays.asList(1,0,2,0,3,0,4,0);
		arrInt.stream().sorted().collect(Collectors.toList()).forEach(System.out::println);;

		Map<Integer, String> map = new HashMap<Integer,String>();
	}

}
