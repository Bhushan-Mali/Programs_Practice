package Collection.set;

import java.util.ArrayList;
import java.util.TreeSet;



public class AddElement {

	public static void main(String[] args) {
		
		TreeSet<String> name = new TreeSet<>();
		name.add("Aakash");
		name.add("Bhushan");
		name.add("Ganesh");
		name.add("Resha");
		name.add("Vipula");
		name.add("Vipula");
		name.add("Harsha");
		name.add("Varsha"); 
			
		System.out.println("List of name :: " + name);
		
		TreeSet<Integer> numbers = new TreeSet<>();
		numbers.add(1);
		numbers.add(2);
		numbers.add(7);
		numbers.add(4);
		numbers.add(5);
		numbers.add(5);
		
		System.out.println("List of numbers :: " + numbers);
		
		/*
		 * Conclusion : 
		 * 		unordered set/set does not maintain insertion order
		 * 		does not allow duplicate elements
		 * 		does not have get() method to access particular element from the set
		 * 		treeset is by-default sorted (ascending order)
		 */

		ArrayList<String> cousin1 = new ArrayList<>();
		for (String cousins : name) {
			if(cousins.contains("Ganesh")) {
				cousin1.add("Ganesh Mali");
			} else {
				cousin1.add(cousins);
			}			
		}
		System.out.println("List of cousin1 :: " + cousin1);
	}
}
