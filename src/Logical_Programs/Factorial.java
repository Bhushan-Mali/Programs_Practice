package Logical_Programs;

import java.util.Scanner;

public class Factorial {


	int fact=1;
	public void calculateFactorial(int number){
		for(int i=1; i<=number; i++){
			fact = fact * i;
		}
		System.out.println("Factorial of "+number+" is "+fact);
	}


	public static void main(String[] args) {

		Factorial obj = new Factorial();
		obj.calculateFactorial(5);
/*

		int fact=1;
		
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter any number : ");
		int number = scanner.nextInt();
		scanner.close();


		
		for (int i = 1; i <= number; i++) {
			fact = fact * i;
		}
		System.out.println("Factorial of "+number+" is "+fact);

*/

	}
}
