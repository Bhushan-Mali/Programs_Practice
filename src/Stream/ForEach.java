package Stream;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class ForEach {

	public static void main(String[] args) {
		
		Integer intArray[] = {10,20,30,40,50,60,70,80,90,100};
		
		ArrayList<String> arrList = new ArrayList<>();
		arrList.add("Aakash");
		arrList.add("Bhushan");
		arrList.add("Ganesh");
		arrList.add("Harsha");
		arrList.add("Varsha");
		arrList.add("Resha");
		arrList.add("Vipula");
		
		Stream<String> streamOfString = arrList.stream();
		streamOfString.forEach(element -> System.out.println(element));
		
		//convert array into list
		List<Integer> intList = Arrays.asList(intArray);
		
		//create stream
		Stream<Integer> streamObj = intList.stream();
		
		//iterate over every element
		streamObj.forEach(element -> System.out.println(element));
	}
}
