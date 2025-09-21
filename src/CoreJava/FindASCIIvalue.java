package CoreJava;

import java.util.Scanner;

public class FindASCIIvalue {

	public static void main(String[] args) {
		
		// Create a Scanner object to read input
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("enter any character");
	    char character = scanner.next().charAt(0);
	    
	    // Get the ASCII value of the character
	    int asciiValue = (int) character;
	    
	    System.out.println("ASCII value of "+ character + " is "+asciiValue);
		scanner.close();

	}

}
