package Array;

import java.util.*;

public class SortedOrder {
	public static void main(String[] args) {
		
		String[] fruits= {"Mango","Apple","Banana","Grapes","Chiku","Watermelon"};
		
		//convert array to list
		List<String> convertedElements = Arrays.asList(fruits);

		Collections.sort(convertedElements);

		for (String sortedFruits : convertedElements) {
			System.out.println(sortedFruits);
		}
	}
}
