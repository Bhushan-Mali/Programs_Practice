package Interface;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;


public class Main {
	
	
	public static void main(String[] args) {
		
		ArrayList<String>  list = new ArrayList<>();
		list.add("1");
		list.add("2");
		list.add("3");	
		list.add("4");
		list.add("5");
		list.add("abc");
		list.add("xyz");

		Iterator<String> iterator = list.iterator();
		while(iterator.hasNext()) {
			String numbers = iterator.next();
			System.out.println(numbers);
		}
		
//		List<String> stringList = Arrays.asList("1", "2","Order123","Product456XYZ","Version2.0", "Item99Available", "Code786Success","Update2024Ready", "Task7Pending", "UserID42Active" );
//		
//		stringList.stream().filter(e -> e.);
		
		
		
	}
	

}
