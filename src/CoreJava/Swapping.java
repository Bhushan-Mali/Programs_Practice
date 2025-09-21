package CoreJava;

public class Swapping {

	//swapping two numbers without using third variable
	
	public static void swapping() {
		
		int a=10, b=20;
		
		a = a + b;	//30
		b = a - b;	//10
		a = a - b;	//20
		
		System.out.println("a is "+ a +" and b is "+b);
	}
	
	
	public static void main(String[] args) {
		
		int num1=10, num2=20;
		
		int temp=0;
		
		// Swapping the numbers
		temp = num1;
		num1 = num2;
		num2 = temp;

		// Print the numbers after swapping
        System.out.println("After swapping:");
        System.out.println("num1 = " + num1);
        System.out.println("num2 = " + num2);
      
        Swapping.swapping();
	}

}
