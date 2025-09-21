package Iteration;

public class Prime {

	public static void main(String[] args) {
		
		int num=10;
		boolean isPrime=false;
		
		if (num < 2) 
			isPrime = false;
		else 
			isPrime = true;
		
		for(int i=2; i<=num/i; i++) {
			if(num % 2 == 0) {
				isPrime = false;
				break;
			}
		}
		
		if(isPrime)
			System.out.println("Prime");
		else
			System.out.println("Not Prime");
		
	}
}
