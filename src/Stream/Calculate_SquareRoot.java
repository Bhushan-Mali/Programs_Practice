package Stream;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;

public class Calculate_SquareRoot {

	public static void main(String[] args) {
		
		List<Integer> intArray = Arrays.asList(1,2,3,4,5,6,7,8,9,10);

		// map() : used to transform each element to another object
		List<Integer> squarerootList = intArray.stream().map(squareroot -> squareroot * squareroot).toList();
		squarerootList.forEach(System.out::println);
		
		//iterate using iterator
		Iterator<Integer> list = squarerootList.iterator();
		while (list.hasNext()) {
			Integer integer = (Integer) list.next();
			System.out.println(integer);
		}
	}
}
