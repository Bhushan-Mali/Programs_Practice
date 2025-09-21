package Logical_Programs;


public class Fibonacci_number {

	int n1=0, n2=1, n3=0;

	//method which calculate fibonacci series
	public void fibonacciNumber(int userInput) {
		for (int i=1; i<=userInput; i++) {
			n3 = n1 + n2;
			System.out.print(n3+" ");
			n1 = n2;
			n2 = n3;
		}
	}

	
	public static void main(String[] args) {
		Fibonacci_number obj = new Fibonacci_number();
		obj.fibonacciNumber(7);
	}
	
}
