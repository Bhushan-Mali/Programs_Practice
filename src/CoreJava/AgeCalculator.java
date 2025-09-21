package CoreJava;

import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;

public class AgeCalculator {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);		
		LocalDate currentDate = LocalDate.now();
		
		System.out.println("Enter your birth Date of month ");
		int birthDay = scanner.nextInt();
		
		System.out.println("Enter your birth Month ");
		int birthMonth = scanner.nextInt();
		
		System.out.println("Enter your birth Year ");
		int birthYear = scanner.nextInt();
		
		LocalDate birthdate = LocalDate.of(birthYear, birthMonth, birthDay);
		Period age = Period.between(birthdate, currentDate);
		
		System.out.println("You are "+age.getYears() + " years "+ age.getMonths()+" months "+ age.getDays()+" days");
		scanner.close();
	}
}
