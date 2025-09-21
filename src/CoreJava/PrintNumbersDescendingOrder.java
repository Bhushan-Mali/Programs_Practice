package CoreJava;

import java.util.Arrays;
import java.util.List;

public class PrintNumbersDescendingOrder {

	public static void main(String[] args) {
		
		List<Integer> numbers = Arrays.asList(1,2,3,4,5,6,7,8,9,10);

        System.out.println("Numbers in descending order: ");
        for (int i = numbers.size()-1; i >= 0; i--) {
            System.out.println(numbers.get(i));
        }
	}
}
