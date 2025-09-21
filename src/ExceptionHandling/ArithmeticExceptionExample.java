package ExceptionHandling;

public class ArithmeticExceptionExample {

	// Example of ArithmeticException handling
	public int checkArithmeticException(int a, int b) {	
		
		// when you divide any integer by zero, java throws ArithmeticException. 
		// to handle exception we use try-catch block.
		
		try {
			int result = a/b;
			System.out.println("Result = "+ result);
			return result;
		}
		catch (Exception e) {
			System.out.println("Cannot divided by zero: "+ e.getMessage());
		}
//		catch (ArithmeticException ae) {
//			System.out.println("Cannot divided by zero: "+ ae.getMessage());
//		}
		return 0;
	}
	
	
	public static void main(String[] args) {
		
		ArithmeticExceptionExample obj = new ArithmeticExceptionExample();
		obj.checkArithmeticException(100, 0);
	}
}
