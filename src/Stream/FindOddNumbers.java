package Stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FindOddNumbers {

	public static void main(String[] args) {
		
		List<Integer> intArray = Arrays.asList(1,2,3,4,5,6,7,8,9,10,11,12,13,14,15);
		
		List<Integer> oddNumbers = intArray.stream().filter(odd -> odd % 2 != 0).collect(Collectors.toList());
		
		//iterating using forEach method
		oddNumbers.forEach(odd -> System.out.println(odd));
		
		System.out.println();
		System.out.println("============================");
		System.out.println();
		
		//iterating using Enhanced for-loop
		for (Integer odd1 : oddNumbers) {
			System.out.println(odd1);
		}
	}
}
