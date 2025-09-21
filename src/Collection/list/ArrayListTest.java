package Collection.list;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class ArrayListTest {

	public static void main(String[] args) {
		
		ArrayList al = new ArrayList();
	     al.add("Aakash");
	     al.add("Bhushan");
	     al.add("Ganesh");
	     
//	    System.out.println(al.size());
//	    System.out.println(al.isEmpty());
	    
	    System.out.println("iteration of Arraylist by for loop"); 
	    
	    for (int i = 0; i<al.size(); i++) {
			System.out.println(al.get(i));
		}
	    
	    System.out.println("==================================");
	    
	    System.out.println("iteration of Arraylist by Iterator");
	    
	    Iterator<String> itr = al.iterator();
	    while (itr.hasNext()) {
			String name = itr.next();
			System.out.println(name);
		}
	    
	    System.out.println("==================================");
	    
	    System.out.println("iteration of Arraylist by List Iterator");
	    
	    ListIterator<String> listitr = al.listIterator();
	    while (listitr.hasNext()) {
			String name = listitr.next();
			System.out.println(name);
		}
	    
	    System.out.println("==================================");
	    
	    System.out.println("iteration of Arraylist by Stream");
	    al.stream().forEach(element -> System.out.println(element));
	    
	}

}
