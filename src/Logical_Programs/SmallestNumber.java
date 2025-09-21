package Logical_Programs;

import java.util.Arrays;
import java.util.List;

public class SmallestNumber {

	public static void main(String[] args) {
		
		List<Integer> list = Arrays.asList(10,20,5,40,3);
		
		int smallestNumber = list.get(0);
		
		for(int i=0; i<list.size(); i++) {
			if(list.get(i) < smallestNumber) {
				smallestNumber = list.get(i);
			}
		}
		System.out.println("Smallest Number is "+smallestNumber);
	}
}
