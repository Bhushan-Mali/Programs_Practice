package CoreJava;


public class Swapping1 {

	//Approach 1 : Swapping two numbers using third variable	
	public void swapTwoNumbers(int num1, int num2) {
		System.out.println("Numbers before swapping : "+"num1="+num1+" and "+"num2="+num2);
		int temp = num1;
		num1 = num2;
		num2 = temp;
		System.out.println("Numbers after swapping : "+"num1="+num1+" and "+"num2="+num2);
	}
	
	//Approach 2 : Swapping two numbers without creating any auxiliary space in memory
	
	/* Algorithm :
	 * 
	 * 1. Difference of second number from first number is stored in memory cell where first number was already stored
	 * 2. Sum of both the numbers is stored in second memory cell
	 * 3. Difference of first number from second number is computed and stored in memory cell where at initial first value is stored    
	*/			
	public void swapTwoNumbers1(int num1, int num2) {
		System.out.println("Numbers before swapping : "+"num1="+num1+" and "+"num2="+num2);
		num1 = num1-num2;
		num2 = num1+num2;
		num1 = num2-num1;
		System.out.println("Numbers after swapping : "+"num1="+num1+" and "+"num2="+num2);
	}
	
	
	public static void main(String[] args) {
		
		Swapping1 obj = new Swapping1();
		
		obj.swapTwoNumbers(50, 100);
		obj.swapTwoNumbers1(200, 300);
	}

}
