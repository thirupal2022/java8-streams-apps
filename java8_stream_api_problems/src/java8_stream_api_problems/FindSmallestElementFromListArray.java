package java8_stream_api_problems;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FindSmallestElementFromListArray {

	public static void main(String[] args) {
		
		//Input 
		int[] inputArray = {10, 4, 8, 22, 89, 55};
		
		int result = findSmallestNumber(inputArray);
		System.out.println("Result : "+result);
	}
	
	static int findSmallestNumber(int[] inputArray) {
		int iSmallestNumber = 0;
		List<Integer> list = Arrays.stream(inputArray).boxed().collect(Collectors.toList());
		iSmallestNumber = list.stream().mapToInt(Integer::intValue).min().orElseThrow();
		return iSmallestNumber;
	}

}
