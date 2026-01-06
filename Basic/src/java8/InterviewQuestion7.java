package java8;

import java.util.Arrays;
import java.util.List;

public class InterviewQuestion7 {
	//Find Missing number from an Array
	/**
	 * Input Array == Size 5 : {1,2,3,5}
	 * Output {4}
	 * 
	 * Input Array Size 2 : {1}
	 * Output {2}
	 * 
	 * 
	 * 
	 */
	
	public static void main(String[] args) {
		List<Integer> arr = Arrays.asList(1,2,3,5);
		System.out.println(getMissingNumber(arr,5));
		
		arr = Arrays.asList(1);
		System.out.println(getMissingNumber(arr,2));

	}
	
	public static Integer getMissingNumber(List<Integer> arr,Integer actualSize) {
		Integer sumArr = arr.stream().mapToInt(Integer::intValue).sum();
		Integer actualSum = (actualSize * (actualSize+1))/2;
		return actualSum-sumArr;
	}

}
