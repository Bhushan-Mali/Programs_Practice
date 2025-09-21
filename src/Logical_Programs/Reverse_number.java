package Logical_Programs;

// incomplete program
public class Reverse_number {	
	
	public static void main(String[] args) {
		
		int number = 123456789;
		
		//number is converted to string
		String intToString = Integer.toString(number);
		
		//iterating over character array
		for (int i = intToString.length(); i>=1; i--) {
			System.out.print(i);
		}
	}

}
