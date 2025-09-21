package Collection.list;

import java.util.ArrayList;
import java.util.Collections;

public class Example1 {

	/* method which add string values in ArrayList */
	
	public ArrayList<String> carCollection() {
		ArrayList<String> carList = new ArrayList<>();
		carList.add("Volvo");
		carList.add("BMW");
		carList.add("Ford");
		carList.add("Mazda");
		carList.add("Honda"); 		
		return carList;
	}
	
 
	
	public static void main(String[] args) {
		
		Example1 obj = new Example1();
		ArrayList<String> cars = obj.carCollection();
		
		
		/* Access elements of ArryList using for-loop */
		for (int i = 0; i < cars.size(); i++) {
			System.out.println(cars.get(i));
		}
		
		
		
		System.out.println("=============================");
				
		
		
		
		/* we can also add new element at specific index */
		for (int i = 0; i < cars.size(); i++) 
		{
			if(i==3)
			{
				cars.set(i, "Porsche");
			}
			System.out.println(cars.get(i));
		}
		
		
		
		System.out.println("=============================");
		
		
		
				
		/* Access elements of ArrayList using Enhanced For-Loop */		
		for (String string : cars) 
		{
		  System.out.println(string); 
		}
		
		
		
		System.out.println("=============================");
				
		
		
		/* Sorted Cars List	(alphabetical order) */
		Collections.sort(cars);
		for (int i = 0; i < cars.size(); i++) 
		{
			System.out.println(cars.get(i));
		}
		
		
			
		System.out.println("=============================");
		
		
		
		/* Cars List in Reversed Order. Collections is a java's in-built Class */
		System.out.println("Cars List in Reversed Order");
		Collections.reverse(cars);
		System.out.println();
		for (int i = 0; i < cars.size(); i++) {
			System.out.println(cars.get(i));
		}
		
		 
		

	}
}
