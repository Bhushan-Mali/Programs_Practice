package Stream;

import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;

public class CalculateAge {

	public static void main(String[] args) {

		// Creating scanner object to read the user input
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Your Birthdate (YYYY-MM-DD): ");
		
		String birthDateString = sc.nextLine();
		
		// Parse birthDate to local date
		LocalDate birthDate = LocalDate.parse(birthDateString);	
		
		// Get the current date
		LocalDate currentDate = LocalDate.now();
		
		Period age = Period.between(birthDate, currentDate);
		
		System.out.println("You are "+ age.getYears() + " years "+age.getMonths()+" months and "+ age.getDays() +" days");
	}
}
