package Array;

import java.util.*;

public class Duplicates {

	public static void main(String[] args) {
		
		String[] fruits = {"Mango","Apple","Banana","Grapes","Cherry","Mango","Watermelon","Cherry"};

		Set<String> uniqueElements = new HashSet<>();
		ArrayList<String> duplicateList = new ArrayList<>();

		for (int i = 0; i < fruits.length; i++) {
			// as we know Set does not allow duplicates elements & stores only unique elements
			if (!uniqueElements.add(fruits[i])){		// If adding fails, it is duplicate elements
				duplicateList.add(fruits[i]);
			}
		}
		System.out.println(duplicateList);
	}
}
