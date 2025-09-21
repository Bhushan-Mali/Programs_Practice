package Collection.list;

import java.util.ArrayList;

public class Test1 {

	public static void main(String[] args) {
		
		ArrayList<String> list = new ArrayList<>();
		list.add("A");
		list.add("B");
		list.add("C");
		
//		for (int i = 0; i < list.size(); i++) {
//			
//			String element = list.get(i);
//			
//			if(element.equals("A")) {
//				list.remove(element);
//			}		
//			
//			System.out.println(list);
//		}
		
		//Enhanced for-loop
		for (String element : list) {
			if (element.equals("A")) {
				list.remove(element);			
			}
			System.out.println(list);
		}
		
	}
}
