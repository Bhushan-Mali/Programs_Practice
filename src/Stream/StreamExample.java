package Stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamExample {

	public static void main(String[] args) {
		
		List<Integer> numbers = Arrays.asList(1,2,3,4,5,6,7,8,9,10); 
		
		List<Integer> even_numbers =  numbers.stream()		// Create a stream from the list
						.filter(n -> n % 2 == 0)			// Intermediate operation: filter even numbers
						.collect(Collectors.toList());		// Terminal operation: collect results into a list
		
		System.out.println(even_numbers);
		
		System.out.println();
		System.out.println("=======================================");
		System.out.println();
		
		List<Integer> square_root = numbers.stream()		// Create a stream from the list
						.map(n -> n * n)					// Intermediate operation: square each number
						.collect(Collectors.toList());		// Terminal operation: collect results into a list
		System.out.println(square_root);
		
		
		System.out.println();
		System.out.println("=======================================");
		System.out.println();
		
		List<Integer> cube_root = numbers.stream()			// Create a stream from the list
						.map(n -> n * n * n)				// Intermediate operation: cube each number
						.collect(Collectors.toList());		// Terminal operation: collect results into a list
		System.out.println(cube_root);
	}

}
