package Logical_Programs;

import java.util.Arrays;
import java.util.List;

public class LargestNumber {

	public static void main(String[] args) {
		
		// create list object and store values in it
		List<Integer> list= Arrays.asList(1,2,3,40,5,6,7,80,9,100,11,12,13,14);
		
		// create temporary variable and initialize it
		int largestNumber = list.get(0);
		
		
		// iterate list using for-loop
		for(int i=0; i<list.size(); i++) {
			// if element is greater than largestNumber then update largestNumber value
			if (list.get(i) > largestNumber) {
				largestNumber = list.get(i);
			}
		}
		// end of the iteration print the largestNumber
		System.out.println("Largest Number is "+ largestNumber);
	}
}
