package CoreJava;

import java.util.Scanner;

public class primeNumber {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number : ");
		int number = sc.nextInt();
		
		//wrong logic, uncompleted
		if(number % 1 == 0 && number % 2 != 0) {
			System.out.println(number +" is prime number");
		} else {
			System.out.println(number +" is not prime number");
		}
		sc.close();
	}
}
