package CoreJava;

import java.util.Arrays;
import java.util.List;

public class SumOfIntGreaterThan10 {

	public static void main(String[] args) {
		
		//ArrayList<Integer> list=new ArrayList<>();
		List<Integer> list= Arrays.asList(1,2,3,4,5,6,7,8,9,10,11,12,13,14);
		
		/*
		 * list.add(10); list.add(25); list.add(5); list.add(40); list.add(15);
		 * list.add(6); list.add(7); list.add(30); list.add(9); list.add(10);
		 * list.add(40); list.add(60);
		 */
		
		int sum=0;
		
		for (int i = 0; i < list.size(); i++) {			
			if (list.get(i)>10) {
				sum=sum+list.get(i);
			}			
		}
		System.out.println("Sum of integers greater than 10 is = " + sum);
	}
}
