package Stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Sorting {

	public static void main(String[] args) {
		
		/*
		 * Integer intArray[] = {1,5,10,15,25,3,50,101,500,20}; List<Integer>
		 * integerList = Arrays.asList(intArray);
		 */		
		
		List<Integer> integerList = Arrays.asList(1,5,10,15,25,3,50,101,500,20);
		
		List<Integer> sortedList = integerList.stream().sorted().collect(Collectors.toList());
		System.out.println(sortedList);
		
		//sorting and iterating using forEach method 
		integerList.stream().sorted().forEach(element->System.out.println(element));
		
	}
}
