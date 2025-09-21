package CoreJava;

public class FindLargestNumber {

	public int findLargetAmongThreeNumbers(int num1, int num2, int num3) {
		
		if(num1>num2 & num1>num3) {
			return num1;
		}
		else if(num2>num1 & num2>num3) {
			return num2;
		}
		else {
			return num3;
		}
	}
	
	public static void main(String[] args) {
		
		FindLargestNumber obj = new FindLargestNumber();
		
		int largestNumber = obj.findLargetAmongThreeNumbers(20, 30, 10);
		System.out.println("Largest Number = "+largestNumber);
	}
}
