package CoreJava;

public class GreaterAmongThree {

	public static void main(String[] args) {
		 
		int num1=100, num2=50, num3=30;
		
		if((num1 > num2) && (num1 > num3)) {
			System.out.println(num1 +" is greater than "+num2+" and "+num3);
		} 
		else if ((num2 > num1) && (num2 > num3)) {
			System.out.println(num2 +" is greater than "+num1+" "+num3);
		}
		else {
			System.out.println(num3 +" is greater than "+num1+" and "+num2);
		}
	}
}
