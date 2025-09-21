package ExceptionHandling;

import java.util.ArrayList;

public class NullPointerExceptionExample {

	public static void main(String[] args) {
		
		ArrayList<String> name = null;
		
		System.out.println(name.get(0));
	}
}
