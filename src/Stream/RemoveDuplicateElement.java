package Stream;

//Problem Statement : Remove duplicate elements from List using distinct() Java 8 Stream

import java.util.Arrays;
import java.util.List;

public class RemoveDuplicateElement {

	public static void main(String[] args) {

		// create array and convert into list
		List<Integer> list= Arrays.asList(40,5,6,7,11,80,40,9,100,11,12,13,14);
		// distinct() :removes duplicate elements
		list.stream().distinct().forEach(System.out::println);

//		for (int i=list.get(0); i<list.size(); i++){
//			for (int j=i+1; j<list.size(); j++){
//				if (list.get(i).equals(list.get(j))){
//					System.out.println(list.get(i));
//				}
//			}
//		}

	}

}
